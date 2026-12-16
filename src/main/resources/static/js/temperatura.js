const form = document.getElementById("temperatura-form");
const resultCard = document.getElementById("temperatura-resultado");
const submitButton = form.querySelector('button[type="submit"]');
const badgeColors = ["info", "success", "warning", "danger", "dark"];

function showResult(result) {
  resultCard.hidden = false;
  resultCard.dataset.state = result.sucesso ? "success" : "error";
  document.getElementById("temperatura-badge").dataset.color =
    badgeColors.includes(result.corBadge) ? result.corBadge : "info";
  document.getElementById("temperatura-badge").textContent =
    result.sucesso ? "Concluído" : "Verifique os dados";
  document.getElementById("temperatura-titulo").textContent = result.titulo;
  document.getElementById("temperatura-valor-resultado").textContent = result.valorPrincipal;
  document.getElementById("temperatura-detalhes").textContent = result.detalhes;
}

function showError(message) {
  showResult({
    sucesso: false,
    corBadge: "danger",
    titulo: "Erro na conversão",
    valorPrincipal: "-",
    detalhes: message
  });
}

form.addEventListener("submit", async (event) => {
  event.preventDefault();
  const formData = new FormData(form);
  const request = {
    valor: Number(formData.get("valor")),
    origem: formData.get("origem"),
    destino: formData.get("destino")
  };

  submitButton.disabled = true;
  resultCard.hidden = true;

  try {
    // Envia o JSON ao controller; o DTO retornado pelo serviço preenche a área de resultado.
    const response = await fetch("/api/temperatura/converter", {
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
