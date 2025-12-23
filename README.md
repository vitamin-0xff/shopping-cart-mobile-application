# Shopping cart mobile application

A simple Android application that demonstrates a shopping flow with barcode scanning functionality.

## Features

*   **Welcome Screen:** A landing page to welcome the user.
*   **Shop Screen:** A screen to display products.
*   **Barcode Scanning:** Uses CameraX and ML Kit to scan barcodes.
*   **Navigation:** Uses Jetpack Navigation Compose to navigate between screens.

## Getting Started

To build and run this project, you will need to have Android Studio installed.

1.  Clone the repository: `git clone https://github.com/your-username/my-application.git`
2.  Open the project in Android Studio.
3.  Sync the project with Gradle files.
4.  Run the app on an Android emulator or a physical device.

## Project Structure

The project is structured as follows:

*   `app/src/main/java/com/example/myapplication/`: Contains the main source code for the application.
    *   `MainActivity.kt`: The main entry point of the application.
    *   `screens/`: Contains the composable functions for each screen (e.g., `WelcomeScreen.kt`, `ShopScreen.kt`).
    *   `ui/theme/`: Contains the theme and styling for the application.
    *   `viewmodels/`: Contains the ViewModels for the application.
    *   `backend/`: Contains the networking code for the application.

## Dependencies

The project uses the following main dependencies:

*   **UI:**
    *   [Jetpack Compose](https://developer.android.com/jetpack/compose): For building the UI.
    *   [Material 3](https://m3.material.io/): For Material Design components.
    *   [Navigation Compose](https://developer.android.com/jetpack/compose/navigation): For navigating between screens.
    *   [Coil](https://coil-kt.github.io/coil/): For image loading.
*   **Networking:**
    *   [Retrofit](https://square.github.io/retrofit/): For making network requests.
    *   [Gson](https://github.com/google/gson): For JSON serialization.
*   **Payments:**
    *   [Stripe](https://stripe.com/docs/android): For processing payments.
*   **Camera & Barcode Scanning:**
    *   [CameraX](https://developer.android.com/training/camerax): For camera functionality.
    *   [ZXing](https://github.com/journeyapps/zxing-android-embedded): For barcode scanning.
    *   [ML Kit](https://developers.google.com/ml-kit/vision/barcode-scanning): For barcode scanning.
