ALTER TABLE tarefa
ADD COLUMN criadorId BIGINT;

ALTER TABLE tarefa
ADD CONSTRAINT fk_tarefa_utilizador
FOREIGN KEY (criadorId) REFERENCES utilizador(Id);