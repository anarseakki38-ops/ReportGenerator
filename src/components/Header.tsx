export default function Header() {
  return (
    <header className="bg-white shadow px-6 py-4 flex justify-between items-center">
      <h2 className="text-lg font-semibold">Admin Dashboard</h2>

      <div className="flex items-center gap-4">
        <input
          type="text"
          placeholder="Search..."
          className="border rounded px-3 py-1"
        />
        <span className="text-gray-600 cursor-pointer">🔔</span>
        <span className="text-gray-600 cursor-pointer">👤</span>
      </div>
    </header>
  );
}