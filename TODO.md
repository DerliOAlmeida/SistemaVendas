# TODO - SistemaVendas

## Corrigir erro 500 em Vendas (template)
- [x] Ajustar formatação de `venda.dataVenda` em `src/main/resources/templates/vendas/detalhes.html`
- [x] Corrigir `th:if` em `src/main/resources/templates/vendas/lista.html`
- [ ] Validar no browser: /vendas e clique em "Ver"

## Clientes: criar campos Número, Complemento e DDD separados do celular
- [ ] Atualizar entidade `Cliente` com novos campos e validações
- [ ] Atualizar templates de clientes (formulario/lista/detalhes) para exibir e cadastrar os novos campos
- [ ] Atualizar controller/service/repositório (se necessário) para persistir os campos
- [ ] Atualizar script/banco (DB_SETUP.sql) para adicionar colunas
- [ ] Rodar build e validar fluxo em /clientes

