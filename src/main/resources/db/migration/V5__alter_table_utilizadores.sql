ALTER TABLE `curso-database`.tarefa DROP FOREIGN KEY fk_tarefa_utilizador;
ALTER TABLE `curso-database`.convidados DROP FOREIGN KEY convidados_ibfk_2;


ALTER TABLE `curso-database`.utilizador MODIFY COLUMN Id bigint auto_increment NOT NULL;

ALTER TABLE `curso-database`.tarefa ADD CONSTRAINT fk_tarefa_utilizador FOREIGN KEY (criadorId) REFERENCES utilizador(id) ON DELETE CASCADE;
ALTER TABLE `curso-database`.convidados ADD CONSTRAINT convidados_ibfk_2 FOREIGN KEY (utilizadorId) REFERENCES utilizador(id) ON DELETE CASCADE;