import { defineConfig } from "vite";
import react from "@vitejs/plugin-react";

// The dev server must stay on port 5173: the backend's CORS and redirects expect it.
export default defineConfig({
  plugins: [react()],
  server: { port: 5173, strictPort: true },
});
