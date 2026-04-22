# 💸 Finance API

API REST para **controle de gastos pessoais**, desenvolvida com Java 17, Spring Boot 3, Spring Data JPA e MySQL.

---

## 🛠️ Tecnologias

| Tecnologia | Versão |
|---|---|
| Java | 17 |
| Spring Boot | 3.2.5 |
| Spring Data JPA | 3.2.5 |
| MySQL | 8+ |
| Lombok | latest |
| Maven | 3.9+ |

---

## 🚀 Como rodar o projeto

### Pré-requisitos
- Java 17+
- MySQL 8+ rodando localmente
- Maven 3.9+

### 1. Clone o repositório
```bash
git clone https://github.com/seu-usuario/finance-api.git
cd finance-api
```

### 2. Configure o banco de dados
Abra `src/main/resources/application.properties` e ajuste:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/finance_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=sua_senha_aqui
```

> O banco `finance_db` será criado automaticamente na primeira execução.

### 3. Rode a aplicação
```bash
mvn spring-boot:run
```

A API estará disponível em `http://localhost:8080`

---

## 📋 Endpoints

### Gastos (Expenses)

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `GET` | `/api/expenses` | Lista todos os gastos |
| `GET` | `/api/expenses/{id}` | Busca um gasto por ID |
| `GET` | `/api/expenses/category/{category}` | Filtra por categoria |
| `GET` | `/api/expenses/month?year=2024&month=5` | Filtra por mês/ano |
| `GET` | `/api/expenses/search?description=mercado` | Busca por descrição |
| `GET` | `/api/expenses/summary?year=2024&month=5` | Resumo mensal |
| `POST` | `/api/expenses` | Cria um novo gasto |
| `PUT` | `/api/expenses/{id}` | Atualiza um gasto |
| `DELETE` | `/api/expenses/{id}` | Remove um gasto |

---

## 📦 Exemplos de Requisições

### Criar um gasto
```http
POST /api/expenses
Content-Type: application/json

{
  "description": "Supermercado Extra",
  "amount": 189.50,
  "category": "ALIMENTACAO",
  "date": "2024-05-15",
  "notes": "Compras da semana"
}
```

### Resposta (201 Created)
```json
{
  "id": 1,
  "description": "Supermercado Extra",
  "amount": 189.50,
  "category": "ALIMENTACAO",
  "date": "2024-05-15",
  "notes": "Compras da semana"
}
```

### Resumo mensal
```http
GET /api/expenses/summary?year=2024&month=5
```

```json
{
  "year": 2024,
  "month": 5,
  "totalAmount": 1250.75,
  "totalExpenses": 8,
  "totalByCategory": {
    "ALIMENTACAO": 450.00,
    "TRANSPORTE": 200.50,
    "LAZER": 600.25
  }
}
```

---

## 🏷️ Categorias disponíveis

```
ALIMENTACAO | TRANSPORTE | MORADIA | SAUDE | EDUCACAO | LAZER | ROUPAS | OUTROS
```

---

## 🗂️ Estrutura do Projeto

```
src/
└── main/
    └── java/com/financeapi/
        ├── controller/       # Camada HTTP — recebe e responde requisições
        │   └── ExpenseController.java
        ├── service/          # Regras de negócio
        │   └── ExpenseService.java
        ├── repository/       # Acesso ao banco de dados
        │   └── ExpenseRepository.java
        ├── model/            # Entidades JPA (tabelas)
        │   ├── Expense.java
        │   └── Category.java
        ├── dto/              # Objetos de transferência de dados
        │   ├── ExpenseRequestDTO.java
        │   ├── ExpenseResponseDTO.java
        │   └── MonthlySummaryDTO.java
        └── exception/        # Tratamento de erros
            ├── ExpenseNotFoundException.java
            └── GlobalExceptionHandler.java
```

---

## ✅ Testes

```bash
mvn test
```

Os testes cobrem a camada de serviço com **Mockito**, validando os fluxos de sucesso e de erro.

---

## 💡 Decisões técnicas

- **DTOs separados para request/response** — evita expor a entidade diretamente e permite validar a entrada de forma independente.
- **`@RestControllerAdvice`** — centraliza o tratamento de erros em um único lugar, retornando respostas padronizadas.
- **`BigDecimal` para valores monetários** — evita problemas de precisão do `double`.
- **`LocalDate` para datas** — mais semântico e seguro que `Date` ou `String`.
- **Lombok** — elimina boilerplate de getters/setters/construtores sem perder legibilidade.
