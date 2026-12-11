import { createFeedbackDb, isFirebaseConfigured } from "./firebase.js";
import { addDoc, collection, serverTimestamp } from "firebase/firestore/lite";

const feedbackForm = document.querySelector("#feedback-form");

if (feedbackForm) {
  const messageField = feedbackForm.elements.message;
  const categoryField = feedbackForm.elements.category;
  const consentField = feedbackForm.elements.consent;
  const submitButton = document.querySelector("#feedback-submit");
  const status = document.querySelector("#feedback-status");
  const counter = document.querySelector("#feedback-counter");

  const setStatus = (message, state = "") => {
    status.textContent = message;
    if (state) status.dataset.state = state;
    else delete status.dataset.state;
  };

  const refreshCounter = () => {
    counter.textContent = `${messageField.value.length} / 1200`;
  };

  messageField.addEventListener("input", refreshCounter);
  refreshCounter();

  if (isFirebaseConfigured()) {
    submitButton.disabled = false;
    setStatus("El envío está activado. Tu categoría y comentario se guardarán en Firebase cuando los envíes.");
  }

  feedbackForm.addEventListener("submit", async (event) => {
    event.preventDefault();
    if (!feedbackForm.reportValidity()) return;

    const message = messageField.value.trim();
    if (message.length < 10) {
      messageField.setCustomValidity("Escribe al menos 10 caracteres, sin incluir datos personales.");
      messageField.reportValidity();
      messageField.setCustomValidity("");
      return;
    }

    submitButton.disabled = true;
    setStatus("Enviando comentario…");

    try {
      const database = createFeedbackDb();
      if (!database) throw new Error("Firebase aún no está configurado.");

      const feedbackRef = await addDoc(collection(database, "feedback"), {
        category: categoryField.value,
        message,
        consent: consentField.checked,
        consentVersion: "2026-12-11",
        consentedAt: serverTimestamp(),
        createdAt: serverTimestamp(),
      });

      feedbackForm.reset();
      refreshCounter();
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
