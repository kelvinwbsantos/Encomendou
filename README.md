# Encomendou 📦

O **Encomendou** é um aplicativo Android nativo desenvolvido para pequenos empreendedores que trabalham com produtos sob encomenda (confeiteiros, artesãos, costureiras, produtores de alimentos, etc.), permitindo organizar pedidos, prazos de entrega, status de produção e pagamentos de forma simples e 100% offline.

---

## ✨ Funcionalidades Principais

- 📊 **Dashboard Financeiro (Tela Inicial):**
  - Resumo de valores a receber, valor recebido e faturamento total previsto.
  - Indicadores em tempo real do status de produção (Pendentes, Em Produção, Prontas, Entregues).
  - Atalho de acesso rápido para as próximas entregas agendadas.

- 📋 **Listagem de Encomendas:**
  - Busca reativa em tempo real por nome do cliente ou descrição dos produtos.
  - Filtros rápidos por status de produção (*Pendente*, *Em Produção*, *Pronta*, *Entregue*, *Cancelada*).
  - Filtros temporais por período (*Hoje*, *Esta Semana*, *Este Mês*).

- 📝 **Cadastro e Edição de Encomenda:**
  - Formulário completo com validação de campos obrigatórios.
  - Seletores de Data (*DatePicker*) e Hora (*TimePicker*) integrados em Material 3.
  - Categorização do produto (*Bolos & Doces*, *Salgados & Comidas*, *Artesanato*, *Costura & Vestuário*, *Outros*).

- 💰 **Gestão Financeira por Pedido:**
  - Cálculo automático de saldo devedor/restante.
  - Botão de quitação rápida de saldo restante com 1-clique.

- 🔒 **100% Offline e Privado:**
  - Todos os dados ficam salvos com segurança no próprio dispositivo via banco de dados local SQLite (Room).
  - Sem necessidade de cadastro, autenticação em nuvem ou conexão com a internet.

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Kotlin
- **Interface Gráfica:** Jetpack Compose (Material Design 3)
- **Arquitetura:** MVVM (Model-View-ViewModel) + Clean Practices
- **Banco de Dados Local:** Room Database (SQLite)
- **Concorrência & Reatividade:** Coroutines & Kotlin Flow
- **Navegação:** Jetpack Navigation Compose
- **Compilação & Processamento:** KSP (Kotlin Symbol Processing)

---

## 📱 Como Baixar e Executar o App

### 1. Baixar o APK Compilado
O APK de depuração já está gerado na pasta do projeto:
```text
app/build/outputs/apk/debug/app-debug.apk
```

### 2. Compilar via Linha de Comando (Gradle)
Para gerar um novo APK via terminal:
```bash
# No Windows PowerShell / CMD:
.\gradlew assembleDebug

# No Linux / macOS:
./gradlew assembleDebug
```

---

## 👨‍💻 Autor

Desenvolvido por **Kelvin Santos**  
📧 E-mail: [kwbs@ic.ufal.br](mailto:kwbs@ic.ufal.br)  
🏛️ Universidade Federal de Alagoas (UFAL) - Instituto de Computação (IC)
