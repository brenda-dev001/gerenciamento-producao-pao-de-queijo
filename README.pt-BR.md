# 🧀 Tradição de Minas — Gestão da Produção de Pães de Queijo

[English](README.md) | Português

Aplicativo Android desenvolvido como projeto acadêmico durante minha formação em Análise e Desenvolvimento de Sistemas. Permite gerenciar filiais produtoras de pão de queijo, cadastros de produtos, avaliações de qualidade e estatísticas com Kotlin, Jetpack Compose e Firebase Cloud Firestore.

## ✨ Funcionalidades

- Cadastrar, listar, editar e excluir filiais produtoras.
- Registrar cidade, quantidade de funcionários e produção diária em quilos de cada filial.
- Gerenciar pães de queijo vinculados a cada filial.
- Registrar nome, tipo, preço e notas de aroma, aparência, formato e sabor dos produtos.
- Consultar detalhes dos produtos e das filiais em diálogos.
- Impedir a exclusão de filiais que ainda possuem produtos vinculados.
- Armazenar dados das filiais e dos produtos no Cloud Firestore.
- Consultar estatísticas:
  - Total de produtos e filiais cadastrados.
  - Produtos mais caros e suas filiais, incluindo empates.
  - Produtos ordenados pela nota de sabor, da maior para a menor.
  - Preço médio dos produtos por filial.
  - Produtos com a maior nota de aroma, incluindo empates.
  - Filiais com mais produtos com nota 1 ou 2 em aparência, incluindo empates.

## 📱 Capturas de Tela

Telas capturadas com o aplicativo em execução em um emulador Android. A interface está em português.

| Tela inicial | Unidades produtoras |
| :---: | :---: |
| <img src="docs/screenshots/home.png" alt="Tela inicial com acesso às unidades e estatísticas" width="260"> | <img src="docs/screenshots/branches.png" alt="Unidades com quantidade de funcionários e produção diária" width="260"> |
| **Estatísticas** | **Maior nota de aroma** |
| <img src="docs/screenshots/statistics.png" alt="Menu com as seis estatísticas disponíveis" width="260"> | <img src="docs/screenshots/highest-aroma.png" alt="Produtos empatados na maior nota de aroma e sua filial" width="260"> |

## 🛠️ Tecnologias Utilizadas

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Material 3](https://img.shields.io/badge/Material_3-757575?style=for-the-badge&logo=materialdesign&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-DD2C00?style=for-the-badge&logo=firebase&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)
![Android Studio](https://img.shields.io/badge/Android_Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=black)

| Tecnologia | Finalidade |
| --- | --- |
| Kotlin | Lógica da aplicação e modelos de dados |
| Jetpack Compose | Interface declarativa e gerenciamento de estado |
| Material 3 | Botões, diálogos, campos de entrada e outros componentes de interface |
| Navigation Compose | Navegação entre telas |
| Firebase Cloud Firestore | Armazenamento de filiais e produtos na nuvem |
| Kotlin Coroutines | Operações assíncronas com o banco de dados |
| Gradle Kotlin DSL | Configuração de compilação e dependências |
| Android Studio | Ambiente de desenvolvimento Android |

## ⚙️ Como Funciona

A tela inicial oferece acesso às filiais produtoras e às estatísticas. Ao acessar uma filial, é possível gerenciar seus produtos e consultar suas avaliações de qualidade e preços.

O código separa os modelos de dados (`model`), as operações com o Firestore e os cálculos estatísticos (`controller`), as telas em Compose (`view`) e as rotas de navegação (`navigation`).

`Filial` representa uma unidade produtora, enquanto `PaoDeQueijo` representa um produto. O Firestore armazena esses dados nas coleções `filial` e `paesDeQueijo`. Cada produto referencia sua filial pelo campo `fk_id_unidade`.

Os controllers usam funções suspensas para ler e gravar dados. O estado do Compose atualiza as telas após o carregamento, e as estatísticas são calculadas a partir dos registros consultados.

## 📁 Estrutura do Projeto

```text
gerenciamento-producao-pao-de-queijo/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/p2/
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── navigation/
│   │   │   ├── ui/theme/
│   │   │   ├── view/
│   │   │   └── MainActivity.kt
│   │   ├── res/
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── README.md
└── README.pt-BR.md
```

## 🚀 Executando o Projeto

1. Instale o Android Studio com suporte ao Android Gradle Plugin utilizado no projeto. O toolchain do daemon do Gradle está configurado para JDK 25.
2. Clone o repositório:

   ```bash
   git clone https://github.com/brenda-dev001/gerenciamento-producao-pao-de-queijo.git
   cd gerenciamento-producao-pao-de-queijo
   ```

3. Abra o projeto no Android Studio e instale os componentes do SDK solicitados. O projeto utiliza compile SDK 37.1 e target SDK 37.
4. Configure o Firebase:
   - Crie ou selecione um projeto no Firebase.
   - Registre um aplicativo Android com o nome de pacote `com.example.p2`.
   - Baixe o arquivo `google-services.json` e coloque-o em `app/google-services.json`.
   - Crie um banco Cloud Firestore e configure as regras de acesso para o ambiente desejado. O aplicativo ainda não possui fluxo de login.
   - Os controllers criam documentos em `filial` e `paesDeQueijo` ao salvar os cadastros; não é necessário importar dados iniciais.
5. Conclua a sincronização do Gradle.
6. Inicie um emulador ou conecte um dispositivo com Android 12 (API 31) ou superior, com acesso à internet para as operações com o Firestore.
7. Execute a configuração `app` no Android Studio.

O arquivo de configuração do Firebase está fora do controle de versão e deve ser fornecido localmente.

## 📌 Status do Projeto

Projeto acadêmico para praticar Kotlin, Compose, operações CRUD, persistência na nuvem, navegação, coroutines e cálculos estatísticos. A interface do aplicativo está em português.

## 👩‍💻 Autora

Desenvolvido por [Brenda](https://github.com/brenda-dev001)
