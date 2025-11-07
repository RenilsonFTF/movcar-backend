CREATE TABLE enderecos (
    id BIGSERIAL PRIMARY KEY,
    cep VARCHAR(8) NOT NULL,
    logradouro VARCHAR(255) NOT NULL,
    numero VARCHAR(50) NOT NULL,
    complemento VARCHAR(255),
    bairro VARCHAR(100) NOT NULL,
    cidade VARCHAR(100) NOT NULL,
    estado VARCHAR(2) NOT NULL
);

CREATE TABLE clientes (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    telefone VARCHAR(20) NOT NULL UNIQUE,
    endereco_id BIGINT REFERENCES enderecos(id)
);

CREATE TABLE servicos (
    id BIGSERIAL PRIMARY KEY,
    tipo VARCHAR(50) NOT NULL,
    nome VARCHAR(255) NOT NULL,
    variante VARCHAR(100),
    preco NUMERIC(10, 2),
    ativo BOOLEAN NOT NULL DEFAULT true
);

CREATE TABLE agendamentos (
    id BIGSERIAL PRIMARY KEY,
    cliente_id BIGINT NOT NULL REFERENCES clientes(id),
    data_agendamento TIMESTAMP NOT NULL,
    observacao TEXT,
    valor_total NUMERIC(10, 2) NOT NULL,
    sob_consulta BOOLEAN NOT NULL DEFAULT false,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE itens_agendamento (
    id BIGSERIAL PRIMARY KEY,
    agendamento_id BIGINT NOT NULL REFERENCES agendamentos(id),
    servico_id BIGINT NOT NULL REFERENCES servicos(id),
    quantidade INTEGER NOT NULL,
    preco_praticado NUMERIC(10, 2) NOT NULL
);

CREATE INDEX idx_clientes_telefone ON clientes(telefone);
CREATE INDEX idx_agendamentos_cliente ON agendamentos(cliente_id);
CREATE INDEX idx_servicos_tipo ON servicos(tipo);
CREATE INDEX idx_itens_agendamento_agendamento ON itens_agendamento(agendamento_id);
