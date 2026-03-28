# Beauty Shop App

A complete Jetpack Compose Android e-commerce application for beauty products.

## Features

- **10 Screens**: Splash, Login, Home, Categories, Cart, Favorites, Account, Account Edit, Product Details
- **Bottom Navigation**: Home, Categories, Cart, Favorites, Account
- **ViewModel Architecture**: State management with MVVM pattern
- **Navigation**: Type-safe navigation with arguments
- **Functional Features**:
  - Add/remove products from cart
  - Add/remove products from favorites
  - Update cart quantities
  - Edit user profile
  - Product details with image gallery

## Tech Stack

- **AGP**: 8.13
- **Kotlin**: 2.0.21
- **SDK**: 36
- **Gradle**: 8.14.3
- **Compose BOM**: 2024.09.00
- **Navigation**: Compose Navigation 2.8.1
- **Image Loading**: Coil 2.7.0

## Project Structure

```
app/src/main/java/com/beautyshop/
├── data/
│   └── Models.kt           # Data classes (Product, CartItem, User, Category)
├── navigation/
│   └── Navigation.kt       # Navigation setup and routes
├── ui/
│   ├── components/
│   │   └── BottomNavigation.kt  # Bottom navigation bar
│   ├── screens/
│   │   ├── SplashScreen.kt
│   │   ├── LoginScreen.kt
│   │   ├── HomeScreen.kt
│   │   ├── CategoriesScreen.kt
│   │   ├── CartScreen.kt
│   │   ├── FavoritesScreen.kt
│   │   ├── AccountScreen.kt
│   │   ├── AccountEditScreen.kt
│   │   └── ProductDetailsScreen.kt
│   └── theme/
│       ├── Color.kt
│       ├── Type.kt
│       └── Theme.kt
├── viewmodel/
│   └── MainViewModel.kt    # Main ViewModel for state management
└── MainActivity.kt
```

## Screens

1. **Splash Screen**: Animated logo with flower design
2. **Login Screen**: Phone number login with social login options
3. **Home Screen**: Product grid with banner and favorites
4. **Categories Screen**: Grid of product categories
5. **Cart Screen**: Cart items with quantity controls and checkout
6. **Favorites Screen**: Favorite products grid
7. **Account Screen**: User profile with menu options
8. **Account Edit Screen**: Edit user profile information
9. **Product Details Screen**: Product info with images, rating, description

## Color Scheme

- **Primary**: Red (#B71C1C)
- **Background**: Cream (#F9F5F0)
- **Accent**: Pink (#FF6B6B)
- **Text Primary**: Dark Gray (#212121)
- **Text Secondary**: Medium Gray (#757575)

## How to Run

1. Open the project in Android Studio
2. Sync project with Gradle files
3. Run on an emulator or physical device

## Build

```bash
./gradlew assembleDebug
```

## Notes

- The app uses Coil for image loading with placeholder URLs
- Sample data is pre-populated in the ViewModel
- All buttons are functional with proper state management
- Navigation arguments are used for product details
