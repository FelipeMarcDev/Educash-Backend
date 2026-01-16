# 📚 Educash Backend

Backend da **Educash**, uma fintech educativa focada no ensino de educação financeira para crianças e adultos.

Projeto feito como Challenge da FIAP, dedicada ao aprendizado de APIs REST, Banco de dados, Backend e futuramente a aplicação foi implementada com um Frontend.

Este projeto é responsável por fornecer uma **API REST** que suporta as regras de negócio da aplicação, integração com banco de dados e comunicação com o frontend.

Projeto inicialmente foi feito usando uma instância de Oracle Database, a qual tem parceria com a FIAP, mas foi adaptado para H2 Database para ser exposta nesse repositório.

---

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot**
- **Spring Web**
- **Spring Data JPA**
- **Maven**
- **Hibernate**
- **Banco de Dados Relacional** (ex: Oracle Database / PostgreSQL)

---

## 🧠 Objetivo do Projeto

A Educash tem como objetivo ajudar crianças e adultos a aprenderem educação financeira de forma simples e didática.  
O backend é responsável por:

- Gerenciamento de usuários
- Regras de negócio da aplicação
- Persistência de dados
- Exposição de endpoints REST

---

## 📡 Documentação da API

A documentação detalhada dos endpoints está disponível no arquivo:

📄 **ENDPOINTS.md**

Nele você encontrará:
- Métodos HTTP
- Rotas
- Descrição das funcionalidades
- Estrutura de request e response

---

## 🗂 Estrutura do Projeto

```
Educash-Backend/
├── src/
│   ├── main/
│   │   ├── java/           # Código fonte
│   │   └── resources/      # Configurações
├── .gitignore
├── ENDPOINTS.md            # Documentação da API
├── pom.xml                 # Dependências do projeto
├── mvnw / mvnw.cmd         # Maven Wrapper
└── README.md
```

---

## ▶️ Como Executar o Projeto

### Pré-requisitos

- Java 17 ou superior
- Maven instalado

---

### 📦 Clonando o repositório

```bash
git clone https://github.com/FelipeMarcDev/Educash-Backend.git
cd Educash-Backend
```

---

### ▶️ Executando a aplicação

```bash
mvn spring-boot:run
```

Ou utilizando o Maven Wrapper:

```bash
./mvnw spring-boot:run
```

A aplicação será iniciada em:

```
http://localhost:8080
```

---

## 🤝 Contribuição

Contribuições são bem-vindas!

1. Faça um fork do projeto
2. Crie uma branch (`feature/nova-feature`)
3. Commit suas alterações
4. Abra um Pull Request

---

## 📄 Licença

Este projeto está sob a licença **MIT**.

---

Desenvolvido por **FelipeMarcDev** 
