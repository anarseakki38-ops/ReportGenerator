import Layout from "../components/Layout";
import { useState } from "react";
import axios from "axios";

export default function Reports() {
  const API = "http://localhost:8080/api/reports";

  const [getResult, setGetResult] = useState("");
  const [postResult, setPostResult] = useState("");

  const runGet = async () => {
    const res = await axios.get(`${API}/generate?format=PDF&userId=123`);
    setGetResult(res.data);
  };

  const runPost = async () => {
    const res = await axios.post(`${API}/generate`, {
      format: "XLS",
      userId: "999",
    });
    setPostResult(JSON.stringify(res.data, null, 2));
  };

  return (
    <Layout>
      <h1 className="text-2xl font-bold mb-6">Generate Report</h1>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">

        <div className="bg-white p-6 rounded shadow">
          <h2 className="font-semibold mb-3">GET Report</h2>
          <button onClick={runGet} className="px-4 py-2 bg-blue-600 text-white rounded">
            Run GET
          </button>
          <pre className="mt-3 bg-gray-100 p-3 rounded">{getResult}</pre>
        </div>

        <div className="bg-white p-6 rounded shadow">
          <h2 className="font-semibold mb-3">POST Report</h2>
          <button onClick={runPost} className="px-4 py-2 bg-green-600 text-white rounded">
            Run POST
          </button>
          <pre className="mt-3 bg-gray-100 p-3 rounded whitespace-pre-wrap">
            {postResult}
          </pre>
        </div>

      </div>
    </Layout>
  );
}