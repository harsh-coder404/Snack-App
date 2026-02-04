# ☕ Snack-App (Coffee Shop App)

A modern Android coffee shop application built with Kotlin and Jetpack Compose. This app provides a beautiful and intuitive interface for browsing coffee products, managing favorites, and placing orders.

## ✨ Features

- **Welcome Screen**: Engaging splash screen with smooth transitions
- **Product Browsing**: Browse through a collection of coffee products with beautiful card designs
- **Search Functionality**: Quick search to find your favorite coffee
- **Category Filters**: Filter products by categories (Coffee, Espresso, Cappuccino, etc.)
- **Product Details**: View detailed information about each product including description, price, and size options
- **Favorites**: Save your favorite products for quick access
- **Shopping Cart**: Add products to cart with size selection
- **Multiple Payment Options**: Support for various payment methods (Wallet, Mobile Banking)
- **User Profile**: Manage your account and preferences
- **Modern UI**: Material Design 3 with dark theme support

## 🛠️ Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **Navigation**: Jetpack Navigation Compose
- **Serialization**: Kotlinx Serialization
- **Material Design**: Material 3 Components
- **Minimum SDK**: 28 (Android 9.0)
- **Target SDK**: 36

## 📋 Prerequisites

Before you begin, ensure you have the following installed:
- Android Studio Hedgehog (2023.1.1) or newer
- JDK 11 or higher
- Android SDK with API level 36
- Gradle 8.0+

## 🚀 Getting Started

### Installation

1. Clone the repository:
```bash
git clone https://github.com/harsh-coder404/Snack-App.git
cd Snack-App
```

2. Open the project in Android Studio:
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned repository folder
   - Click "OK"

3. Sync Gradle:
   - Android Studio should automatically sync Gradle
   - If not, click "File" → "Sync Project with Gradle Files"

### Building the App

#### Using Android Studio
1. Connect an Android device or start an emulator
2. Click the "Run" button (▶️) or press `Shift + F10`
3. Select your target device
4. Wait for the app to build and install

#### Using Command Line
```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Install on connected device
./gradlew installDebug
```

### Running Tests

```bash
# Run unit tests
./gradlew test

# Run instrumented tests
./gradlew connectedAndroidTest
```

## 📁 Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/example/coffeeapp/
│   │   │   ├── domain/
│   │   │   │   └── model/          # Data models
│   │   │   ├── presentation/
│   │   │   │   ├── navigation/     # Navigation graph and routes
│   │   │   │   ├── screens/        # UI screens
│   │   │   │   │   ├── welcomescreen/
│   │   │   │   │   ├── homescreen/
│   │   │   │   │   ├── detailscreen/
│   │   │   │   │   ├── cartscreen/
│   │   │   │   │   ├── favouritesscreen/
│   │   │   │   │   └── profilescreen/
│   │   │   │   └── ui_theme/       # Theme and styling
│   │   │   └── MainActivity.kt     # Entry point
│   │   └── res/
│   │       ├── drawable/           # Images and icons
│   │       ├── values/             # Strings, colors, themes
│   │       └── xml/                # XML resources
│   ├── androidTest/                # Instrumented tests
│   └── test/                       # Unit tests
└── build.gradle.kts                # App-level Gradle config
```

## 🎨 Screens

1. **Welcome Screen**: Initial splash screen with app branding
2. **Home Screen**: Product grid with search and category filters
3. **Detail Screen**: Product details with size selection and add-to-cart
4. **Cart Screen**: Shopping cart with payment options
5. **Favourites Screen**: Saved favorite products
6. **Profile Screen**: User account management

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a new branch (`git checkout -b feature/amazing-feature`)
3. Make your changes
4. Commit your changes (`git commit -m 'Add some amazing feature'`)
5. Push to the branch (`git push origin feature/amazing-feature`)
6. Open a Pull Request

## 📝 License

This project is open source and available under the [MIT License](LICENSE).

## 👨‍💻 Author

**harsh-coder404**

## 🙏 Acknowledgments

- Material Design 3 for beautiful UI components
- Jetpack Compose team for the modern UI toolkit
- Android community for continuous support

---

**Note**: This is a demo/learning project. Feel free to use it as a reference for your own projects!