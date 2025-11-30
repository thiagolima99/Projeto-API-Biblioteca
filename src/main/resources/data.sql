-- ===============================
-- CATEGORIAS
-- ===============================
INSERT INTO categoria (id, nome) VALUES (1, 'Fantasia');
INSERT INTO categoria (id, nome) VALUES (2, 'Terror');
INSERT INTO categoria (id, nome) VALUES (3, 'Tecnologia');

-- ===============================
-- AUTORES
-- ===============================
INSERT INTO autor (id, nome) VALUES (1, 'J. K. Rowling');
INSERT INTO autor (id, nome) VALUES (2, 'Stephen King');
INSERT INTO autor (id, nome) VALUES (3, 'Robert C. Martin');

-- ===============================
-- EDITORAS
-- ===============================
INSERT INTO editora (id, nome, endereco) VALUES (1, 'Editora Fantástica', 'Rua A, 123');
INSERT INTO editora (id, nome, endereco) VALUES (2, 'Dark House', 'Rua Sombria, 666');
INSERT INTO editora (id, nome, endereco) VALUES (3, 'TechPress', 'Av Tecnologia, 2025');

-- ===============================
-- LIVROS
-- ===============================
INSERT INTO livro (id, titulo, isbn, autor_id, editora_id, categoria_id)
VALUES (1, 'Harry Potter', 'ISBN001', 1, 1, 1);

INSERT INTO livro (id, titulo, isbn, autor_id, editora_id, categoria_id)
VALUES (2, 'It - A Coisa', 'ISBN002', 2, 2, 2);

INSERT INTO livro (id, titulo, isbn, autor_id, editora_id, categoria_id)
VALUES (3, 'Clean Code', 'ISBN003', 3, 3, 3);

-- ===============================
-- USUARIOS
-- ===============================
-- Usuário comum
INSERT INTO usuario (id, nome, cpf, email)
VALUES (1, 'Jardiel', '11111111111', 'jardiel@example.com');

-- Usuário admin
INSERT INTO usuario (id, nome, cpf, email)
VALUES (99, 'admin', '00000000000', 'admin@example.com');

-- ===============================
-- PAPEIS
-- ===============================
INSERT INTO papel (id, nome) VALUES (1, 'ROLE_USER');
INSERT INTO papel (id, nome) VALUES (2, 'ROLE_ADMIN');

-- ===============================
-- RELAÇÃO USUÁRIO-PAPÉIS
-- ===============================
INSERT INTO usuario_papeis (usuario_id, papeis_id) VALUES (1, 1);
INSERT INTO usuario_papeis (usuario_id, papeis_id) VALUES (99, 2);

-- ===============================
-- EXEMPLARES
-- ===============================
INSERT INTO exemplar (id, nome, livro_id)
VALUES (1, 'Exemplar HP - 1', 1);

INSERT INTO exemplar (id, nome, livro_id)
VALUES (2, 'Exemplar HP - 2', 1);

INSERT INTO exemplar (id, nome, livro_id)
VALUES (3, 'Exemplar CC - 1', 3);

-- ===============================
-- EMPRESTIMOS
-- ===============================
INSERT INTO emprestimo (id, data_emprestimo, data_devolucao, usuario_id, exemplar_id)
VALUES (1, '2025-01-10', '2025-01-17', 1, 1);

-- ===============================
-- RESERVAS
-- ===============================
-- corrigido: usuário 2 NÃO EXISTE, troquei para usuário 1
INSERT INTO reserva (id, data_reserva, usuario_id, livro_id)
VALUES (1, '2025-01-11', 1, 1);

-- ===============================
-- PAGAMENTOS
-- ===============================
INSERT INTO pagamento (id, valor, data_pagamento, usuario_id)
VALUES (1, 25.50, '2025-01-18', 1);

-- ===============================
-- MOVIMENTACOES
-- ===============================
INSERT INTO movimentacao (id, tipo, data, exemplar_id)
VALUES (1, 'Entrada', '2025-01-01', 3);

-- ===============================
-- TAGS
-- ===============================
INSERT INTO tag (id, nome) VALUES (1, 'Clássico');
INSERT INTO tag (id, nome) VALUES (2, 'Importante');