# Library API — Sistema de Biblioteca Escolar

## Descrição

Este projeto consiste em uma API REST para gerenciamento de uma biblioteca digital escolar. O sistema permite o controle de usuários, livros e empréstimos, aplicando autenticação via JWT e controle de acesso baseado em papéis (roles): aluno, professor e administrador. Eu utilizei desse domínio pois acreditei que ele agregaria todos os requisitos dessa atividade de forma que eu não quebraria muito minha cabeça pensando e me empolgando com sistemas mais complexos. 

---

*ps. O arquivo application.properties se encontra em src/main/resources/..*

# Matriz de Permissões

| Endpoint | Método | Acesso |
|--------|--------|--------|
| `/biblioteca/info` | GET | Público |
| `/auth/login` | POST | Público |
| `/livros` | GET | ALUNO, PROFESSOR, ADM |
| `/livros/{id}` | PUT | PROFESSOR, ADM |
| `/livros` | POST | ADM |
| `/livros/{id}` | DELETE | ADM |
| `/usuarios` | GET | ADM |
| `/usuarios` | POST | ADM |
| `/emprestimos` | GET | ALUNO, PROFESSOR, ADM |
| `/emprestimos` | POST | ALUNO, ADM |
| `/emprestimos/{id}/devolver` | PUT | ALUNO, ADM |

---

# Exemplos do JSON

##  Autenticação

###  Requisição

{
  "email": "adm@email.com",
  "senha": "123456"
}

### Resposta

{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}

## DTO

### Entrada

{
  "nomeCompleto": "João Silva",
  "email": "joao@email.com",
  "senha": "123456",
  "roleId": 1
}

### Saída

{
  "id": 2,
  "nomeCompleto": "João Silva",
  "email": "joao@email.com",
  "roleNome": "ROLE_ALUNO"
}

## Livro

### Entrada

{
  "titulo": "Matemática Básica",
  "autor": "Autor X",
  "disciplina": "Matemática",
  "anoEscolar": 1
}

### Saída

{
  "id": 1,
  "titulo": "Matemática Básica",
  "autor": "Autor X",
  "disciplina": "Matemática",
  "anoEscolar": 1,
  "disponivel": true
}

## Empréstimos

### Entrada

{
  "usuarioId": 2,
  "livroId": 1,
  "dataEmprestimo": "2026-05-01"
}

### Saída

{
  "id": 1,
  "usuarioId": 2,
  "livroId": 1,
  "nomeAluno": "João Silva",
  "tituloLivro": "Matemática Básica",
  "dataEmprestimo": "2026-05-01",
  "dataDevolucao": null
}

## Quais as diferenças no sistema da biblioteca entre a Entidade (Modelo) e o DTO? 
1. Senha no DTO não é exposta
2. A estrutura é simplificada para entregar só o que é preciso mostrar mesmo


## Tecnologias Utilizadas: 
Java 17, Spring Boot, Spring Security, Spring Data JPA, H2 Database, JWT