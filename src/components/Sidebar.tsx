"use client";

import { useState } from "react";
import Link from "next/link";
import { useRouter } from "next/router";

export default function Sidebar() {
  const [open, setOpen] = useState(true);

  const router = useRouter();
  const currentPath = router.pathname;

  // Helper to apply active styles
  const activeClass = (path: string) =>
    currentPath === path ? "bg-blue-100 text-blue-700 font-semibold" : "text-gray-700";

  return (
    <aside
      className={`bg-white shadow-lg h-full transition-all duration-300 ${
        open ? "w-64" : "w-20"
      }`}
    >
      {/* Logo + Toggle */}
      <div className="flex items-center justify-between p-4 border-b">
        {open && <span className="font-bold text-xl">Report Generator</span>}
        <button onClick={() => setOpen(!open)} className="text-gray-600">
          <svg
            xmlns="http://www.w3.org/2000/svg"
            className={`h-6 w-6 transition-transform ${
              open ? "rotate-180" : "rotate-0"
            }`}
            viewBox="0 0 20 20"
            fill="currentColor"
          >
            <path d="M10 3a1 1 0 0 1 .832.445l6 8a1 1 0 0 1-1.664 1.11L10 5.882 4.832 12.555a1 1 0 1 1-1.664-1.11l6-8A1 1 0 0 1 10 3z" />
          </svg>
        </button>
      </div>

      {/* Menu Items */}
      <nav className="p-4 space-y-3">
        {/* Dashboard */}
        <Link
          href="/"
          className={`flex items-center gap-3 p-3 rounded hover:bg-gray-100 ${activeClass(
            "/"
          )}`}
        >
          <span>🏠</span>
          {open && <span>Dashboard</span>}
        </Link>

        {/* Reports */}
        <Link
          href="/reports"
          className={`flex items-center gap-3 p-3 rounded hover:bg-gray-100 ${activeClass(
            "/reports"
          )}`}
        >
          <span>📄</span>
          {open && <span>Generate Report</span>}
        </Link>

        {/* Upload */}
        <Link
          href="/upload"
          className={`flex items-center gap-3 p-3 rounded hover:bg-gray-100 ${activeClass(
            "/upload"
          )}`}
        >
          <span>📤</span>
          {open && <span>Upload File</span>}
        </Link>

        {/* Logs */}
        <Link
          href="/logs"
          className={`flex items-center gap-3 p-3 rounded hover:bg-gray-100 ${activeClass(
            "/logs"
          )}`}
        >
          <span>📑</span>
          {open && <span>Logs</span>}
        </Link>

        {/* System Settings (NEW) */}
        <Link
          href="/settings"
          className={`flex items-center gap-3 p-3 rounded hover:bg-gray-100 ${activeClass(
            "/settings"
          )}`}
        >
          <span>⚙️</span>
          {open && <span>System Settings</span>}
        </Link>
      </nav>
    </aside>
  );
}