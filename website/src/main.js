import { createFeedbackDb, isFirebaseConfigured } from "./firebase.js";
import { addDoc, collection, serverTimestamp } from "firebase/firestore/lite";

const feedbackForm = document.querySelector("#feedback-form");

if (feedbackForm) {
  const categoryField = feedbackForm.elements.category;
  const areaField = feedbackForm.elements.area;
  const aspectField = feedbackForm.elements.aspect;
  const consentField = feedbackForm.elements.consent;
  const ageField = feedbackForm.elements.ageConfirmed;
  const submitButton = document.querySelector("#feedback-submit");
  const status = document.querySelector("#feedback-status");

  const setStatus = (message, state = "") => {
    status.textContent = message;
    if (state) status.dataset.state = state;
    else delete status.dataset.state;
  };

  if (isFirebaseConfigured()) {
    submitButton.disabled = false;
    setStatus("El envío está activado. Tus selecciones se guardarán en Firebase cuando las envíes.");
  }

  feedbackForm.addEventListener("submit", async (event) => {
    event.preventDefault();
    if (!feedbackForm.reportValidity()) return;

    submitButton.disabled = true;
    setStatus("Enviando comentario…");

    try {
      const database = createFeedbackDb();
      if (!database) throw new Error("Firebase aún no está configurado.");

      const feedbackRef = await addDoc(collection(database, "feedback"), {
        category: categoryField.value,
        area: areaField.value,
        aspect: aspectField.value,
        consent: consentField.checked,
        consentVersion: "2026-12-11",
        ageConfirmed: ageField.checked,
        consentedAt: serverTimestamp(),
        createdAt: serverTimestamp(),
      });

      feedbackForm.reset();
      setStatus(`Gracias. Tu comentario se ha recibido. Guarda este código para cualquier solicitud sobre él: ${feedbackRef.id}`, "success");
    } catch {
      setStatus("No se pudo enviar ahora. Tu comentario no se ha confirmado; inténtalo más tarde.", "error");
    } finally {
      submitButton.disabled = !isFirebaseConfigured();
    }
  });
}

if ("IntersectionObserver" in window) {
  const revealItems = document.querySelectorAll(".section-heading, .card, .helpline-card, .privacy-point, .urgent-note, .feedback-panel");
  revealItems.forEach((item) => item.classList.add("reveal"));
  const observer = new IntersectionObserver((entries, currentObserver) => {
    entries.forEach((entry) => {
      if (entry.isIntersecting) {
        entry.target.classList.add("is-visible");
        currentObserver.unobserve(entry.target);
      }
    });
  }, { threshold: 0.12 });
  revealItems.forEach((item) => observer.observe(item));
}
