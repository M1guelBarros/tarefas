ALTER TABLE `curso-database`.tarefa DROP FOREIGN KEY fk_tarefa_utilizador;
ALTER TABLE `curso-database`.tarefa DROP COLUMN criadorId;
ALTER TABLE `curso-database`.convidados DROP FOREIGN KEY convidados_ibfk_2;
ALTER TABLE `curso-database`.convidados DROP FOREIGN KEY convidados_ibfk_1;
ALTER TABLE `curso-database`.convidados DROP COLUMN utilizadorId;
ALTER TABLE `curso-database`.convidados DROP COLUMN tarefaId;


ALTER TABLE tarefa
ADD COLUMN criador_id BIGINT;

ALTER TABLE convidados
ADD COLUMN utilizador_id BIGINT;

ALTER TABLE convidados
ADD COLUMN tarefa_id BIGINT;



ALTER TABLE `curso-database`.tarefa ADD CONSTRAINT fk_tarefa_utilizador FOREIGN KEY (criador_id) REFERENCES utilizador(id) ON DELETE CASCADE;
ALTER TABLE `curso-database`.convidados ADD CONSTRAINT convidados_ibfk_2 FOREIGN KEY (utilizador_id) REFERENCES utilizador(id) ON DELETE CASCADE;