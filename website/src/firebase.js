import { initializeApp } from "firebase/app";
import { initializeAppCheck, ReCaptchaEnterpriseProvider } from "firebase/app-check";
import { getFirestore } from "firebase/firestore/lite";

const configuration = {
  apiKey: import.meta.env.VITE_FIREBASE_API_KEY,
  projectId: import.meta.env.VITE_FIREBASE_PROJECT_ID,
  appId: import.meta.env.VITE_FIREBASE_APP_ID,
  recaptchaEnterpriseKey: import.meta.env.VITE_RECAPTCHA_ENTERPRISE_KEY,
};

const hasFirebaseConfiguration = Object.values(configuration).every(
  (value) => typeof value === "string" && value.trim() !== "" && !value.startsWith("replace_"),
);
const feedbackEnabled = import.meta.env.VITE_FEEDBACK_ENABLED === "true";

let database;

export function isFirebaseConfigured() {
  return hasFirebaseConfiguration && feedbackEnabled;
}

export function createFeedbackDb() {
  if (!isFirebaseConfigured()) return null;
  if (database) return database;

  const app = initializeApp({
    apiKey: configuration.apiKey,
    projectId: configuration.projectId,
    appId: configuration.appId,
  }, "ancla-website-feedback");

  initializeAppCheck(app, {
    provider: new ReCaptchaEnterpriseProvider(configuration.recaptchaEnterpriseKey),
    isTokenAutoRefreshEnabled: true,
  });

  database = getFirestore(app);
  return database;
}
