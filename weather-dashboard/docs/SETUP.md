# Weather Dashboard Setup Guide

## Prerequisites

- Android Studio 4.0+
- Android SDK API 24+
- OpenWeatherMap API Key (free from https://openweathermap.org)

## Step 1: Get API Key

1. Visit https://openweathermap.org/api
2. Sign up for free account
3. Go to API keys section
4. Copy your API key

## Step 2: Configure API Key

Create `local.properties` in project root:

```properties
OPENWEATHER_API_KEY=your_openweather_api_key_here
```

Or edit `app/build.gradle`:

```gradle
android {
    defaultConfig {
        buildConfigField "String", "OPENWEATHER_API_KEY", "\"your_api_key\""
    }
}
```

## Step 3: Build and Run

1. Open in Android Studio
2. File → Sync Now
3. Build → Make Project
4. Run → Run 'app'
5. Grant location permission

## Troubleshooting

### Build Fails
- Invalidate caches: File → Invalidate Caches → Invalidate and Restart
- Delete .gradle folder
- Resync: File → Sync Now

### API Key Issues
- Verify API key is valid
- Check if API is enabled on OpenWeatherMap

### Location not Working
- Check if location permission is granted
- Enable location on device
