import Layout from "../components/Layout";
import { useEffect, useState } from "react";
import axios from "axios";

export default function Settings() {
  const API = "http://localhost:8080/api/settings";

  const [settings, setSettings] = useState({
    sqlInFolder: "",
    sqlOutFolder: "",
    sqlLogFolder: "",
    fromDate: "",
    toDate: "",
    cronTime: "",
    dbUrl: "",
    dbUsername: "",
    dbPassword: "",
    dbDriver: "",
  });

  useEffect(() => {
    axios.get(API).then((res) => setSettings(res.data));
  }, []);

  const saveSettings = async () => {
    await axios.post(API, settings);
    alert("Settings saved successfully!");
  };

  const updateField = (field: string, value: string) => {
    setSettings({ ...settings, [field]: value });
  };

  return (
    <Layout>
      <h1 className="text-2xl font-bold mb-6">System Configuration</h1>

      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">

        {/* SQL Settings */}
        <div className="bg-white p-6 rounded shadow">
          <h2 className="text-xl font-semibold mb-4">SQL Engine Settings</h2>

          <label className="block mb-2">SQL Input Folder</label>
          <input
            type="text"
            className="input"
            value={settings.sqlInFolder}
            onChange={(e) => updateField("sqlInFolder", e.target.value)}
          />

          <label className="block mt-4 mb-2">SQL Output Folder</label>
          <input
            type="text"
            className="input"
            value={settings.sqlOutFolder}
            onChange={(e) => updateField("sqlOutFolder", e.target.value)}
          />

          <label className="block mt-4 mb-2">Log Folder</label>
          <input
            type="text"
            className="input"
            value={settings.sqlLogFolder}
            onChange={(e) => updateField("sqlLogFolder", e.target.value)}
          />

          <label className="block mt-4 mb-2">From Date</label>
          <input
            type="date"
            className="input"
            value={settings.fromDate}
            onChange={(e) => updateField("fromDate", e.target.value)}
          />

          <label className="block mt-4 mb-2">To Date</label>
          <input
            type="date"
            className="input"
            value={settings.toDate}
            onChange={(e) => updateField("toDate", e.target.value)}
          />

          <label className="block mt-4 mb-2">Cron Execution Time (HH:mm:ss)</label>
          <input
            type="text"
            className="input"
            value={settings.cronTime}
            onChange={(e) => updateField("cronTime", e.target.value)}
          />
        </div>

        {/* Database Settings */}
        <div className="bg-white p-6 rounded shadow">
          <h2 className="text-xl font-semibold mb-4">Database Configuration</h2>

          <label className="block mb-2">DB URL</label>
          <input
            type="text"
            className="input"
            value={settings.dbUrl}
            onChange={(e) => updateField("dbUrl", e.target.value)}
          />

          <label className="block mt-4 mb-2">DB Username</label>
          <input
            type="text"
            className="input"
            value={settings.dbUsername}
            onChange={(e) => updateField("dbUsername", e.target.value)}
          />

          <label className="block mt-4 mb-2">DB Password</label>
          <input
            type="password"
            className="input"
            value={settings.dbPassword}
            onChange={(e) => updateField("dbPassword", e.target.value)}
          />

          <label className="block mt-4 mb-2">Driver Class</label>
          <input
            type="text"
            className="input"
            value={settings.dbDriver}
            onChange={(e) => updateField("dbDriver", e.target.value)}
          />
        </div>
      </div>

      <button
        onClick={saveSettings}
        className="mt-6 px-6 py-3 bg-blue-600 text-white rounded-lg"
      >
        Save Settings
      </button>
    </Layout>
  );
}