// js/auth.js
const API_BASE_URL = "http://localhost:8080/api";

document.addEventListener("DOMContentLoaded", () => {
  const loginForm = document.getElementById("login-form");
  const cadastroForm = document.getElementById("cadastro-form");

  if (loginForm) {
    loginForm.addEventListener("submit", handleLogin);
  }

  if (cadastroForm) {
    cadastroForm.addEventListener("submit", handleCadastro);
  }

  // Máscara simples de CPF (opcional)
  const cpfInputs = document.querySelectorAll('input[id="cpf"]');
  cpfInputs.forEach((input) => {
    input.addEventListener("input", () => {
      let v = input.value.replace(/\D/g, "");
      if (v.length > 11) v = v.slice(0, 11);
      v = v.replace(/(\d{3})(\d)/, "$1.$2");
      v = v.replace(/(\d{3})(\d)/, "$1.$2");
      v = v.replace(/(\d{3})(\d{1,2})$/, "$1-$2");
      input.value = v;
    });
  });
});

async function handleLogin(event) {
  event.preventDefault();
  const cpfInput = document.querySelector("#cpf");
  const senhaInput = document.querySelector("#senha");
  const messageEl = document.querySelector("#login-message");

  const cpf = cpfInput.value.replace(/\D/g, "");
  const senha = senhaInput.value;

  messageEl.textContent = "";
  messageEl.className = "form-message";

  if (!cpf || !senha) {
    messageEl.textContent = "Preencha CPF e senha.";
    messageEl.classList.add("error");
    return;
  }

  try {
    const resp = await fetch(`${API_BASE_URL}/usuarios/${cpf}`);

    if (!resp.ok) {
      if (resp.status === 404) {
        messageEl.textContent = "Usuário não encontrado.";
      } else {
        messageEl.textContent = "Erro ao buscar usuário.";
      }
      messageEl.classList.add("error");
      return;
    }

    const usuario = await resp.json();

    if (usuario.senha !== senha) {
      messageEl.textContent = "Senha incorreta.";
      messageEl.classList.add("error");
      return;
    }

    messageEl.textContent = "Login realizado com sucesso!";
    messageEl.classList.add("success");

    // Aqui depois você pode salvar info em localStorage e ir para o dashboard
    setTimeout(() => {
      window.location.href = "dashboard.html"; // futura tela da carteira
    }, 800);
  } catch (error) {
    console.error(error);
    messageEl.textContent = "Erro de conexão com o servidor.";
    messageEl.classList.add("error");
  }
}

async function handleCadastro(event) {
  event.preventDefault();
  const nomeInput = document.querySelector("#nome");
  const cpfInput = document.querySelector("#cpf");
  const emailInput = document.querySelector("#email");
  const senhaInput = document.querySelector("#senha");
  const termsCheckbox = document.querySelector("#terms");
  const messageEl = document.querySelector("#cadastro-message");

  const nome = nomeInput.value.trim();
  const cpf = cpfInput.value.replace(/\D/g, "");
  const email = emailInput.value.trim();
  const senha = senhaInput.value;

  messageEl.textContent = "";
  messageEl.className = "form-message";

  if (!termsCheckbox.checked) {
    messageEl.textContent = "Você precisa aceitar os termos de uso.";
    messageEl.classList.add("error");
    return;
  }

  if (!nome || !cpf || !email || !senha) {
    messageEl.textContent = "Preencha todos os campos.";
    messageEl.classList.add("error");
    return;
  }

  const usuarioDTO = {
    cpf,
    nome,
    email,
    senha,
  };

  try {
    const resp = await fetch(`${API_BASE_URL}/usuarios`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(usuarioDTO),
    });

    if (!resp.ok) {
      const text = await resp.text();
      console.error("Erro backend:", text);
      messageEl.textContent = "Erro ao cadastrar usuário.";
      messageEl.classList.add("error");
      return;
    }

    messageEl.textContent = "Cadastro realizado com sucesso! Redirecionando...";
    messageEl.classList.add("success");

    setTimeout(() => {
      window.location.href = "index.html";
    }, 1000);
  } catch (error) {
    console.error(error);
    messageEl.textContent = "Erro de conexão com o servidor.";
    messageEl.classList.add("error");
  }

    localStorage.setItem("investfacil_cpf", cpf);
    localStorage.setItem("investfacil_nome", usuario.nome || "");
    
}
