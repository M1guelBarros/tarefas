CREATE TABLE convidados (
  Id BIGINT PRIMARY KEY,
  tarefaId BIGINT,
  utilizadorId BIGINT,
  FOREIGN KEY (tarefaId) REFERENCES tarefa(Id),
  FOREIGN KEY (utilizadorId) REFERENCES utilizador(Id)
);