# 🧀 Tradição de Minas — Cheese Bread Production Management

English | [Português](README.pt-BR.md)

Android application developed as an academic project during my Systems Analysis and Development studies. It manages cheese bread (*pão de queijo*) production branches, product records, quality ratings, and statistics using Kotlin, Jetpack Compose, and Firebase Cloud Firestore.

## ✨ Features

- Create, list, update, and delete production branches.
- Track each branch's city, employee count, and daily production in kilograms.
- Manage cheese bread records associated with each branch.
- Record product names, types, prices, and ratings for aroma, appearance, shape, and flavor.
- View product and branch details in dialogs.
- Prevent deleting branches that still have associated products.
- Store branch and product data in Cloud Firestore.
- View statistics:
  - Total registered products and branches.
  - Most expensive products and their branches, including ties.
  - Products sorted by flavor rating, from highest to lowest.
  - Average product price per branch.
  - Products with the highest aroma rating, including ties.
  - Branches with the most products rated 1 or 2 for appearance, including ties.

## 📱 Screenshots

Screens captured from the application running in an Android emulator. The interface is in Portuguese.

| Home | Production branches |
| :---: | :---: |
| <img src="docs/screenshots/home.png" alt="Home screen with access to branches and statistics" width="260"> | <img src="docs/screenshots/branches.png" alt="Branches with employee counts and daily production" width="260"> |
| **Statistics** | **Highest aroma rating** |
| <img src="docs/screenshots/statistics.png" alt="Menu with the six available statistics" width="260"> | <img src="docs/screenshots/highest-aroma.png" alt="Products tied for the highest aroma rating and their branch" width="260"> |

## 🛠️ Technologies Used

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Material 3](https://img.shields.io/badge/Material_3-757575?style=for-the-badge&logo=materialdesign&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-DD2C00?style=for-the-badge&logo=firebase&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)
![Android Studio](https://img.shields.io/badge/Android_Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=black)

| Technology | Purpose |
| --- | --- |
| Kotlin | Application logic and data models |
| Jetpack Compose | Declarative user interface and state management |
| Material 3 | Buttons, dialogs, input fields, and other UI components |
| Navigation Compose | Navigation between screens |
| Firebase Cloud Firestore | Cloud storage for branches and products |
| Kotlin Coroutines | Asynchronous database operations |
| Gradle Kotlin DSL | Build and dependency configuration |
| Android Studio | Android development environment |

## ⚙️ How It Works

The home screen provides access to production branches and statistics. From a branch, users can manage its products and inspect their quality ratings and prices.

The code separates data models (`model`), Firestore operations and statistical calculations (`controller`), Compose screens (`view`), and navigation routes (`navigation`).

`Filial` represents a branch, while `PaoDeQueijo` represents a product. Firestore stores them in the `filial` and `paesDeQueijo` collections. Each product references its branch through `fk_id_unidade`.

Controllers use suspending functions to read and write data. Compose state updates the screens after loading, and statistics are calculated from the retrieved records.

## 📁 Project Structure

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

## 🚀 Running the Project

1. Install Android Studio with support for the Android Gradle Plugin used by the project. The Gradle daemon toolchain is configured for JDK 25.
2. Clone the repository:

   ```bash
   git clone https://github.com/brenda-dev001/gerenciamento-producao-pao-de-queijo.git
   cd gerenciamento-producao-pao-de-queijo
   ```

3. Open the project in Android Studio and install the requested SDK components. The project uses compile SDK 37.1 and target SDK 37.
4. Configure Firebase:
   - Create or select a Firebase project.
   - Register an Android app with package name `com.example.p2`.
   - Download its `google-services.json` and place it in `app/google-services.json`.
   - Create a Cloud Firestore database and configure access rules for your intended environment. The app currently has no sign-in flow.
   - The controllers create documents in `filial` and `paesDeQueijo` when records are saved; no initial data import is needed.
5. Complete Gradle synchronization.
6. Start an emulator or connect an Android device running Android 12 (API 31) or later, with internet access for Firestore operations.
7. Run the `app` configuration in Android Studio.

The Firebase configuration file is excluded from version control and must be supplied locally.

## 📌 Project Status

Academic project for practicing Kotlin, Compose, CRUD operations, cloud persistence, navigation, coroutines, and statistical calculations. The application interface is in Portuguese.

## 👩‍💻 Author

Developed by [Brenda](https://github.com/brenda-dev001)
