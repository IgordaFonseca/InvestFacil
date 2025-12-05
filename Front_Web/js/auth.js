
const API_BASE_URL = "http://localhost:8080/api";

console.log("auth.js foi carregado");

document.addEventListener("DOMContentLoaded", () => {
  console.log("DOM carregado na página de login");

  const loginForm = document.getElementById("login-form");
  console.log("loginForm encontrado?", !!loginForm);

  if (loginForm) {
    loginForm.addEventListener("submit", handleLogin);
  }
});

async function handleLogin(event) {
  event.preventDefault();
  console.log("handleLogin foi chamado");

  const cpfInput = document.querySelector("#cpf");
  const senhaInput = document.querySelector("#senha");

  const cpf = cpfInput.value.replace(/\D/g, "");
  const senha = senhaInput.value;

  console.log("CPF digitado:", cpf);
  console.log("Senha digitada:", senha);

  localStorage.setItem("investfacil_cpf", cpf);
  localStorage.setItem("investfacil_nome", "Usuario Teste");

  console.log("CPF salvo no localStorage. Redirecionando para dashboard...");
  window.location.href = "dashboard.html";
}

