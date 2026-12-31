# 🍰 RecipeBox – Dessert Recipes App

**RecipeBox** is a modern Android application designed for dessert lovers. It helps users discover delicious dessert recipes, explore ingredients, follow cooking instructions, and save their favourite recipes in one place.

Built using **Kotlin, Jetpack Compose, Material 3, and Firebase**, RecipeBox provides a clean, responsive, and user-friendly experience across Android devices.

---

## 📱 Screenshots

<!-- Add your application screenshots here -->

| Home Screen | Recipe Details | Favourites |
|---|---|---|
| Add Screenshot | Add Screenshot | Add Screenshot |

---

## ✨ Features

- 🏠 **Home Screen:** Explore a collection of delicious dessert recipes.
- 🔍 **Search Recipes:** Search for recipes by name.
- 🧁 **Recipe Categories:** Browse recipes by category.
- 📖 **Recipe Details:** View recipe images, ingredients, and cooking instructions.
- ❤️ **Favourite Recipes:** Save and manage your favourite desserts.
- ☑️ **Ingredient Checklist:** Check ingredients while preparing a recipe.
- 📱 **Responsive UI:** Adaptive layouts for phones, tablets, and large screens.
- 🔄 **Dynamic Data:** Load recipe information from an online API.
- 🔥 **Firebase Integration:** Use Firebase services for supported backend functionality.

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Kotlin | Primary programming language |
| Jetpack Compose | Modern declarative UI |
| Material 3 | UI components and design system |
| Navigation 3 | App navigation |
| Material Adaptive | Responsive list-detail layouts |
| MVVM | Application architecture |
| Kotlin Coroutines | Asynchronous operations |
| StateFlow | Reactive UI state management |
| Retrofit | REST API integration |
| Coil 3 | Recipe image loading |
| Firebase | Backend and cloud services |
| TheMealDB API | Dessert recipe data |

---

## 🏗️ Architecture

RecipeBox follows the **MVVM (Model-View-ViewModel)** architecture to maintain clean, scalable, and maintainable code.

```text
UI Layer
   |
   v
ViewModel
   |
   v
Repository
   |
   v
Remote Data Source
   |
   v
TheMealDB API / Firebase
```

### Project Structure

```text
com.example.recipebox
│
├── data
│   ├── remote
│   │   ├── RecipeApiService.kt
│   │   ├── RetrofitInstance.kt
│   │   └── RecipeDto.kt
│   │
│   └── repository
│       └── RecipeRepository.kt
│
├── model
│   └── Recipe.kt
│
├── viewmodel
│   ├── RecipeViewModel.kt
│   └── RecipeUiState.kt
│
├── navigation
│   └── AppNavigation.kt
│
└── ui
    ├── screens
    │   ├── home
    │   │   ├── HomeScreen.kt
    │   │   └── RecipeGrid.kt
    │   │
    │   ├── detail
    │   │   └── RecipeDetailScreen.kt
    │   │
    │   └── favourites
    │       └── FavouriteScreen.kt
    │
    └── components
        ├── RecipeCard.kt
        ├── RecipeImage.kt
        ├── RecipeHeroImage.kt
        ├── IngredientItem.kt
        ├── InstructionItem.kt
        ├── SearchBar.kt
        ├── CategoryChip.kt
        ├── LoadingState.kt
        └── EmptyState.kt
```

---

## 🔥 Firebase Integration

Firebase is used for backend functionality in RecipeBox.

Depending on the Firebase services enabled in the project, integration can include:

- Firebase Authentication – User registration and login.
- Cloud Firestore – Store user information and favourite recipes.
- Firebase Analytics – Track application usage and user engagement.

*Only the Firebase services actually configured and implemented in the project should be listed as active features.*

---

## 🌐 API Integration

RecipeBox uses [TheMealDB API](https://www.themealdb.com/api.php) to retrieve dessert recipes.

**Base URL:**

```text
https://www.themealdb.com/api/json/v1/1/
```

### API Endpoints

| Endpoint | Description |
|---|---|
| `filter.php?c=Dessert` | Fetch dessert recipes |
| `lookup.php?i={id}` | Get complete recipe details |
| `search.php?s={name}` | Search recipes by name |
| `random.php` | Fetch a random recipe |

---

## ⚙️ Installation and Setup

Follow these steps to run RecipeBox locally.

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/RecipeBox.git
```

### 2. Open the Project

- Open Android Studio.
- Select **Open Project**.
- Choose the cloned RecipeBox folder.
- Wait for Gradle sync to finish.

### 3. Configure Firebase

1. Open [Firebase Console](https://console.firebase.google.com/).
2. Create a Firebase project.
3. Add an Android app using your application package name.
4. Download `google-services.json`.
5. Place it inside the `app/` directory.
6. Configure the Google Services Gradle plugin and required Firebase dependencies.
7. Enable the Firebase services used by your application.

### 4. Internet Permission

Ensure the following permission is present in `AndroidManifest.xml`:

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

### 5. Run the Application

- Connect an Android device or start an emulator.
- Click the **Run** button in Android Studio.
- Enjoy exploring dessert recipes!

---

## 🎨 UI Design

RecipeBox focuses on a clean and modern user experience.

Design highlights:

- Material 3 design principles.
- Rounded recipe cards.
- Attractive food imagery.
- Smooth scrolling and navigation.
- Adaptive layouts for different screen sizes.
- Reusable Jetpack Compose components.

---

## 🚀 Future Improvements

- [ ] User authentication with Firebase.
- [ ] Cloud synchronization of favourite recipes.
- [ ] Personal recipe collections.
- [ ] Dark mode support.
- [ ] Offline recipe access.
- [ ] Shopping list generation from ingredients.
- [ ] User ratings and reviews.
- [ ] Cooking time and difficulty filters.

---

## 🤝 Contributing

Contributions are welcome!

1. Fork this repository.
2. Create a new feature branch.
3. Commit your changes.
4. Push your branch.
5. Open a Pull Request.

---

## 📄 License

This project is developed for educational and learning purposes. You can add an appropriate open-source license if you intend to distribute or reuse the project.

---

## 👨‍💻 Developer

**RecipeBox – Dessert Recipes Android Application**

Developed with ❤️ using Kotlin and Jetpack Compose.

⭐ If you like this project, consider giving the repository a star!
