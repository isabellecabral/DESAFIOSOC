CREATE TABLE funcionario (rowid bigint auto_increment PRIMARY KEY, nm_funcionario VARCHAR(255));
INSERT INTO funcionario (nm_funcionario) VALUES ('João'), ('Maria'), ('José'), ('Joana');

CREATE TABLE agenda (
    rowid BIGINT AUTO_INCREMENT PRIMARY KEY,
    nm_agenda VARCHAR(255) NOT NULL,
    periodo_disponivel VARCHAR(50) NOT NULL
);

INSERT INTO agenda (nm_agenda, periodo_disponivel) 
VALUES 
('Agenda Financeira', 'Manhã'),
('Agenda Reuniões', 'Tarde'),
('Agenda Geral', 'Ambos');


CREATE TABLE compromisso (
    rowid bigint AUTO_INCREMENT PRIMARY KEY,
    funcionario_id INTEGER NOT NULL,
    agenda_id INTEGER NOT NULL,
    descricao VARCHAR(255) NOT NULL,
    data DATE NOT NULL,
    hora TIME NOT NULL,
    FOREIGN KEY (funcionario_id) REFERENCES funcionario(rowid) ON DELETE CASCADE,
    FOREIGN KEY (agenda_id) REFERENCES agenda(rowid)
);

INSERT INTO compromisso (funcionario_id, agenda_id, descricao, data, hora)
VALUES (1, 2, 'Reunião com cliente', '2025-09-07', '16:00:00');

INSERT INTO compromisso (funcionario_id, agenda_id, descricao, data, hora)
VALUES (2, 3, 'Apresentação do projeto', '2025-09-08', '09:30:00');



ALTER TABLE compromisso
ADD CONSTRAINT fk_agenda
FOREIGN KEY (agenda_id)
REFERENCES agenda(rowid)
ON DELETE RESTRICT;

