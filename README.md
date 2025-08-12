
# 📌 API de Projetos - Java + Spring Boot

Este repositório contém uma API REST desenvolvida em **Java** com **Spring Boot** para gerenciar projetos.  
A API permite criar, listar, buscar e atualizar projetos, com testes configurados para uso no **Postman**.

---

## 🚀 Tecnologias Utilizadas
- **Java 17+**
- **Spring Boot**
- **Spring Web**
- **Postman** (para testes de API)
- **Maven**

---

## 📂 Endpoints da API

| Método | Endpoint         | Descrição                         | Corpo de Requisição |
|--------|------------------|------------------------------------|---------------------|
| GET    | `/projetos`      | Lista todos os projetos           | -                   |
| GET    | `/projetos/{id}` | Retorna um projeto pelo ID        | -                   |
| POST   | `/projetos`      | Cria um novo projeto              | JSON                |
| PUT    | `/projetos/{id}` | Atualiza um projeto existente     | JSON                |

---

## 📥 Exemplo de Corpo de Requisição (POST/PUT)


{
  "id": 1,
  "nome": "API de Gestão",
  "responsavel": "João Silva",
  "horasEstimadas": 120
}




## ▶️ Executando o Projeto

1. **Clone o repositório**

git clone https://github.com/seu-usuario/seu-repositorio.git
cd seu-repositorio


2. **Compile e execute**

mvn spring-boot:run


3. **A API estará disponível em**


http://localhost:8081




## 🧪 Testando com o Postman

1. Baixe e instale o [Postman](https://www.postman.com/downloads/).
2. Crie uma nova **Collection** no Postman para organizar as requisições.
3. Adicione os endpoints conforme a tabela acima.
4. Envie os requests e valide as respostas.

💡 **Dica:** Você pode importar diretamente o arquivo `projetos.postman_collection.json` (se disponibilizado neste repositório).

---

## 📜 Licença

Este projeto está licenciado sob a **MIT License** - veja o arquivo [LICENSE](LICENSE) para mais detalhes.

```

