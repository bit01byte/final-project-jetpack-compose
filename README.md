# iCare Shop - Beauty E-commerce App

A complete Jetpack Compose Android e-commerce application for beauty products.

## Screenshots

### App flow
| Splash | Login | Home |
|-------|-------|------|
| <img src="screenshots/splash_small.jpg" width="220"/> | <img src="screenshots/login_small.jpg" width="220"/> | <img src="screenshots/home_small.jpg" width="220"/> |

### Navigation
| Categories | Favourite | Cart (empty) |
|------------|----------|--------------|
| <img src="screenshots/categories_small.jpg" width="220"/> | <img src="screenshots/fav_empty.jpg" width="220"/> | <img src="screenshots/cart_empty.jpg" width="220"/> |

### Cart states
| One item | Full |
|----------|------|
| <img src="screenshots/cart_one_item.jpg" width="220"/> | <img src="screenshots/cart_full.jpg" width="220"/> |

### Favourite
| With items |
|------------|
| <img src="screenshots/fav_2items.jpg" width="220"/> |

### Account
| Settings | Edit |
|----------|------|
| <img src="screenshots/account_settings.jpg" width="220"/> | <img src="screenshots/account_edit.jpg" width="220"/> |

### Product
| Details |
|---------|
| <img src="screenshots/product_details.jpg" width="220"/> |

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

## How to Run

1. Open the project in Android Studio
2. Sync project with Gradle files
3. Run on an emulator or physical device

## Build

```bash
./gradlew assembleDebug
```
