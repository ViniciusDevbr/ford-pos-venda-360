CREATE TABLE cliente (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    cpf VARCHAR(20) NOT NULL UNIQUE,
    email VARCHAR(120) NOT NULL,
    telefone VARCHAR(30) NOT NULL,
    endereco VARCHAR(180),
    data_cadastro DATE,
    status_fidelidade VARCHAR(30),
    pontos_fidelidade INT
);

CREATE TABLE concessionaria (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    cnpj VARCHAR(30) NOT NULL UNIQUE,
    cidade VARCHAR(80) NOT NULL,
    estado VARCHAR(2) NOT NULL,
    endereco VARCHAR(180),
    telefone VARCHAR(30),
    email VARCHAR(120),
    status VARCHAR(30)
);

CREATE TABLE veiculo (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    modelo VARCHAR(80) NOT NULL,
    versao VARCHAR(80),
    ano INT NOT NULL,
    cor VARCHAR(40),
    placa VARCHAR(20) NOT NULL UNIQUE,
    chassi VARCHAR(40) NOT NULL UNIQUE,
    quilometragem_atual INT,
    data_cadastro DATE,
    cliente_id BIGINT,
    concessionaria_id BIGINT,
    CONSTRAINT fk_veiculo_cliente FOREIGN KEY (cliente_id) REFERENCES cliente(id),
    CONSTRAINT fk_veiculo_concessionaria FOREIGN KEY (concessionaria_id) REFERENCES concessionaria(id)
);

CREATE TABLE funcionario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(120) NOT NULL,
    cargo VARCHAR(80) NOT NULL,
    matricula VARCHAR(40) NOT NULL,
    concessionaria_id BIGINT,
    CONSTRAINT fk_funcionario_concessionaria FOREIGN KEY (concessionaria_id) REFERENCES concessionaria(id)
);

CREATE TABLE venda (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cliente_id BIGINT,
    veiculo_id BIGINT,
    concessionaria_id BIGINT,
    data_venda DATE,
    valor_venda DECIMAL(12,2),
    forma_pagamento VARCHAR(60),
    observacoes VARCHAR(255),
    CONSTRAINT fk_venda_cliente FOREIGN KEY (cliente_id) REFERENCES cliente(id),
    CONSTRAINT fk_venda_veiculo FOREIGN KEY (veiculo_id) REFERENCES veiculo(id),
    CONSTRAINT fk_venda_concessionaria FOREIGN KEY (concessionaria_id) REFERENCES concessionaria(id)
);

CREATE TABLE revisao (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    veiculo_id BIGINT,
    concessionaria_id BIGINT,
    data_revisao DATE,
    quilometragem INT,
    tipo_revisao VARCHAR(80),
    descricao_servico VARCHAR(255),
    valor_servico DECIMAL(10,2),
    proxima_revisao_km INT,
    proxima_revisao_data DATE,
    CONSTRAINT fk_revisao_veiculo FOREIGN KEY (veiculo_id) REFERENCES veiculo(id),
    CONSTRAINT fk_revisao_concessionaria FOREIGN KEY (concessionaria_id) REFERENCES concessionaria(id)
);

CREATE TABLE atendimento (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cliente_id BIGINT,
    funcionario_id BIGINT,
    concessionaria_id BIGINT,
    tipo_atendimento VARCHAR(80) NOT NULL,
    descricao VARCHAR(255),
    data_atendimento TIMESTAMP,
    status VARCHAR(40),
    canal_atendimento VARCHAR(40),
    CONSTRAINT fk_atendimento_cliente FOREIGN KEY (cliente_id) REFERENCES cliente(id),
    CONSTRAINT fk_atendimento_funcionario FOREIGN KEY (funcionario_id) REFERENCES funcionario(id),
    CONSTRAINT fk_atendimento_concessionaria FOREIGN KEY (concessionaria_id) REFERENCES concessionaria(id)
);

CREATE TABLE campanha_fidelidade (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(120) NOT NULL,
    descricao VARCHAR(255),
    data_inicio DATE NOT NULL,
    data_fim DATE NOT NULL,
    tipo_campanha VARCHAR(80),
    beneficio VARCHAR(120),
    pontuacao_gerada INT,
    status VARCHAR(40)
);
