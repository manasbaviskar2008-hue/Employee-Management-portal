import { useEffect, useState } from "react";
import { useAuth } from "../context/AuthContext";
import api from "../api/axios";

export default function EmployeeDashboard() {
  const { user, logout } = useAuth();
  const [profile, setProfile] = useState(null);

  useEffect(() => {
    api.get("/employees/me").then((res) => setProfile(res.data));
  }, []);

  return (
    <div className="dashboard">
      <header className="topbar">
        <h2>Employee Dashboard</h2>
        <div>
          <span>{user.name} ({user.role})</span>
          <button onClick={logout}>Logout</button>
        </div>
      </header>

      <main>
        <div className="stat-card">
          <p>My profile</p>
          {profile ? (
            <ul>
              <li>Employee ID: {profile.employeeId}</li>
              <li>Name: {profile.name}</li>
              <li>Email: {profile.email}</li>
              <li>Phone: {profile.phone || "-"}</li>
              <li>Designation: {profile.designation || "-"}</li>
            </ul>
          ) : (
            <h3>...</h3>
          )}
        </div>
      </main>
    </div>
  );
}