const form = document.getElementById("calculadora-form");
const resultCard = document.getElementById("calculadora-resultado");
const submitButton = form.querySelector('button[type="submit"]');
const badgeColors = ["info", "success", "warning", "danger", "dark"];

function showResult(result) {
  resultCard.hidden = false;
  resultCard.dataset.state = result.sucesso ? "success" : "error";
  document.getElementById("calculadora-badge").dataset.color =
    badgeColors.includes(result.corBadge) ? result.corBadge : "info";
  document.getElementById("calculadora-badge").textContent =
    result.sucesso ? "Concluído" : "Verifique os dados";
  document.getElementById("calculadora-titulo").textContent = result.titulo;
  document.getElementById("calculadora-valor").textContent = result.valorPrincipal;
  document.getElementById("calculadora-detalhes").textContent = result.detalhes;
}

function showError(message) {
  showResult({
    sucesso: false,
    corBadge: "danger",
    titulo: "Erro na calculadora",
    valorPrincipal: "-",
    detalhes: message
  });
}

form.addEventListener("submit", async (event) => {
  event.preventDefault();
  const formData = new FormData(form);
  const request = {
    numero1: Number(formData.get("numero1")),
    numero2: Number(formData.get("numero2")),
    operacao: formData.get("operacao")
  };

  submitButton.disabled = true;
  resultCard.hidden = true;

  try {
    // Envia os campos como JSON; a resposta do serviço é o DTO exibido na tela.
    const response = await fetch("/api/calculadora/operar", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(request)
    });
    let result;
    try {
      result = await response.json();
    } catch {
      throw new Error("O servidor retornou uma resposta inválida.");
    }
    if (!response.ok) {
      const errorMessage = result && (result.message || result.detail);
      throw new Error(errorMessage || "Não foi possível calcular.");
    }
    if (!result || typeof result.sucesso !== "boolean") {
      throw new Error("O servidor retornou dados incompletos.");
    }
    showResult(result);
  } catch (error) {
    showError(error instanceof Error ? error.message : "Falha ao consultar o serviço.");
  } finally {
    submitButton.disabled = false;
  }
});
