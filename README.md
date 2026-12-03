<div align="center">
  <img src="app/src/main/res/drawable/logo_achei_qi.png" alt="Logo AcheiQI" width="140" />

  # AcheiQI — Mobile (Android)

  **Plataforma colaborativa de achados e perdidos para a comunidade acadêmica da QI Faculdade e Escola Técnica.**

  ![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
  ![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
  ![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
  ![Retrofit](https://img.shields.io/badge/Retrofit%20%2B%20OkHttp-48B983?style=for-the-badge&logo=square&logoColor=white)
  ![EncryptedSharedPreferences](https://img.shields.io/badge/EncryptedSharedPreferences-JWT%20Security-D32F2F?style=for-the-badge&logo=android&logoColor=white)
</div>

---

## Visão Geral

O **AcheiQI** é um aplicativo móvel nativo desenvolvido para centralizar e agilizar a devolução de objetos perdidos nas unidades da **QI Faculdade e Escola Técnica**. A solução conecta alunos, professores e colaboradores por meio de um mural virtual público e acessível, eliminando intermediários burocráticos e permitindo contato direto entre quem encontrou um item e seu respectivo dono.

Este projeto foi concebido e desenvolvido em dupla por **Matheus G. Issler** e **Pedro Damin**, consolidando na prática os conhecimentos de engenharia de software, arquitetura mobile e integração de sistemas adquiridos ao longo de todo o curso **Técnico em Informática para Internet** na QI Faculdade e Escola Técnica.

Para maximizar a legibilidade, a didática e a eficiência na colaboração em equipe, a base de código deste aplicativo foi estruturada com **padronização de comentários e documentação interna em português**, facilitando o onboarding e a manutenção conjunta, enquanto a API back-end segue o padrão internacional de mercado em inglês.

> [!NOTE]
> **Arquitetura Multi-repositório:** Este repositório contém exclusivamente o código-fonte e a documentação do **Front-end Mobile (Android)**. Para o funcionamento completo da aplicação, o app consome a API REST oficial disponível em [**Issler78/achei-qi-api**](https://github.com/Issler78/achei-qi-api), executada por padrão na porta **`8090`**.

---

## Funcionalidades Principais

* **Mural Público e Filtragem por Categoria:** Exibição aberta e imediata de todos os objetos cadastrados na plataforma, permitindo filtrar rapidamente por categoria (eletrônicos, documentos, materiais escolares, vestuário e outros).
* **Conexão Direta via WhatsApp:** Ao tocar em **"Sou o dono"** no card de qualquer objeto, um modal exibe os detalhes completos do item (descrição, local exato e foto) acompanhados do botão **"Conversar"**, que redireciona diretamente para o WhatsApp de quem encontrou o objeto com uma mensagem automática pré-preenchida.
* **Autenticação e Publicação de Itens:** Fluxo completo de cadastro e login vinculados a e-mail pessoal e telefone de contato. Usuários autenticados podem registrar novos objetos encontrados enviando fotografia, título, categoria, descrição detalhada e o local exato onde o item foi achado.

---

## Arquitetura de UI/UX e Design System

A experiência do usuário foi projetada para resolver o problema real de perda de pertences no ambiente escolar com o menor atrito possível:

* **Experiência Fluida (Fricção Mínima):** A navegação pelo feed de objetos e o acionamento de contato via WhatsApp são **100% públicos** logo na abertura do app, ou seja, não é necessário criar conta ou fazer login para procurar e recuperar um item. A autenticação é solicitada apenas quando o usuário deseja publicar um objeto encontrado.
* **Navegação Enxuta Baseada em Modais:** O fluxo principal foi reduzido em apenas **3 telas centrais** (`Home`, `Login` e `Register`). Tanto o formulário de publicação de itens quanto a visualização detalhada com ação de contato operam sobre **Modais**, mantendo o usuário no contexto do mural e tornando a interação mais ágil.
* **Hierarquia Visual dos Cards:** Cada item exibido no mural segue rigorosamente uma proporção visual de **60 / 20 / 20**:
  * **60% — Fotografia do Objeto:** Prioridade máxima para reconhecimento visual imediato.
  * **20% — Identificação:** Título do objeto, categoria e local onde foi encontrado.
  * **20% — Ação Direta:** Botão de destaque **"Sou o dono"** para recuperação rápida.

### Identidade Visual e Paleta de Cores

| Papel | Cor | Aplicação e Propósito de Design |
| :--- | :--- | :--- |
| **Primária (Vermelho QI)** | Identidade Institucional | Transmite energia, urgência e pertencimento à instituição. Aplicada em cabeçalhos (`Topbar` dos Modais), botões principais de ação e no botão **"Sou o dono"**. |
| **Fundo** | Branco e Cinza Claro | Espaços neutros de respiro que equilibram o alto contraste do vermelho, evitam fadiga visual e fazem as fotos dos objetos se destacarem. |
| **Tipografia** | Cinza Chumbo | Substitui o preto puro (`#000000`) para proporcionar leitura confortável e hierarquia tipográfica suave sem competir com os elementos de ação. |

---

## Stack Tecnológica

* **[Kotlin](https://kotlinlang.org/):** Linguagem principal utilizada no desenvolvimento Android moderno, garantindo segurança contra *NullPointerException* (Null Safety), concisão e expressividade.
* **[Jetpack Compose](https://developer.android.com/jetpack/compose):** Toolkit declarativo adotado no lugar do tradicional XML para construir uma interface reativa, modular, altamente reutilizável e com manutenção ágil.
* **[Retrofit](https://square.github.io/retrofit/) + [OkHttp](https://square.github.io/okhttp/):** Camada de comunicação HTTP responsável pelo consumo dos endpoints REST da `achei-qi-api` e pela interceptação automatizada de requisições autenticadas.
* **[EncryptedSharedPreferences](https://developer.android.com/reference/androidx/security/crypto/EncryptedSharedPreferences):** Biblioteca Jetpack Security utilizada para armazenar localmente o token JWT do usuário autenticado de forma criptografada.

---

## Estrutura de Pastas e Organização Modular

A organização dos pacotes em `src/main/java/com/example/acheiqi/` foi inspirada na **arquitetura modular do ecossistema React**, separando claramente os componentes genéricos de Design System (`ui/`) dos componentes acoplados às regras de negócio da aplicação (`components/`), além de isolar estados, ViewModels e camada de rede:

```text
src/main/java/com/example/acheiqi/
├── HomePage.kt                  # Tela principal: mural público, filtros e gatilhos de modais
├── LoginPage.kt                 # Tela de login de usuários
├── RegisterPage.kt              # Tela de cadastro de novos usuários
│
├── client/                        # Camada de configuração de rede e endpoints
│   ├── RetrofitClient.kt          # Instância singleton do Retrofit.Builder, OkHttp e URL base
│   └── ApiService.kt              # Interface declarativa com o mapeamento das rotas REST
│
├── components/                    # Componentes específicos da aplicação AcheiQI
│   ├── CreateItemModal.kt         # Modal com formulário e upload de foto para novos itens
|   ├── OwnerModal.kt              # Modal do "Sou o dono", com detalhes do objeto e botão de integração com o WhatsApp "Conversar"
│   ├── ItemCard.kt                # Card de um objeto do mural
│   ├── Topbar.kt                  # Cabeçalho da aplicação
│   └── Footer.kt                  # Rodapé da aplicação
│
├── ui/                            # Componentes genéricos e reutilizáveis (Custom Inputs, Custom Modal, Custom Buttons)
│
├── dtos/                          # Data Transfer Objects (Requests e Responses) da API
│
├── states/                        # Classes de estado imutáveis/reativas das telas (loading, success, error, listas e inputs)
│
├── viewmodels/                    # ViewModels responsáveis pelo gerenciamento de estado e regras de apresentação de cada página
│
└── utils/                         # Utilitários, interceptadores e segurança
    ├── PhoneVisualTransformation.kt # Máscara visual dinâmica no padrão (xx) xxxxx-xxxx
    ├── TokenInterceptor.kt          # Interceptor OkHttp que injeta o header Authorization: Bearer <token>
    └── TokenManager.kt              # Gerenciador de persistência segura do JWT no EncryptedSharedPreferences
```

---

## Como Executar o Projeto

### Pré-requisitos

* **Android Studio** (versão Ladybug ou superior recomendada) com **Android SDK** configurado.
* **JDK 17** ou superior.
* **Back-end em execução:** Clone e inicie o servidor da [**AcheiQI API**](https://github.com/Issler78/achei-qi-api), garantindo que ela esteja ativa na porta **`8090`**.

### Passo a Passo de Instalação

1. **Clone este repositório:**
   ```bash
   git clone https://github.com/Issler78/achei-qi-mobile.git
   cd achei-qi-mobile
   ```
2. **Abra o projeto no Android Studio** e aguarde a sincronização completa das dependências do Gradle.
3. **Configure o endereço de conexão com a API** de acordo com o ambiente de testes escolhido (detalhado abaixo).
4. **Compile e execute** o módulo `app` no dispositivo ou emulador selecionado.

---

### Configuração de Conexão com a API (`RetrofitClient.kt`)

A comunicação entre o aplicativo Android e o back-end é centralizada na constante `URL` dentro do arquivo `client/RetrofitClient.kt`:

```kotlin
private const val URL = "http://localhost:8090/v1/"
```

> [!IMPORTANT]
> Como o back-end local roda na porta **`8090`** da sua máquina de desenvolvimento, o endereço de destino varia conforme o ambiente em que o aplicativo Android está sendo executado. Escolha o cenário correspondente abaixo antes de rodar o app:

| Cenário de Execução | Valor da Constante `URL` em `RetrofitClient.kt` | Configuração Adicional Necessária |
| :--- | :--- | :--- |
| **1. Celular Físico via USB (Padrão atual)** | `"http://localhost:8090/v1/"` | Executar túnel reverso via ADB no terminal. |
| **2. Emulador Android (AVD)** | `"http://10.0.2.2:8090/v1/"` | Nenhuma configuração extra de rede necessária. |
| **3. Celular Físico via Wi-Fi (Rede Local)** | `"http://192.168.x.x:8090/v1/"` | Ambos os dispositivos devem estar na mesma rede Wi-Fi. |

#### Detalhamento dos 3 Cenários

1. **Celular Físico via Cabo USB com Túnel ADB (Configuração Padrão do Repositório):**
   * Mantenha a constante inalterada em `RetrofitClient.kt`:
     ```kotlin
     private const val URL = "http://localhost:8090/v1/"
     ```
   * Com a **Depuração USB** ativada no smartphone e o dispositivo conectado ao computador, execute o comando abaixo no terminal para redirecionar a porta `8090` do celular diretamente para o `localhost` da sua máquina:
     ```bash
     adb reverse tcp:8090 tcp:8090
     ```

2. **Emulador Android (Android Virtual Device):**
   * No emulador Android, o endereço `localhost` aponta para o próprio sistema operacional emulado. Para alcançar o `localhost` da máquina hospedeira, altere a constante em `RetrofitClient.kt` para o IP especial de loopback do emulador:
     ```kotlin
     private const val URL = "http://10.0.2.2:8090/v1/"
     ```

3. **Celular Físico via Wi-Fi / Rede Local:**
   * Descubra o endereço **IPv4** local da máquina onde a API está rodando (`ipconfig` no Windows ou `ip a` / `ifconfig` no Linux/macOS) e atualize a constante em `RetrofitClient.kt` (substituindo `192.168.x.x` pelo IP da sua máquina):
     ```kotlin
     private const val URL = "http://192.168.x.x:8090/v1/"
     ```
   * Certifique-se de que o firewall do sistema operacional permite conexões de entrada na porta `8090`.

---

## Autores

Projeto idealizado e desenvolvido em conjunto por:

* **Matheus G. Issler** - [@Issler78](https://github.com/Issler78)
* **Pedro Damin** - [@pedrodamin](https://github.com/pedrodamin)
