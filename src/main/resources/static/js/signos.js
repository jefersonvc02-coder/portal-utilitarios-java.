const form = document.getElementById("signos-form");
const resultCard = document.getElementById("signos-resultado");
const submitButton = form.querySelector('button[type="submit"]');
const badgeColors = ["info", "success", "warning", "danger", "dark"];
const birthDate = document.getElementById("signos-nascimento");
const today = new Date();
today.setMinutes(today.getMinutes() - today.getTimezoneOffset());
birthDate.max = today.toISOString().slice(0, 10);

function showResult(result) {
  resultCard.hidden = false;
  resultCard.dataset.state = result.sucesso ? "success" : "error";
  document.getElementById("signos-badge").dataset.color =
    badgeColors.includes(result.corBadge) ? result.corBadge : "info";
  document.getElementById("signos-badge").textContent =
    result.sucesso ? "Concluído" : "Verifique os dados";
  document.getElementById("signos-titulo").textContent = result.titulo;
  document.getElementById("signos-valor-resultado").textContent = result.valorPrincipal;
  document.getElementById("signos-detalhes").textContent = result.detalhes;
}

function showError(message) {
  showResult({
    sucesso: false,
    corBadge: "danger",
    titulo: "Erro na consulta",
    valorPrincipal: "-",
    detalhes: message
  });
}

form.addEventListener("submit", async (event) => {
  event.preventDefault();
  const request = { nascimento: birthDate.value };

  submitButton.disabled = true;
  resultCard.hidden = true;

  try {
    // Envia a data ISO ao controller; o DTO retornado pelo serviço preenche o resultado.
    const response = await fetch("/api/signos/consultar", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(request)
    });
    const result = await response.json();
    if (!response.ok || !result || typeof result.sucesso !== "boolean") {
      throw new Error(result && (result.message || result.detail) || "Resposta inválida do servidor.");
    }
    showResult(result);
  } catch (error) {
    showError(error instanceof Error ? error.message : "Falha ao consultar o serviço.");
  } finally {
    submitButton.disabled = false;
  }
});
