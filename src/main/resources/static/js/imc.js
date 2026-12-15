const form = document.getElementById("imc-form");
const resultCard = document.getElementById("imc-resultado");
const submitButton = form.querySelector('button[type="submit"]');
const badgeColors = ["info", "success", "warning", "danger", "dark"];

function showResult(result) {
  resultCard.hidden = false;
  resultCard.dataset.state = result.sucesso ? "success" : "error";
  document.getElementById("imc-badge").dataset.color =
    badgeColors.includes(result.corBadge) ? result.corBadge : "info";
  document.getElementById("imc-badge").textContent =
    result.sucesso ? "Concluído" : "Verifique os dados";
  document.getElementById("imc-titulo").textContent = result.titulo;
  document.getElementById("imc-valor").textContent = result.valorPrincipal;
  document.getElementById("imc-detalhes").textContent = result.detalhes;
}

function showError(message) {
  showResult({
    sucesso: false,
    corBadge: "danger",
    titulo: "Erro no cálculo do IMC",
    valorPrincipal: "-",
    detalhes: message
  });
}

form.addEventListener("submit", async (event) => {
  event.preventDefault();
  const formData = new FormData(form);
  const request = {
    peso: Number(formData.get("peso")),
    altura: Number(formData.get("altura"))
  };

  submitButton.disabled = true;
  resultCard.hidden = true;

  try {
    // Envia os campos como JSON; a resposta do serviço é o DTO exibido na tela.
    const response = await fetch("/api/imc/calcular", {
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
      throw new Error(errorMessage || "Não foi possível calcular o IMC.");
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
