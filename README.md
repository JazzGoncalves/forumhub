FórumHub API (Spring Boot 3 + H2 + JPA + Flyway + JWT)
======================================================

Descrição
---------
API REST para gerenciamento de TÓPICOS (CRUD completo), com autenticação via JWT.
Tecnologias principais:
- Java 17+ / Spring Boot 3
- Spring Web, Spring Data JPA, Bean Validation
- Spring Security (JWT)
- Banco de dados H2 (file) + Flyway (migrations)
- Swagger/OpenAPI (springdoc)

Requisitos
----------
- JDK 17 ou superior instalado.
- Maven 3.9+ instalado OU usar o script run.ps1 (se presente) que baixa o Maven automaticamente.
- (Opcional) Postman/Insomnia para testar.

Como executar
-------------
Opção A) IntelliJ IDEA
1) Abra Main.java e rode Run 'Main.main()'.
2) Aguarde o log: Tomcat started on port 8080.

Opção B) Maven
mvn spring-boot:run
(Se 'mvn' não for reconhecido, instale o Maven ou use a Opção C.)

Opção C) Script (Windows) – sem instalar Maven
Se o projeto tiver run.ps1/run.bat:
Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass
.
un.ps1
O script baixa o Maven localmente e inicia a aplicação.

Configurações
-------------
Arquivo: src/main/resources/application.yml
- Banco: H2 em arquivo (jdbc:h2:file:./data/forumhub)
- Console do H2: /h2
- Swagger UI: /swagger-ui.html (ou /swagger-ui/index.html)
- JWT:
  - api.security.jwt.secret: troque por um segredo forte antes de produção
  - api.security.jwt.expiration: milissegundos (padrão 3600000 = 1h)

Migrations (Flyway)
-------------------
Arquivo inicial: src/main/resources/db/migration/V1__create_tables.sql
Cria:
- app_users (login/senha_hash/role)
- topicos (titulo, mensagem, data_criacao, status, autor, curso) + UNIQUE (titulo, mensagem)

Usuário seed
------------
Na primeira execução é inserido automaticamente:
- login: admin
- senha: 123456
- role: ADMIN

Autenticação
------------
Endpoint de login (POST)
POST http://localhost:8080/login
Body JSON:
{ "login": "admin", "senha": "123456" }

Resposta:
{ "token": "<JWT>" }

Para as próximas chamadas, envie o header:
Authorization: Bearer <token>

Endpoints (Tópicos)
-------------------
Base: http://localhost:8080 (token obrigatório, exceto /login)

1) Criar
POST /topicos
Body:
{
  "titulo": "Dúvida sobre Spring",
  "mensagem": "Como usar @Transactional?",
  "autor": "Jazz",
  "curso": "Spring Boot"
}

2) Listar (pagina e ordena por dataCriacao ASC)
GET /topicos?curso=Spring%20Boot&page=0&size=10

3) Detalhar
GET /topicos/{id}

4) Atualizar
PUT /topicos/{id}
Body:
{
  "titulo": "Dúvida sobre Spring",
  "mensagem": "Atualizei a mensagem",
  "autor": "Jazz",
  "curso": "Spring Boot",
  "status": "ABERTO"   // ABERTO | FECHADO | SOLUCIONADO
}

5) Excluir
DELETE /topicos/{id}

Códigos de status e validações
------------------------------
- 200/201/204: sucesso
- 400: validação de campos obrigatórios ou tópico duplicado (mesmo titulo + mensagem)
- 401/403: ausência/invalidade de token
- 404: recurso não encontrado (ID inexistente)

Swagger / OpenAPI
-----------------
- UI: http://localhost:8080/swagger-ui.html
- Docs: http://localhost:8080/v3/api-docs

H2 Console
----------
- http://localhost:8080/h2
- JDBC URL: jdbc:h2:file:./data/forumhub
- User: sa / senha em branco

Build do JAR
------------
mvn clean package -DskipTests
java -jar target/forumhub-0.0.1-SNAPSHOT.jar

Estrutura do projeto (resumo)
-----------------------------
src/main/java/com/jazz
- Main.java
- api/ (controllers e exception handler)
- api/auth/ (AuthController + DTOs)
- api/dto/ (TopicCreateDTO, TopicUpdateDTO, TopicResponseDTO)
- domain/topic/ (Topic, TopicStatus, TopicRepository, TopicService)
- domain/user/ (AppUser, UserRole, AppUserRepository)
- security/ (JwtService, JwtAuthFilter, SecurityConfig, SecurityBeans)
- config/ (DataSeeder)

src/main/resources
- application.yml
- db/migration/V1__create_tables.sql

Dúvidas comuns (troubleshooting)
--------------------------------
- 403 no Swagger: verifique se SecurityConfig libera /swagger-ui.html, /swagger-ui/** e /v3/api-docs/**.
- 405 em /login: você chamou com GET; o login é POST.
- 'mvn' não é reconhecido: instale o Maven ou rode com .\run.ps1 (Windows).
- Erro de segredo JWT curto: aumente o tamanho de api.security.jwt.secret (use 32+ chars).

Licença
-------
Uso educacional; adapte uma licença (ex.: MIT) conforme sua necessidade.
