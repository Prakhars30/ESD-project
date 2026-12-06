import { useEffect, useState } from "react";
import { api } from "./api";
import LoginPage from "./LoginPage";
import FacultyPage from "./FacultyPage";
import AdminPage from "./AdminPage";
import "./App.css";

export default function App() {
  const [me, setMe] = useState(null);
  const [loading, setLoading] = useState(true);
  const [loginMessage, setLoginMessage] = useState("");

  useEffect(() => {
    api("/api/me")
      .then((user) => setMe(user))
      .catch((err) => {
        if (err.status !== 401) setLoginMessage(err.message);
      })
      .finally(() => setLoading(false));
  }, []);

  async function logout() {
    try {
      await api("/api/logout", { method: "POST" });
    } catch {
      // even if this fails, show the login page
    }
    setMe(null);
    window.history.replaceState(null, "", "/");
  }

  if (loading) return <p className="center muted">Loading…</p>;
  if (!me) return <LoginPage message={loginMessage} />;

  return (
    <div className="app">
      <header className="topbar">
        <strong>Course TA Registration</strong>
        <div className="user">
          <span>
            {me.name} · {me.role === "ADMIN" ? "Admin" : "Faculty"}
          </span>
          <button onClick={logout}>Log out</button>
        </div>
      </header>
      <main>{me.role === "ADMIN" ? <AdminPage /> : <FacultyPage />}</main>
    </div>
  );
}
