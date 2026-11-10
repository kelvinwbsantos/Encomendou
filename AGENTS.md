# Diretrizes do Projeto Encomendou

## Visão Geral
O **Encomendou** é um aplicativo Android nativo desenvolvido para pequenos empreendedores que trabalham com produtos sob encomenda (confeiteiros, artesãos, costureiras, produtores de alimentos, etc.), permitindo organizar pedidos, prazos de entrega, status de produção e pagamentos.

## Requisitos Técnicos e Arquiteturais
- **Linguagem & UI:** Kotlin, Jetpack Compose, Material Design 3.
- **Arquitetura:** MVVM simples (UI -> ViewModel -> Repository -> Room DAO).
- **Banco de Dados Local:** Room Database com Coroutines e Flow.
- **Navegação:** Jetpack Navigation Compose.
- **Modo de Operação:** 100% offline (sem APIs externas, sem Firebase/Supabase, sem autenticação em nuvem ou serviços pagos).
- **Idioma:** Interface em Português do Brasil (pt-BR).
- **Simplicidade:** Manter dependências estáveis, código limpo, sem complexidade desnecessária ou bibliotecas dispensáveis.

## Telas do Aplicativo
1. **Início (Home / Dashboard):**
   - Resumo financeiro (total a receber, total recebido, valor total).
   - Contadores de encomendas por status (Pendente, Em Produção, Pronta para Entrega, Entregue).
   - Próximas entregas.
   - Acesso rápido para criar nova encomenda.
2. **Listagem de Encomendas:**
   - Lista completa com pesquisa por nome do cliente ou produto.
   - Filtros por status.
   - Ordenação por data de entrega.
3. **Cadastro / Edição de Encomenda:**
   - Formulário com dados do cliente (nome, telefone), descrição dos itens/produtos, valor total, valor do sinal/pago, data/hora de entrega, observações e status.
4. **Detalhes da Encomenda:**
   - Visualização detalhada das informações da encomenda e cálculo de saldo devedor.
   - Ações rápidas para atualizar status de produção e pagamento.
   - Opções para editar ou excluir encomenda.

## Plano de Implementação Incremental
- **Etapa 1:** Configuração de dependências (Room, Navigation Compose, ViewModel Compose), criação do `AGENTS.md` e validação do build.
- **Etapa 2:** Criação do Modelo de Dados (Enums de Status/Pagamento, Entity `Encomenda`, DAO `EncomendaDao`, `AppDatabase` e `EncomendaRepository`).
- **Etapa 3:** Infraestrutura de UI (Navegação, Rotas, Tema M3 e componentes reutilizáveis).
- **Etapa 4:** Tela de Cadastro/Edição (`FormularioScreen` e `FormularioViewModel`).
- **Etapa 5:** Tela de Listagem (`ListagemScreen` e `ListagemViewModel` com pesquisa e filtros).
- **Etapa 6:** Tela de Detalhes (`DetalhesScreen` e `DetalhesViewModel` com alteração de status/pagamento).
- **Etapa 7:** Tela de Início (`InicioScreen` e `InicioViewModel` com métricas e próximas entregas).
- **Etapa 8:** Integração final na `MainActivity`, compilação e verificação de funcionamento.
