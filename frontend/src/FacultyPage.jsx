import { useEffect, useState } from "react";
import { api } from "./api";

export default function FacultyPage() {
  const [courses, setCourses] = useState([]);
  const [students, setStudents] = useState([]);
  const [tas, setTas] = useState([]);
  const [courseId, setCourseId] = useState("");
  const [studentId, setStudentId] = useState("");
  const [message, setMessage] = useState(null); // { type: "error" | "success", text }
  const [saving, setSaving] = useState(false);

  async function loadAll() {
    try {
      const [c, s, t] = await Promise.all([
        api("/api/faculty/courses"),
        api("/api/faculty/students"),
        api("/api/faculty/tas"),
      ]);
      setCourses(c);
      setStudents(s);
      setTas(t);
    } catch (err) {
      setMessage({ type: "error", text: err.message });
    }
  }

  useEffect(() => {
    loadAll();
  }, []);

  async function handleSubmit(event) {
    event.preventDefault();
    setMessage(null);

    // Client-side validation
    if (!courseId || !studentId) {
      setMessage({ type: "error", text: "Please choose both a course and a student." });
      return;
    }

    setSaving(true);
    try {
      const ta = await api("/api/faculty/tas", {
        method: "POST",
        body: JSON.stringify({ courseId: Number(courseId), studentId: Number(studentId) }),
      });
      setMessage({ type: "success", text: `${ta.studentName} is now a TA for ${ta.courseCode}.` });
      setStudentId("");
      setTas(await api("/api/faculty/tas"));
    } catch (err) {
      setMessage({ type: "error", text: err.message });
    } finally {
      setSaving(false);
    }
  }

  async function handleRemove(ta) {
    if (!window.confirm(`Remove ${ta.studentName} as TA for ${ta.courseCode}?`)) return;
    setMessage(null);
    try {
      await api(`/api/faculty/tas/${ta.id}`, { method: "DELETE" });
      setMessage({ type: "success", text: `${ta.studentName} is no longer a TA for ${ta.courseCode}.` });
      setTas(await api("/api/faculty/tas"));
    } catch (err) {
      setMessage({ type: "error", text: err.message });
    }
  }

  return (
    <>
      <section className="card">
        <h2>Register a TA</h2>
        {courses.length === 0 && (
          <p className="muted">You are not teaching any course yet, so you cannot register TAs.</p>
        )}
        <form onSubmit={handleSubmit} className="ta-form">
          <label>
            Course you teach
            <select value={courseId} onChange={(e) => setCourseId(e.target.value)}>
              <option value="">-- Select a course --</option>
              {courses.map((c) => (
                <option key={c.id} value={c.id}>
                  {c.courseCode} – {c.name}
                </option>
              ))}
            </select>
          </label>

          <label>
            Student
            <select value={studentId} onChange={(e) => setStudentId(e.target.value)}>
              <option value="">-- Select a student --</option>
              {students.map((s) => (
                <option key={s.id} value={s.id}>
                  {s.rollNumber} – {s.name}
                </option>
              ))}
            </select>
          </label>

          <button className="primary" type="submit" disabled={saving}>
            {saving ? "Saving…" : "Register as TA"}
          </button>
        </form>

        {message && <p className={`alert ${message.type}`}>{message.text}</p>}
      </section>

      <section className="card">
        <h2>TAs of my courses</h2>
        {tas.length === 0 ? (
          <p className="muted">No TAs registered yet.</p>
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
              {tas.map((ta) => (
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
    </>
  );
}
