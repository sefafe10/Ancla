import { resolve } from "node:path";
import { defineConfig } from "vite";

const siteRoot = resolve(process.cwd(), "website");

export default defineConfig({
  root: siteRoot,
  envDir: process.cwd(),
  base: "/",
  build: {
    outDir: resolve(siteRoot, "dist"),
    emptyOutDir: true,
    rollupOptions: {
      input: {
        home: resolve(siteRoot, "index.html"),
        privacy: resolve(siteRoot, "privacy.html"),
      },
    },
  },
});
