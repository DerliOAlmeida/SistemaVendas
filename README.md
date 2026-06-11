# 💼 Sistema de Vendas - Spring Boot

Projeto Final da disciplina de Programação em Camadas - ADS SENAC

**Professora:** Marcileide Cardoso de Souza  
**Prazo de Entrega:** 15/06/2024

## 📋 Descrição do Projeto

Sistema completo de vendas desenvolvido em Spring Boot com interface gráfica web funcional. O sistema permite gerenciar:

- **Clientes** - Cadastro, listagem, edição e exclusão
- **Produtos** - Cadastro, listagem, edição e exclusão com controle de estoque
- **Vendas** - Registro, listagem, edição e exclusão de vendas
- **Dashboard** - Visualização de estatísticas gerais

## 🛠️ Tecnologias Utilizadas

- **Backend:** Spring Boot 3.2.0
- **Linguagem:** Java 17
- **Banco de Dados:** MySQL 8.0
- **Template Engine:** Thymeleaf
- **ORM:** JPA/Hibernate
- **Build:** Maven
- **Frontend:** Bootstrap 5.3.0
- **IDE Recomendada:** IntelliJ IDEA ou Eclipse

## 📦 Estrutura do Projeto

```
SistemaVendas/
├── src/main/java/com/vendas/
│   ├── SistemaVendasApplication.java      # Classe principal
│   ├── config/                             # Configurações
│   ├── controller/                         # Controllers REST
│   │   ├── HomeController.java
│   │   ├── ClienteController.java
│   │   ├── ProdutoController.java
│   │   └── VendaController.java
│   ├── entity/                             # Modelos de dados
│   │   ├── Cliente.java
│   │   ├── Produto.java
│   │   ├── Venda.java
│   │   └── ItemVenda.java
│   ├── repository/                         # Interfaces de acesso ao BD
│   │   ├── ClienteRepository.java
│   │   ├── ProdutoRepository.java
│   │   ├── VendaRepository.java
│   │   └── ItemVendaRepository.java
│   └── service/                            # Serviços (lógica de negócio)
│       ├── ClienteService.java
│       ├── ProdutoService.java
│       └── VendaService.java
├── src/main/resources/
│   ├── application.properties              # Configurações da aplicação
│   ├── static/
│   │   ├── css/
│   │   │   └── style.css                   # Estilos CSS
│   │   └── js/
│   │       └── script.js                   # Scripts JavaScript
│   └── templates/                          # Templates Thymeleaf
│       ├── index.html                      # Página inicial
│       ├── dashboard.html                  # Dashboard
│       ├── clientes/
│       ├── produtos/
│       └── vendas/
└── pom.xml                                 # Dependências Maven
```

## 🚀 Como Executar

### Pré-requisitos

- **Java 17** ou superior
- **Maven 3.6** ou superior
- **MySQL 8.0** ou superior

### 1. Criar Banco de Dados

```sql
CREATE DATABASE sistema_vendas;
USE sistema_vendas;
```

### 2. Configurar Banco de Dados

Edite o arquivo `application.properties` e atualize os dados de conexão:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sistema_vendas?useTimezone=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
```

### 3. Instalar Dependências

```bash
cd SistemaVendas
mvn clean install
```

### 4. Executar Aplicação

**Opção 1 - Usando Maven:**
```bash
mvn spring-boot:run
```

**Opção 2 - Usando Java diretamente (após build):**
```bash
mvn clean package
java -jar target/sistema-vendas-1.0.0.jar
```

### 5. Acessar a Aplicação

Abra seu navegador e acesse:
```
http://localhost:8080
```

## 📝 Funcionalidades Principais

### 👥 Gerenciamento de Clientes
- ✅ Cadastrar novos clientes
- ✅ Listar todos os clientes
- ✅ Editar dados do cliente
- ✅ Excluir cliente
- ✅ Validações de CPF, Email único

### 📦 Gerenciamento de Produtos
- ✅ Cadastrar novos produtos
- ✅ Listar todos os produtos
- ✅ Editar informações do produto
- ✅ Excluir produto
- ✅ Controle de estoque
- ✅ Categorização de produtos

### 💰 Gerenciamento de Vendas
- ✅ Registrar novas vendas
- ✅ Listar todas as vendas
- ✅ Editar status da venda
- ✅ Excluir venda
- ✅ Visualizar itens da venda
- ✅ Acompanhamento de valores

### 📊 Dashboard
- ✅ Resumo de clientes, produtos e vendas
- ✅ Acesso rápido aos módulos

## 🏗️ Arquitetura em Camadas

```
┌─────────────────────────┐
│  Camada de Apresentação │
│    (Templates HTML)     │
├─────────────────────────┤
│  Camada de Controle     │
│    (Controllers)        │
├─────────────────────────┤
│  Camada de Negócio      │
│    (Services)           │
├─────────────────────────┤
│  Camada de Persistência │
│  (Repositories/JPA)     │
├─────────────────────────┤
│  Camada de Dados        │
│     (MySQL)             │
└─────────────────────────┘
```

## 🔐 Validações Implementadas

- ✅ Campos obrigatórios
- ✅ Email único por cliente
- ✅ CPF único por cliente
- ✅ SKU único por produto
- ✅ Preços válidos (maiores que 0)
- ✅ Quantidade de estoque válida
- ✅ Formatos de entrada validados

## 📱 Responsividade

A interface foi desenvolvida com **Bootstrap 5.3.0**, garantindo:
- ✅ Adaptação a telas de desktop
- ✅ Adaptação a tablets
- ✅ Adaptação a smartphones

## 🎨 Paleta de Cores

- **Primária:** Azul (#007bff)
- **Sucesso:** Verde (#28a745)
- **Perigo:** Vermelho (#dc3545)
- **Aviso:** Amarelo (#ffc107)
- **Informação:** Ciano (#17a2b8)

## 📚 Padrões de Desenvolvimento

- **MVC (Model-View-Controller)**
- **JPA/Hibernate para ORM**
- **REST API Principles**
- **Validação de Dados**
- **Transações Gerenciadas**
- **Injeção de Dependência (Spring)**

## 🧪 Testes Sugeridos

1. **Teste de Cadastro de Cliente**
   - Cadastre um novo cliente
   - Verifique se os dados foram salvos corretamente
   - Tente cadastrar com email duplicado (deve falhar)

2. **Teste de Produtos**
   - Cadastre produtos de diferentes categorias
   - Edite os preços e estoques
   - Verifique a listagem por categoria

3. **Teste de Vendas**
   - Crie uma venda selecionando um cliente
   - Adicione itens à venda
   - Altere o status para "Realizada"
   - Verifique o cálculo total

4. **Teste de Relatórios**
   - Acesse o dashboard
   - Verifique se os números estão corretos

## 🐛 Troubleshooting

### Erro: "No qualifying bean of type 'javax.sql.DataSource'"
**Solução:** Verifique se o MySQL está rodando e se as credenciais em `application.properties` estão corretas.

### Erro: "Table 'sistema_vendas.clientes' doesn't exist"
**Solução:** Verifique se o banco de dados foi criado. O Hibernate criará as tabelas automaticamente.

### Porta 8080 já em uso
**Solução:** Mude a porta em `application.properties`:
```properties
server.port=8081
```

## 📞 Suporte

Para dúvidas ou sugestões, entre em contato com a professora Marcileide Cardoso de Souza.

## 📅 Cronograma de Entrega

| Data | Etapa |
|------|-------|
| 15/06 | Entrega do projeto funcionando |
| 15/06 | Apresentação para a turma |
| 15/06 | Explicação das funcionalidades |

## ✅ Checklist de Apresentação

- [ ] Projeto funciona sem erros
- [ ] Interface gráfica está visível e responsiva
- [ ] CRUD completo funcionando (Clientes)
- [ ] CRUD completo funcionando (Produtos)
- [ ] CRUD completo funcionando (Vendas)
- [ ] Banco MySQL conectado e funcionando
- [ ] Validações funcionando corretamente
- [ ] Código está bem organizado em camadas
- [ ] Documentação completa
- [ ] Apresentação clara das funcionalidades

---

**Desenvolvido com ❤️ para SENAC - 2024**
