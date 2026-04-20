# Agenda API — Back-end

Esta é a API REST desenvolvida para gerenciar os contatos da aplicação Agenda. O sistema foi construído seguindo boas práticas de desenvolvimento, com separação de camadas e tratamento de exceções personalizado.

## Tecnologias
* **Java 17**
* **Spring Boot 3**
* **Spring Data JPA**
* **PostgreSQL / MySQL** (Banco de Dados Relacional)
* **Lombok** (Para redução de código boilerplate)
* **Maven** (Gerenciador de dependências)

## Funcionalidades
* **CRUD de Contatos:** Criação, leitura, atualização e deleção.
* **Tratamento de Erros:** Respostas padronizadas para recursos não encontrados ou erros de validação.
* **Persistência:** Mapeamento objeto-relacional completo para os contatos e suas categorias.

## Como rodar o projeto
1. Certifique-se de ter o JDK 17 e o Maven instalados.
2. Configure as credenciais do seu banco de dados no arquivo `src/main/resources/application.properties`.
3. Execute o comando:
   ```bash
   mvn spring-boot:run
A API estará disponível em http://localhost:8080.


