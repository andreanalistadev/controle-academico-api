# Sistema Acadêmico API

Backend REST em Java 21 e Spring Boot para gerenciar alunos, professores, cursos, disciplinas, turmas e matrículas.

## Autenticação

A API usa JWT. O usuário inicial de desenvolvimento é:

- E-mail: `admin@academia.com`
- Senha: `Admin@123`

Login:

```http
POST /api/auth/login
Content-Type: application/json

{
  "email": "admin@academia.com",
  "senha": "Admin@123",
  "lembrar": false
}
```

A resposta contém `token`, `tipo`, `expiraEm` e `usuario`. Envie o token nas demais chamadas:

```http
Authorization: Bearer SEU_TOKEN
```

`GET /api/auth/me` devolve o usuário autenticado. O token padrão dura 8 horas; com `lembrar: true`, dura 30 dias. Em produção, defina uma chave secreta forte:

```powershell
$env:JWT_SECRET="uma-chave-aleatoria-longa-com-pelo-menos-32-caracteres"
```

## Requisitos

- JDK 21
- Maven 3.9+
- MySQL 8+ somente se o perfil `mysql` for utilizado

## Executar com H2

```powershell
mvn spring-boot:run
```

A API inicia em `http://localhost:8080`. O Swagger fica em `http://localhost:8080/swagger-ui.html` e o console H2 em `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:academico`, usuário `sa`, senha vazia).

## Executar com MySQL

O perfil pode criar o banco `sistema_academico` automaticamente quando o usuário possui permissão:

```powershell
$env:SPRING_PROFILES_ACTIVE="mysql"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="sua_senha"
mvn spring-boot:run
```

Para URL personalizada, defina `DB_URL`. Também existem os perfis `postgres` e `sqlserver`, com as mesmas variáveis. As credenciais dos arquivos são apenas padrões de desenvolvimento; use variáveis de ambiente fora do ambiente local.

## Endpoints

Todos oferecem `GET /api/recurso`, `GET /api/recurso/{id}`, `POST`, `PUT /{id}` e `DELETE /{id}`:

- `/api/alunos`
- `/api/professores`
- `/api/cursos`
- `/api/disciplinas`
- `/api/turmas`
- `/api/matriculas`

As listagens são paginadas. Exemplo: `GET /api/alunos?page=0&size=20&sort=nome,asc`. A resposta possui os dados no campo `content`, além de metadados de paginação.

### Criar aluno

```http
POST /api/alunos
Content-Type: application/json

{
  "nome": "Maria Oliveira",
  "email": "maria@email.com",
  "numeroMatricula": "20260002",
  "dataNascimento": "2003-08-12",
  "telefone": "11999999999"
}
```

### Criar disciplina

```json
{
  "codigo": "BD01",
  "nome": "Banco de Dados",
  "cargaHoraria": 80,
  "cursoId": 1
}
```

### Criar turma

```json
{
  "codigo": "BD01-2026-1",
  "ano": 2026,
  "semestre": 1,
  "vagas": 35,
  "disciplinaId": 1,
  "professorId": 1
}
```

### Criar matrícula

```json
{
  "alunoId": 1,
  "turmaId": 1,
  "dataMatricula": "2026-07-30",
  "status": "ATIVA"
}
```

Status aceitos: `ATIVA`, `CONCLUIDA`, `TRANCADA` e `CANCELADA`. A nota final deve estar entre 0 e 10.

## React e CORS

Por padrão são aceitas as origens `localhost` e `127.0.0.1` nas portas 3000 e 5173. Para outras origens:

```powershell
$env:CORS_ALLOWED_ORIGINS="http://localhost:3000,http://localhost:4173"
```

No frontend, use `http://localhost:8080/api` como URL base. Somente login, Swagger e console H2 são públicos; os recursos acadêmicos exigem o cabeçalho `Authorization`.

## Estrutura

- `entity`: entidades e relacionamentos JPA
- `repository`: acesso aos dados
- `service`: regras e transações
- `controller`: recursos REST
- `dto`: contrato JSON e validações
- `exception`: erros padronizados
- `config`: CORS e carga inicial

O H2 contém dados de demonstração na primeira inicialização. O mesmo carregador só insere dados quando a tabela de cursos está vazia.
