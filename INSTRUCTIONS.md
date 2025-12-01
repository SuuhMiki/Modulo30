# Backend Módulo 30 - Sistema de Vendas

Este é um projeto Java que implementa um sistema de gerenciamento de vendas usando JDBC e PostgreSQL.

## Pré-requisitos

1. **Java JDK 11 ou superior** ✅ (Instalado: Java 25)
2. **Maven** - Gerenciador de dependências
3. **PostgreSQL** - Banco de dados

## Instalação do Maven

### Windows:

1. Baixe o Maven: https://maven.apache.org/download.cgi
2. Extraia para `C:\Program Files\Apache\maven`
3. Adicione ao PATH do sistema: `C:\Program Files\Apache\maven\bin`
4. Reinicie o PowerShell

## Configuração do Banco de Dados

1. Certifique-se de que o PostgreSQL está instalado e rodando
2. Crie o banco de dados `vendas_online`:
   ```sql
   CREATE DATABASE vendas_online;
   ```
3. Execute o script SQL para criar as tabelas:

   ```bash
   psql -U postgres -d vendas_online -f setup-database.sql
   ```

   **Ou** conecte-se ao banco e execute manualmente:

   ```bash
   psql -U postgres -d vendas_online
   ```

   E execute o conteúdo do arquivo `setup-database.sql`

4. **Importante**: Atualize a senha do banco de dados no arquivo:
   - `main/java/dao/generic/jdbc/ConnectionFactory.java`
   - Linha 24: Altere `"123456"` para sua senha do PostgreSQL

## Compilar e Executar

### Com Maven instalado:

```bash
# Compilar o projeto
mvn clean compile

# Executar os testes
mvn test

# Executar um teste específico
mvn test -Dtest=ClienteDAOTest
mvn test -Dtest=ProdutoDAOTest
mvn test -Dtest=VendaDAOTest
mvn test -Dtest=AllTests
```

### Sem Maven (usando Java diretamente):

```bash
# Baixar dependências manualmente
# 1. PostgreSQL JDBC Driver: https://jdbc.postgresql.org/download/
# 2. JUnit 4.13.2: https://github.com/junit-team/junit4/releases

# Compilar
javac -d bin -sourcepath main/java main/java/**/*.java

# Executar (necessita configurar classpath com as dependências)
```

## Estrutura do Projeto

```
backend-modulo-30/
├── main/java/
│   ├── anotacao/        # Anotações customizadas
│   ├── dao/             # Data Access Objects
│   ├── domain/          # Entidades do domínio
│   ├── exceptions/      # Exceções customizadas
│   └── services/        # Camada de serviços
├── test/java/
│   ├── dao/mock/        # Mocks para testes
│   └── tests/           # Testes unitários
├── pom.xml              # Configuração Maven
└── setup-database.sql   # Script de criação do banco
```

## Funcionalidades

- **Gerenciamento de Clientes**: CRUD completo
- **Gerenciamento de Produtos**: CRUD completo
- **Gerenciamento de Vendas**: Criação, consulta, cancelamento e finalização
- **Associação Produto-Venda**: Controle de quantidade e valor total

## Configuração do Banco de Dados

O arquivo `ConnectionFactory.java` está configurado com:

- **Host**: localhost
- **Porta**: 5432
- **Banco**: vendas_online
- **Usuário**: postgres
- **Senha**: 123456 (⚠️ ALTERE PARA SUA SENHA)

## Testes

O projeto inclui testes para:

- `ClienteDAOTest` - Testes de Cliente
- `ClienteServiceTest` - Testes do serviço de Cliente
- `ProdutoDAOTest` - Testes de Produto
- `ProdutoServiceTest` - Testes do serviço de Produto
- `VendaDAOTest` - Testes de Venda
- `AllTests` - Suite completa de testes

## Troubleshooting

### Erro de conexão com banco de dados

- Verifique se o PostgreSQL está rodando
- Confirme que o banco `vendas_online` foi criado
- Verifique usuário e senha em `ConnectionFactory.java`

### Maven não reconhecido

- Instale o Maven conforme instruções acima
- Adicione ao PATH do sistema
- Reinicie o terminal/IDE
