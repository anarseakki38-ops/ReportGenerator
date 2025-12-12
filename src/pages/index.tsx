import Layout from "../components/Layout";

export default function Dashboard() {
  return (
    <Layout>
      <h1 className="text-2xl font-bold mb-6">Dashboard</h1>

      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6">
        <div className="bg-white p-6 rounded shadow">📄 Reports: 12</div>
        <div className="bg-white p-6 rounded shadow">📁 Files: 5</div>
        <div className="bg-white p-6 rounded shadow">📝 Logs: 120</div>
        <div className="bg-white p-6 rounded shadow">⚙️ Status: OK</div>
      </div>
    </Layout>
  );
}