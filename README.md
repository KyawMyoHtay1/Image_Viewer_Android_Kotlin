# Image Viewer Android App

A simple Android application that allows users to view images stored in Android resources with forward and backward navigation buttons.

## Features

- **Image Display**: Shows one image at a time in a centered ImageView
- **Navigation**: Two buttons (Previous/Next) to navigate through images
- **Image Counter**: Displays current image position (e.g., "Image 1 of 5")
- **Modern UI**: Uses Material Design 3 theme with custom styling
- **Resource Management**: Images are stored in Android drawable resources

## App Structure

### Images

The app includes 5 images:

- `image1.jpg` - Nature image
- `image2.jpeg` - Nature image
- `image3.xml` - Green colored shape
- `image4.xml` - Orange colored shape
- `image5.xml` - Purple colored shape

### UI Components

- **ImageView**: Displays the current image with rounded border
- **Previous Button**: Navigates to the previous image (wraps to last image)
- **Next Button**: Navigates to the next image (wraps to first image)
- **Image Counter**: Shows current position in the image collection

### Styling

- **Theme**: Material Design 3 with custom color scheme
- **Colors**: Blue primary color (#2196F3) with light background (#F5F5F5)
- **Button Style**: Custom styled buttons with rounded corners
- **Image Border**: Rounded rectangle border around images

## Technical Implementation

### MainActivity.kt

- Manages image array with resource IDs
- Handles button click events for navigation
- Updates both image display and counter text
- Implements circular navigation (wraps around)

### Layout (activity_main.xml)

- LinearLayout with vertical orientation
- Centered ImageView with fixed dimensions (300dp x 300dp)
- Horizontal LinearLayout for navigation buttons
- TextView for image counter display

### Resources

- **Colors**: Defined in `colors.xml` for consistent theming
- **Styles**: Custom button styling in `styles.xml`
- **Themes**: Material Design 3 theme customization
- **Strings**: Localized text resources

## Usage

1. Launch the app
2. View the current image displayed in the center
3. Use "Previous" button to go to the previous image
4. Use "Next" button to go to the next image
5. The image counter shows your current position

## Build Instructions

1. Open the project in Android Studio
2. Sync Gradle files
3. Build the project: `./gradlew assembleDebug`
4. Install on device/emulator: `./gradlew installDebug`

## Requirements

- Android API level 24+ (Android 7.0)
- Kotlin support
- Material Design 3 components
