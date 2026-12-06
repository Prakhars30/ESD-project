import { useEffect, useState } from "react";
import { api } from "./api";

export default function AdminPage() {
  const [tas, setTas] = useState([]);
  const [search, setSearch] = useState("");
  const [message, setMessage] = useState(null);

  async function load() {
    try {
      setTas(await api("/api/admin/tas"));
    } catch (err) {
      setMessage({ type: "error", text: err.message });
    }
  }

  useEffect(() => {
    load();
  }, []);

  async function handleRemove(ta) {
    if (!window.confirm(`Remove ${ta.studentName} as TA for ${ta.courseCode}?`)) return;
    setMessage(null);
    try {
      await api(`/api/admin/tas/${ta.id}`, { method: "DELETE" });
      setMessage({ type: "success", text: "TA allocation removed." });
      load();
    } catch (err) {
      setMessage({ type: "error", text: err.message });
    }
  }

  const term = search.trim().toLowerCase();
  const shown = tas.filter((ta) =>
    `${ta.courseCode} ${ta.courseName} ${ta.rollNumber} ${ta.studentName}`.toLowerCase().includes(term)
  );

  return (
    <section className="card">
      <h2>All TA allocations</h2>
      <input
        className="search"
        placeholder="Search by course, roll number or name"
        value={search}
        onChange={(e) => setSearch(e.target.value)}
      />
      {message && <p className={`alert ${message.type}`}>{message.text}</p>}

      {shown.length === 0 ? (
        <p className="muted">No TA allocations found.</p>
      ) : (
        <table>
          <thead>
            <tr>
              <th>Course</th>
              <th>Roll number</th>
              <th>Student</th>
              <th>Email</th>
              <th></th>
            </tr>
          </thead>
          <tbody>
            {shown.map((ta) => (
              <tr key={ta.id}>
                <td>{ta.courseCode} – {ta.courseName}</td>
                <td>{ta.rollNumber}</td>
                <td>{ta.studentName}</td>
                <td>{ta.studentEmail}</td>
                <td>
                  <button className="danger" onClick={() => handleRemove(ta)}>Remove</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </section>
  );
}
