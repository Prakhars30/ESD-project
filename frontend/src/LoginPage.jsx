import { API_URL } from "./api";

export default function LoginPage({ message }) {
  const params = new URLSearchParams(window.location.search);
  const notRegistered = params.get("error") === "not_registered";

  function signIn() {
    window.location.href = API_URL + "/oauth2/authorization/google";
  }

  return (
    <div className="login-card">
      <h1>Course TA Registration</h1>
      <p className="muted">Academic ERP · Faculty and Admin portal</p>

      {notRegistered && (
        <p className="alert error">
          That Google account is not registered as faculty or admin. Please use another account.
        </p>
      )}
      {message && <p className="alert error">{message}</p>}

      <button className="primary" onClick={signIn}>
        Sign in with Google
      </button>
    </div>
  );
}
