INSERT INTO cliente (nome, cpf, email, telefone, endereco, data_cadastro, status_fidelidade, pontos_fidelidade) VALUES
('Ana Souza','11111111111','ana@email.com','11999990001','São Paulo - SP', CURRENT_DATE, 'Prata', 650),
('Bruno Lima','22222222222','bruno@email.com','11999990002','Osasco - SP', CURRENT_DATE, 'Bronze', 100),
('Carla Mendes','33333333333','carla@email.com','11999990003','Guarulhos - SP', CURRENT_DATE, 'Ouro', 1300);

INSERT INTO concessionaria (nome, cnpj, cidade, estado, endereco, telefone, email, status) VALUES
('Ford Morumbi','10000000000101','São Paulo','SP','Av. Morumbi, 1000','1130000001','morumbi@ford.com','ATIVA'),
('Ford Osasco','10000000000102','Osasco','SP','Rua das Flores, 200','1130000002','osasco@ford.com','ATIVA');

INSERT INTO veiculo (modelo, versao, ano, cor, placa, chassi, quilometragem_atual, data_cadastro, cliente_id, concessionaria_id) VALUES
('Ford Territory','Titanium',2024,'Preto','ABC1D23','CHASSI0001',19500,CURRENT_DATE,1,1),
('Ford Ranger','XLT',2023,'Prata','DEF4G56','CHASSI0002',44000,CURRENT_DATE,2,2),
('Ford Bronco','Sport',2024,'Azul','GHI7J89','CHASSI0003',9000,CURRENT_DATE,3,1);

INSERT INTO funcionario (nome, email, cargo, matricula, concessionaria_id) VALUES
('Marcos Silva','marcos@ford.com','Consultor de Pós-Venda','F001',1),
('Juliana Rocha','juliana@ford.com','Atendente','F002',2);

INSERT INTO venda (cliente_id, veiculo_id, concessionaria_id, data_venda, valor_venda, forma_pagamento, observacoes) VALUES
(1,1,1,'2025-02-10',210000.00,'Financiamento','Venda registrada pela concessionária'),
(2,2,2,'2024-09-15',245000.00,'À vista','Cliente empresarial'),
(3,3,1,'2025-06-20',198000.00,'Financiamento','Cliente com interesse em recompra futura');

INSERT INTO revisao (veiculo_id, concessionaria_id, data_revisao, quilometragem, tipo_revisao, descricao_servico, valor_servico, proxima_revisao_km, proxima_revisao_data) VALUES
(1,1,'2026-01-10',18000,'20 mil km','Troca de óleo e inspeção',650.00,20000,DATEADD('DAY', 20, CURRENT_DATE)),
(2,2,'2024-11-10',30000,'30 mil km','Revisão completa',1200.00,45000,DATEADD('DAY', 10, CURRENT_DATE));

INSERT INTO atendimento (cliente_id, funcionario_id, concessionaria_id, tipo_atendimento, descricao, data_atendimento, status, canal_atendimento) VALUES
(1,1,1,'Contato preventivo','Convite para próxima revisão',CURRENT_TIMESTAMP,'FINALIZADO','WhatsApp'),
(2,2,2,'Pós-venda','Cliente sem retorno recente',DATEADD('MONTH', -8, CURRENT_TIMESTAMP),'ABERTO','Telefone');

INSERT INTO campanha_fidelidade (titulo, descricao, data_inicio, data_fim, tipo_campanha, beneficio, pontuacao_gerada, status) VALUES
('Revisão Premiada','Pontos extras para quem realizar revisão na rede Ford',CURRENT_DATE,DATEADD('MONTH', 3, CURRENT_DATE),'PONTOS','300 pontos extras',300,'ATIVA'),
('Check-up Ford','Check-up gratuito para clientes sem atendimento recente',CURRENT_DATE,DATEADD('MONTH', 2, CURRENT_DATE),'RETENCAO','Check-up gratuito',100,'ATIVA');
