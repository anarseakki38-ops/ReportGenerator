import Layout from "../components/Layout";
import { useState } from "react";
import axios from "axios";

export default function Upload() {
  const API = "http://localhost:8080/api/reports";
  const [file, setFile] = useState<File | null>(null);
  const [result, setResult] = useState("");

  const upload = async () => {
    if (!file) return setResult("No file selected");

    const fd = new FormData();
    fd.append("file", file);

    const res = await axios.post(`${API}/upload`, fd);

    setResult(JSON.stringify(res.data, null, 2));
  };

  return (
    <Layout>
      <h1 className="text-2xl font-bold mb-6">Upload File</h1>

      <div className="bg-white p-6 rounded shadow max-w-md">
        <input
          type="file"
          onChange={(e) => setFile(e.target.files?.[0] || null)}
          className="mb-3"
        />
        <button onClick={upload} className="px-4 py-2 bg-purple-600 text-white rounded">
          Upload
        </button>

        <pre className="bg-gray-100 p-3 mt-3 rounded whitespace-pre-wrap">{result}</pre>
      </div>
    </Layout>
  );
}