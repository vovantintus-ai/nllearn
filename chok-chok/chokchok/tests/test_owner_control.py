import json
import tempfile
import unittest
from pathlib import Path
from unittest import mock

from chokchok import ownerbot
from chokchok.guardrails import AuditLog
from chokchok.ownerbot import SettingsStore
from chokchok.tests.test_ownerbot import _SilentBot


class SettingsStoreTest(unittest.TestCase):
    def test_set_and_format(self):
        with tempfile.TemporaryDirectory() as tmp:
            store = SettingsStore(Path(tmp) / "settings.json")
            self.assertIn("по умолчанию", store.format())
            store.set("budget", "5")
            store.set("model", "claude-haiku-4-5")
            self.assertEqual(store.load(), {"budget": "5", "model": "claude-haiku-4-5"})
            self.assertIn("budget = 5", store.format())


class OwnerControlTest(unittest.TestCase):
    def _bot(self, tmp):
        bot = _SilentBot("111", AuditLog(Path(tmp)))
        bot.settings = SettingsStore(Path(tmp) / "settings.json")
        return bot

    def test_set_command_changes_settings(self):
        with tempfile.TemporaryDirectory() as tmp:
            bot = self._bot(tmp)
            bot.handle("111", "/set budget 5")
            self.assertEqual(bot.settings.load()["budget"], "5")
            self.assertIn("Готово", bot.outbox[-1][1]["text"])

    def test_unknown_key_rejected(self):
        with tempfile.TemporaryDirectory() as tmp:
            bot = self._bot(tmp)
            bot.handle("111", "/set nonsense 42")
            self.assertEqual(bot.settings.load(), {})

    def test_invalid_model_rejected(self):
        with tempfile.TemporaryDirectory() as tmp:
            bot = self._bot(tmp)
            bot.handle("111", "/set model gpt-4")
            self.assertEqual(bot.settings.load(), {})
            self.assertIn("Неизвестная модель", bot.outbox[-1][1]["text"])

    def test_invalid_budget_rejected(self):
        with tempfile.TemporaryDirectory() as tmp:
            bot = self._bot(tmp)
            bot.handle("111", "/set budget много")
            self.assertEqual(bot.settings.load(), {})


    def test_free_text_becomes_queued_task(self):
        with tempfile.TemporaryDirectory() as tmp:
            with mock.patch.object(ownerbot, "TASKS_PATH", Path(tmp) / "tasks.jsonl"):
                bot = self._bot(tmp)
                bot.handle("111", "Добавь в каталог тонер Round Lab")
                tasks = ownerbot.read_new_tasks()
                self.assertEqual(len(tasks), 1)
                self.assertIn("Round Lab", tasks[0]["task"])
                self.assertEqual(ownerbot.mark_tasks_done(), 1)
                self.assertEqual(ownerbot.read_new_tasks(), [])


class SettingsDriveAgentsTest(unittest.TestCase):
    """The owner's /set must actually change what the agents do."""

    def test_settings_json_overrides_model_and_budget(self):
        import json as _json
        from chokchok import config

        with tempfile.TemporaryDirectory() as tmp:
            path = Path(tmp) / "settings.json"
            path.write_text(_json.dumps({"model": "claude-haiku-4-5", "budget": "9"}), encoding="utf-8")
            with mock.patch.object(config, "_OWNER_SETTINGS_PATH", path):
                settings = config.Settings()
                self.assertEqual(settings.model, "claude-haiku-4-5")
                self.assertEqual(settings.daily_budget_eur, 9.0)


if __name__ == "__main__":
    unittest.main()
