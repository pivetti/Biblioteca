# 📚 Sistema de Biblioteca em Java

Este é um projeto simples de **sistema de biblioteca**, desenvolvido em **Java** como exercício de prática de Programação Orientada a Objetos (POO).

O sistema permite gerenciar livros, autores e empréstimos, com um loop de interação no console.

---

## 🚀 Funcionalidades

- Listar todos os livros disponíveis
- Realizar empréstimo de um livro
- Registrar o nome do usuário ao emprestar
- Marcar o livro como **indisponível** após empréstimo
- Estrutura organizada em classes (`Livro`, `Autor`, `Biblioteca`, `Emprestimo`)

---

## 🏗️ Estrutura das Classes

### 📖 Livro
- `id` → identificador único
- `titulo` → título do livro
- `autor` → objeto do tipo `Autor`
- `disponivel` → indica se pode ser emprestado
- `dataCadastro` e `dataAtualizacao`

### ✍️ Autor
- `id`
- `nome`
- `dataNascimento`

### 📚 Biblioteca
- Lista de livros
- Lista de autores
- Lista de empréstimos

### 🔑 Emprestimo
- `nomeUsuario`
- `livro`
- `dataEmprestimo`

---

## ▶️ Como executar

```bash
# Clone o repositório
git clone https://github.com/pivetti/Biblioteca.git

# Entre na pasta do projeto
cd Biblioteca

# Compile os arquivos .java
javac *.java

# Execute o programa
java Main
