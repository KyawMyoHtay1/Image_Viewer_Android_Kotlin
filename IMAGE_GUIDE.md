# How to Add Real Images to Your Android Image Viewer App

## Step-by-Step Guide:

### 1. Download Images

- Go to Unsplash, Pexels, or Pixabay
- Search for images you like (e.g., "nature", "landscape", "animals")
- Download 3-5 images in JPG or PNG format
- Recommended size: 800x600 pixels or similar

### 2. Add Images to Android Project

1. Open Android Studio
2. Navigate to `app/src/main/res/drawable/` folder
3. Right-click in the drawable folder
4. Select "Paste" to add your downloaded images
5. Rename them to: `nature1.jpg`, `nature2.jpg`, `nature3.jpg`, etc.

### 3. Update MainActivity.kt

Replace the current image array with your new image names:

```kotlin
private val images = arrayOf(
    R.drawable.nature1,
    R.drawable.nature2,
    R.drawable.nature3,
    R.drawable.nature4,
    R.drawable.nature5
)
```

### 4. Update Image Counter

The counter will automatically show the correct count based on your array size.

## Alternative: I can help you create a script to automate this process!

Would you like me to:

1. Create a helper script to rename images properly?
2. Show you how to update the code for any number of images?
3. Provide specific image search terms for different categories?
