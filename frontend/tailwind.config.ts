import type { Config } from "tailwindcss";

export default {
  content: ["./index.html", "./src/**/*.{ts,tsx}"],
  theme: {
    extend: {
      colors: {
        canvas: "#f4efe6",
        ink: "#182126",
        coral: "#de6b48",
        teal: "#1f6f78",
        moss: "#517664",
        sand: "#eadfcb",
        steel: "#5d6d7e",
      },
      boxShadow: {
        panel: "0 16px 50px rgba(24, 33, 38, 0.08)",
      },
      fontFamily: {
        display: ["Space Grotesk", "sans-serif"],
        body: ["Manrope", "sans-serif"],
      },
    },
  },
  plugins: [],
} satisfies Config;

