// All calls to the Spring Boot backend go through api().
export const API_URL = "http://localhost:8080";

export class ApiError extends Error {
  constructor(message, status) {
    super(message);
    this.status = status;
  }
}

export async function api(path, options = {}) {
  let response;
  try {
    response = await fetch(API_URL + path, {
      credentials: "include", // send the session cookie
      headers: { "Content-Type": "application/json" },
      ...options,
    });
  } catch {
    throw new ApiError("Cannot reach the server. Is the backend running?", 0);
  }

  // Some responses (204, 401, 403) have no body
  const text = await response.text();
  let data = null;
  if (text) {
    try {
      data = JSON.parse(text);
    } catch {
      data = null;
    }
  }

  if (!response.ok) {
    let message = data?.message;
    if (data?.fieldErrors) {
      message = Object.values(data.fieldErrors).join(" ");
    }
    if (!message) {
      if (response.status === 401) message = "You are not signed in. Please sign in again.";
      else if (response.status === 403) message = "You are not allowed to do this.";
      else message = `Request failed (${response.status}).`;
    }
    throw new ApiError(message, response.status);
  }
  return data;
}
