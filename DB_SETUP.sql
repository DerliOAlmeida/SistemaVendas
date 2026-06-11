-- Ajuste se necessário o usuário/permissões.
-- Garanta que a base 'sistema_vendas' exista no MySQL.

CREATE DATABASE IF NOT EXISTS sistema_vendas;

-- Para o usuário root (exemplo):
-- (Em muitos ambientes root já possui permissões, mas isso é só referência)
-- GRANT ALL PRIVILEGES ON sistema_vendas.* TO 'root'@'localhost';
-- FLUSH PRIVILEGES;

