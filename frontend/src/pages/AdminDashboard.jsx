import { useEffect, useState } from "react";
import { useAuth } from "../context/AuthContext";
import api from "../api/axios";

export default function AdminDashboard() {
  const { user, logout } = useAuth();
  const [employeeCount, setEmployeeCount] = useState(null);

  useEffect(() => {
    api.get("/employees").then((res) => setEmployeeCount(res.data.length));
  }, []);

  return (
    <div className="dashboard">
      <header className="topbar">
        <h2>Admin / HR Dashboard</h2>
        <div>
          <span>{user.name} ({user.role})</span>
          <button onClick={logout}>Logout</button>
        </div>
      </header>

      <main>
        <div className="stat-card">
          <p>Total employees</p>
          <h3>{employeeCount ?? "..."}</h3>
        </div>
      </main>
    </div>
  );
}