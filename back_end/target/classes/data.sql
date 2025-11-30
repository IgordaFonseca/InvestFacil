-- =========================================
-- USUÁRIO
-- =========================================
INSERT INTO usuario (cpf, nome, email, senha)
VALUES ('11111111111', 'Igor Fonseca', 'igor@example.com', '123456');

-- =========================================
-- CLASSES DE ATIVO
-- 1 = Ação
-- 2 = Fundo Imobiliário
-- 3 = ETF
-- 4 = Renda Fixa
-- =========================================
INSERT INTO classe_ativo (id, nome) VALUES (1, 'Ação');
INSERT INTO classe_ativo (id, nome) VALUES (2, 'Fundo Imobiliário');
INSERT INTO classe_ativo (id, nome) VALUES (3, 'ETF');
INSERT INTO classe_ativo (id, nome) VALUES (4, 'Renda Fixa');

-- =========================================
-- ATIVOS (PAI) - TABELA: ativo
-- Só os campos do Ativo: ticker, nome, classe_id
-- =========================================

-- 6 AÇÕES (classe_id = 1)
INSERT INTO ativo (ticker, nome, classe_id)
VALUES ('PETR4',  'Petrobras PN', 1);

INSERT INTO ativo (ticker, nome, classe_id)
VALUES ('VALE3',  'Vale ON', 1);

INSERT INTO ativo (ticker, nome, classe_id)
VALUES ('ITUB4',  'Itaú Unibanco PN', 1);

INSERT INTO ativo (ticker, nome, classe_id)
VALUES ('BBDC4',  'Bradesco PN', 1);

INSERT INTO ativo (ticker, nome, classe_id)
VALUES ('WEGE3',  'WEG ON', 1);

INSERT INTO ativo (ticker, nome, classe_id)
VALUES ('MGLU3',  'Magazine Luiza ON', 1);

-- 3 FIIs (classe_id = 2)
INSERT INTO ativo (ticker, nome, classe_id)
VALUES ('HGLG11', 'CSHG Logística', 2);

INSERT INTO ativo (ticker, nome, classe_id)
VALUES ('KNRI11', 'Kinea Renda Imobiliária', 2);

INSERT INTO ativo (ticker, nome, classe_id)
VALUES ('MXRF11', 'Maxi Renda', 2);

-- 1 ETF (classe_id = 3)
INSERT INTO ativo (ticker, nome, classe_id)
VALUES ('BOVA11', 'iShares Ibovespa', 3);

-- 2 RENDA FIXA (classe_id = 4)
INSERT INTO ativo (ticker, nome, classe_id)
VALUES ('TESOURO2029', 'Tesouro Prefixado 2029', 4);

INSERT INTO ativo (ticker, nome, classe_id)
VALUES ('CDBBX2026',   'CDB Banco X 2026', 4);

-- =========================================
-- RENDA VARIÁVEL (FILHA) - TABELA: renda_variavel
-- Campos: ticker (PK/FK), setor, bolsa, valorAtual
-- =========================================

-- RENDA VARIÁVEL (FILHA) - TABELA: renda_variavel
-- Campos: ticker, setor, bolsa, valor_atual

-- 6 AÇÕES
INSERT INTO renda_variavel (ticker, setor, bolsa, valor_atual)
VALUES ('PETR4',  'Petróleo, Gás e Biocombustíveis', 'B3', 30.00);

INSERT INTO renda_variavel (ticker, setor, bolsa, valor_atual)
VALUES ('VALE3',  'Mineração', 'B3', 70.00);

INSERT INTO renda_variavel (ticker, setor, bolsa, valor_atual)
VALUES ('ITUB4',  'Financeiro', 'B3', 28.00);

INSERT INTO renda_variavel (ticker, setor, bolsa, valor_atual)
VALUES ('BBDC4',  'Financeiro', 'B3', 20.00);

INSERT INTO renda_variavel (ticker, setor, bolsa, valor_atual)
VALUES ('WEGE3',  'Bens de Capital', 'B3', 40.00);

INSERT INTO renda_variavel (ticker, setor, bolsa, valor_atual)
VALUES ('MGLU3',  'Varejo', 'B3', 4.00);

-- 3 FIIs
INSERT INTO renda_variavel (ticker, setor, bolsa, valor_atual)
VALUES ('HGLG11', 'Logística', 'B3', 170.00);

INSERT INTO renda_variavel (ticker, setor, bolsa, valor_atual)
VALUES ('KNRI11', 'Lajes Corporativas', 'B3', 160.00);

INSERT INTO renda_variavel (ticker, setor, bolsa, valor_atual)
VALUES ('MXRF11', 'Fundo de Papel', 'B3', 10.00);

-- 1 ETF
INSERT INTO renda_variavel (ticker, setor, bolsa, valor_atual)
VALUES ('BOVA11', 'ETF Ibovespa', 'B3', 110.00);


-- =========================================
-- RENDA FIXA (FILHA) - TABELA: renda_fixa (se existir)
-- vou inserir só o ticker; demais campos podem ficar nulos
-- =========================================
INSERT INTO renda_fixa (ticker)
VALUES ('TESOURO2029');

INSERT INTO renda_fixa (ticker)
VALUES ('CDBBX2026');

-- =========================================
-- CARTEIRA (id fixo = 1)
-- =========================================
INSERT INTO carteira (id, nome, data_criacao, usuario_cpf)
VALUES (1, 'Carteira Principal', '2025-01-10', '11111111111');

-- =========================================
-- TRANSACOES (tabela: transacao)
-- PETR4 e MGLU3 com duas transações para mesma posição
-- =========================================

-- PETR4 – 2 compras
-- =========================================
-- TRANSACOES (tabela: transacao)
-- PETR4 e MGLU3 com duas transações para mesma posição
-- Campos: tipo, data, quantidade, preco_unitario, taxa, preco_total, carteira_id, ativo_ticker
-- =========================================

-- PETR4 – 2 compras
INSERT INTO transacao (tipo, data, quantidade, preco_unitario, taxa, preco_total, carteira_id, ativo_ticker)
VALUES ('COMPRA', '2025-01-10', 100, 27.50, 2.0, 2752.0, 1, 'PETR4');  -- 100*27.5 + 2.0

INSERT INTO transacao (tipo, data, quantidade, preco_unitario, taxa, preco_total, carteira_id, ativo_ticker)
VALUES ('COMPRA', '2025-02-10',  50, 30.00, 2.0, 1502.0, 1, 'PETR4');  -- 50*30 + 2.0

-- VALE3 – 1 compra
INSERT INTO transacao (tipo, data, quantidade, preco_unitario, taxa, preco_total, carteira_id, ativo_ticker)
VALUES ('COMPRA', '2025-01-15', 40, 70.00, 1.5, 2801.5, 1, 'VALE3');   -- 40*70 + 1.5

-- ITUB4 – 1 compra
INSERT INTO transacao (tipo, data, quantidade, preco_unitario, taxa, preco_total, carteira_id, ativo_ticker)
VALUES ('COMPRA', '2025-01-20', 60, 28.00, 1.2, 1681.2, 1, 'ITUB4');   -- 60*28 + 1.2

-- BBDC4 – 1 compra
INSERT INTO transacao (tipo, data, quantidade, preco_unitario, taxa, preco_total, carteira_id, ativo_ticker)
VALUES ('COMPRA', '2025-01-22', 50, 20.00, 1.0, 1001.0, 1, 'BBDC4');   -- 50*20 + 1.0

-- WEGE3 – 1 compra
INSERT INTO transacao (tipo, data, quantidade, preco_unitario, taxa, preco_total, carteira_id, ativo_ticker)
VALUES ('COMPRA', '2025-01-25', 30, 40.00, 1.0, 1201.0, 1, 'WEGE3');   -- 30*40 + 1.0

-- MGLU3 – 2 compras
INSERT INTO transacao (tipo, data, quantidade, preco_unitario, taxa, preco_total, carteira_id, ativo_ticker)
VALUES ('COMPRA', '2025-01-28', 200, 3.50, 1.0, 701.0, 1, 'MGLU3');    -- 200*3.5 + 1.0

INSERT INTO transacao (tipo, data, quantidade, preco_unitario, taxa, preco_total, carteira_id, ativo_ticker)
VALUES ('COMPRA', '2025-02-05', 100, 4.00, 1.0, 401.0, 1, 'MGLU3');    -- 100*4 + 1.0

-- HGLG11 – 1 compra
INSERT INTO transacao (tipo, data, quantidade, preco_unitario, taxa, preco_total, carteira_id, ativo_ticker)
VALUES ('COMPRA', '2025-01-18', 10, 170.00, 1.5, 1701.5, 1, 'HGLG11'); -- 10*170 + 1.5

-- KNRI11 – 1 compra
INSERT INTO transacao (tipo, data, quantidade, preco_unitario, taxa, preco_total, carteira_id, ativo_ticker)
VALUES ('COMPRA', '2025-01-19', 12, 160.00, 1.5, 1921.5, 1, 'KNRI11'); -- 12*160 + 1.5

-- MXRF11 – 1 compra
INSERT INTO transacao (tipo, data, quantidade, preco_unitario, taxa, preco_total, carteira_id, ativo_ticker)
VALUES ('COMPRA', '2025-01-21', 100, 10.00, 1.0, 1001.0, 1, 'MXRF11'); -- 100*10 + 1.0

-- BOVA11 – 1 compra
INSERT INTO transacao (tipo, data, quantidade, preco_unitario, taxa, preco_total, carteira_id, ativo_ticker)
VALUES ('COMPRA', '2025-01-23', 15, 110.00, 1.5, 1651.5, 1, 'BOVA11'); -- 15*110 + 1.5

-- TESOURO2029 – 1 compra
INSERT INTO transacao (tipo, data, quantidade, preco_unitario, taxa, preco_total, carteira_id, ativo_ticker)
VALUES ('COMPRA', '2025-01-30', 5, 1000.00, 0.0, 5000.0, 1, 'TESOURO2029'); -- 5*1000

-- CDBBX2026 – 1 compra
INSERT INTO transacao (tipo, data, quantidade, preco_unitario, taxa, preco_total, carteira_id, ativo_ticker)
VALUES ('COMPRA', '2025-02-01', 10, 500.00, 0.0, 5000.0, 1, 'CDBBX2026');  -- 10*500

-- =========================================
-- DIVIDENDOS INICIAIS
-- =========================================
-- Campos: data_com, data_pagamento, valor_pago, carteira_id, ativo_ticker

INSERT INTO dividendo (data_com, data_pagamento, valor_pago, carteira_id, ativo_ticker)
VALUES ('2025-02-10', '2025-02-15', 50.00, 1, 'PETR4');

INSERT INTO dividendo (data_com, data_pagamento, valor_pago, carteira_id, ativo_ticker)
VALUES ('2025-03-10', '2025-03-15', 65.30, 1, 'PETR4');

INSERT INTO dividendo (data_com, data_pagamento, valor_pago, carteira_id, ativo_ticker)
VALUES ('2025-04-10', '2025-04-17', 42.75, 1, 'MXRF11');

INSERT INTO dividendo (data_com, data_pagamento, valor_pago, carteira_id, ativo_ticker)
VALUES ('2025-05-10', '2025-05-18', 80.00, 1, 'BOVA11');


