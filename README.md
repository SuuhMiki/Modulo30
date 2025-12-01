# Módulo 30: Sistema de Gerenciamento de Vendas

Sistema backend completo para gerenciamento de vendas online com Java 21, Maven e banco de dados H2.

## 👤 Autor

**Suelen**  
Projeto desenvolvido como parte do Módulo 30

## 🚀 Tecnologias

- **Java 21 LTS** - Versão mais recente do Java com recursos modernos
- **Maven 3.9.11** - Gerenciamento de dependências e build
- **H2 Database** - Banco de dados em memória para desenvolvimento e testes
- **PostgreSQL** - Suporte para banco de dados em produção
- **JUnit 4** - Framework de testes unitários

## ✅ Status do Projeto

✅ **58 testes passando com sucesso!**

- Todos os testes estão funcionando perfeitamente
- Código compilado com Java 21
- Banco de dados H2 configurado e rodando

## 🏗️ Funcionalidades principais:

- **Cadastrar Venda**: Insere uma nova venda e os produtos associados na tabela `TB_VENDA` e `TB_PRODUTO_QUANTIDADE`.
- **Consultar Venda**: Realiza a consulta de uma venda específica, retornando a venda e os produtos associados.
- **Cancelar/Finalizar Venda**: Atualiza o status da venda para "CANCELADA" ou "CONCLUÍDA", respectivamente.
- **Consultar Todos**: Retorna todas as vendas no banco de dados.

## Detalhes de Implementação:

- **SQL dinâmico**: Utiliza consultas SQL preparadas para manipulação segura de dados.
- **Associação de Produtos**: A venda pode ter múltiplos produtos associados, sendo registrada na tabela `TB_PRODUTO_QUANTIDADE`.
- **Exclusão não permitida**: A exclusão de vendas não é suportada por esse DAO.

## Exceções Tratadas:

- **DAOException**: Em casos de falhas de conexão ou execução de SQL.
- **TipoChaveNaoEncontradaException**: Para lidar com chaves não encontradas durante a operação.

## 📦 Como Executar

### Pré-requisitos

- Java 21 ou superior instalado
- Maven 3.9.x instalado

### Compilar o projeto

```bash
mvn clean compile
```

### Executar os testes

```bash
mvn test
```

### Resultado esperado

```
Tests run: 58, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## 🗄️ Configuração do Banco de Dados

### Banco H2 (padrão - em memória)

O projeto está configurado para usar H2 Database por padrão, que não requer instalação ou configuração adicional. O banco é criado automaticamente ao executar os testes.

### Banco PostgreSQL (opcional)

Para usar PostgreSQL em produção, edite o arquivo `ConnectionFactory.java`:

```java
// Descomente esta linha:
return DriverManager.getConnection("jdbc:postgresql://localhost:5432/vendas_online", "postgres", "123456");

// E comente esta linha:
// return DriverManager.getConnection("jdbc:h2:mem:vendas_online;DB_CLOSE_DELAY=-1;INIT=RUNSCRIPT FROM 'classpath:setup-database-h2.sql'", "sa", "");
```

## 🔧 Dependências:

- `ProdutoQuantidadeFactory` e `VendaFactory` para a conversão de `ResultSet` em objetos de domínio.

## 📊 Estrutura do Banco de Dados

- **TB_CLIENTE** - Cadastro de clientes
- **TB_PRODUTO** - Catálogo de produtos
- **TB_VENDA** - Registro de vendas
- **TB_PRODUTO_QUANTIDADE** - Itens da venda
