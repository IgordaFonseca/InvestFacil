const API_BASE_URL = "http://localhost:8080/api";

document.addEventListener("DOMContentLoaded", () => {
  const cpf = localStorage.getItem("investfacil_cpf");
  const nome = localStorage.getItem("investfacil_nome") || "";
  const usuarioLabel = document.getElementById("usuario-nome-label");
  const messageEl = document.getElementById("dashboard-message");

   // >>> LOGOUT <<<
  if (btnLogout) {
    btnLogout.addEventListener("click", () => {
      localStorage.removeItem("investfacil_cpf");
      localStorage.removeItem("investfacil_nome");
      window.location.href = "index.html";
    });
  }

  if (!cpf) {
    if (messageEl) {
      messageEl.textContent =
        "Nenhum usuário logado. Você será redirecionado para o login.";
      messageEl.className = "form-message error";
    }
    setTimeout(() => {
      window.location.href = "index.html";
    }, 1200);
    return;
  }

  if (usuarioLabel && nome) {
    usuarioLabel.textContent = nome;
  }

  if (!cpf) {
    if (messageEl) {
      messageEl.textContent =
        "Nenhum usuário logado. Você será redirecionado para o login.";
      messageEl.className = "form-message error";
    }
    setTimeout(() => {
      window.location.href = "index.html";
    }, 1200);
    return;
  }

  carregarCarteiras(cpf);
});

/**
 * Carrega carteiras do usuário logado e preenche o select.
 */
async function carregarCarteiras(cpf) {
  const selectCarteira = document.getElementById("select-carteira");
  const messageEl = document.getElementById("dashboard-message");

  try {
    const resp = await fetch(
      `${API_BASE_URL}/carteiras/usuario/${cpf}`
    );

    if (!resp.ok) {
      throw new Error("Erro ao buscar carteiras");
    }

    const carteiras = await resp.json();

    if (!Array.isArray(carteiras) || carteiras.length === 0) {
      if (messageEl) {
        messageEl.textContent =
          "Nenhuma carteira encontrada. Crie uma carteira no backend.";
        messageEl.className = "form-message error";
      }
      return;
    }

    // Preenche o select
    selectCarteira.innerHTML = "";
    carteiras.forEach((c) => {
      const opt = document.createElement("option");
      opt.value = c.id;
      opt.textContent = c.nome || `Carteira ${c.id}`;
      selectCarteira.appendChild(opt);
    });

    // Quando trocar a carteira selecionada
    selectCarteira.addEventListener("change", () => {
      const id = selectCarteira.value;
      carregarPosicoesCarteira(id);
    });

    // Carregar posições da primeira carteira por padrão
    carregarPosicoesCarteira(selectCarteira.value);
  } catch (error) {
    console.error(error);
    if (messageEl) {
      messageEl.textContent =
        "Erro de conexão ao carregar carteiras.";
      messageEl.className = "form-message error";
    }
  }
}

/**
 * Busca posicoes da carteira escolhida
 * GET /api/posicoes/carteira/{carteiraId}
 */
async function carregarPosicoesCarteira(carteiraId) {
  const messageEl = document.getElementById("dashboard-message");
  const totalEl = document.getElementById("valor-total-geral");
  const listaClassesEl = document.getElementById("lista-classes");
  const infoAtivosEl = document.getElementById("total-ativos-info");

  messageEl.textContent = "";
  messageEl.className = "form-message";

  try {
    const resp = await fetch(
      `${API_BASE_URL}/posicoes/carteira/${carteiraId}`
    );

    if (!resp.ok) {
      throw new Error("Erro ao buscar posições");
    }

    const posicoes = await resp.json();

    if (!Array.isArray(posicoes) || posicoes.length === 0) {
      if (totalEl) totalEl.textContent = "R$ 0,00";
      if (listaClassesEl) listaClassesEl.innerHTML = "";
      if (infoAtivosEl) infoAtivosEl.textContent = "Nenhum ativo na carteira.";
      return;
    }

    // Processar para agrupar por classe
    const { totalGeral, grupos, totalAtivos } = processarPosicoes(posicoes);

    // Atualiza total geral
    if (totalEl) {
      totalEl.textContent = formatarMoeda(totalGeral);
    }

    // Info "Meus Ativos (X)"
    if (infoAtivosEl) {
      infoAtivosEl.textContent = `Ativos: ${totalAtivos}`;
    }

    // Renderiza as classes
    if (listaClassesEl) {
      renderizarClasses(listaClassesEl, grupos);
    }
  } catch (error) {
    console.error(error);
    if (messageEl) {
      messageEl.textContent =
        "Erro de conexão ao carregar posições da carteira.";
      messageEl.className = "form-message error";
    }
  }
}

/**
 * Agrupa posicoes por classe de ativo e calcula totais.
 */
function processarPosicoes(posicoes) {
  let totalGeral = 0;
  let totalAtivos = posicoes.length;
  const grupos = {}; // {classeNome: { total: number, ativos: []}}

  posicoes.forEach((p) => {
    const quantidade = p.quantidade || 0;
    const precoMedio = p.precoMedio || 0;
    // Se o backend já manda valorTotal, usa; senão calcula
    let valorTotal =
      p.valorTotal != null
        ? p.valorTotal
        : quantidade * precoMedio;

    const ativo = p.ativo || {};
    const classe =
      (ativo.classeAtivo && ativo.classeAtivo.nome) ||
      "Sem classe";

    totalGeral += valorTotal;

    if (!grupos[classe]) {
      grupos[classe] = {
        total: 0,
        ativos: [],
      };
    }

    grupos[classe].total += valorTotal;
    grupos[classe].ativos.push({
      ticker: ativo.ticker || "",
      nome: ativo.nome || "",
      quantidade,
      precoMedio,
      valorTotal,
    });
  });

  return { totalGeral, grupos, totalAtivos };
}

/**
 * Renderiza cards para cada classe de ativo.
 */
function renderizarClasses(container, grupos) {
  container.innerHTML = "";

  const nomesClasses = Object.keys(grupos).sort();

  nomesClasses.forEach((classeNome) => {
    const grupo = grupos[classeNome];
    const totalClasse = grupo.total;
    const qtdAtivos = grupo.ativos.length;

    const card = document.createElement("div");
    card.className = "classe-card";

    // Header (linha clicável)
    const header = document.createElement("div");
    header.className = "classe-header";

    // Col 1 - nome da classe
    const colNome = document.createElement("div");
    colNome.className = "classe-nome";
    colNome.textContent = classeNome;

    // Col 2 - Ativos
    const colQtd = document.createElement("div");
    colQtd.innerHTML = `
      <div class="classe-col-label">Ativos</div>
      <div class="classe-col-value">${qtdAtivos}</div>
    `;

    // Col 3 - Valor total
    const colValor = document.createElement("div");
    colValor.innerHTML = `
      <div class="classe-col-label">Valor total</div>
      <div class="classe-col-value">${formatarMoeda(
        totalClasse
      )}</div>
    `;

    // Col 4 - Placeholder para "Variação" ou similar (por enquanto só traço)
    const colVariacao = document.createElement("div");
    colVariacao.innerHTML = `
      <div class="classe-col-label">Variação</div>
      <div class="classe-col-value">-</div>
    `;

    // Col 5 - ícone de abrir/fechar
    const colToggle = document.createElement("div");
    colToggle.className = "classe-toggle-icon";
    colToggle.textContent = "▾";

    header.appendChild(colNome);
    header.appendChild(colQtd);
    header.appendChild(colValor);
    header.appendChild(colVariacao);
    header.appendChild(colToggle);

    // Detalhes (tabela de ativos)
    const detalhes = document.createElement("div");
    detalhes.className = "classe-detalhes";
    detalhes.style.display = "none";

    const tabela = document.createElement("table");
    tabela.innerHTML = `
      <thead>
        <tr>
          <th>Ativo</th>
          <th>Quant.</th>
          <th>Preço Médio</th>
          <th>Valor Total</th>
        </tr>
      </thead>
      <tbody></tbody>
    `;
    const tbody = tabela.querySelector("tbody");

    grupo.ativos.forEach((a) => {
      const tr = document.createElement("tr");
      tr.innerHTML = `
        <td>${a.ticker}</td>
        <td>${a.quantidade}</td>
        <td>${formatarMoeda(a.precoMedio)}</td>
        <td class="td-valor">${formatarMoeda(a.valorTotal)}</td>
      `;
      tbody.appendChild(tr);
    });

    detalhes.appendChild(tabela);

    // Click para abrir/fechar
    let aberto = false;
    header.addEventListener("click", () => {
      aberto = !aberto;
      detalhes.style.display = aberto ? "block" : "none";
      colToggle.textContent = aberto ? "▴" : "▾";
    });

    card.appendChild(header);
    card.appendChild(detalhes);
    container.appendChild(card);
  });
}

/**
 * Formata número para moeda BRL
 */
function formatarMoeda(valor) {
  return (valor || 0).toLocaleString("pt-BR", {
    style: "currency",
    currency: "BRL",
  });
}
