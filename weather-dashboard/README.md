# Weather Dashboard Android App

A modern, feature-rich weather application for Android that provides real-time weather information, forecasts, and location-based recommendations.

## 🌤️ Features

### Core Features
- **Real-time Weather Data** - Current temperature, humidity, wind speed, pressure
- **Weather Forecasts** - 5-day, 7-day forecasts
- **Multiple Locations** - Save and switch between different cities
- **Search Functionality** - Find weather for any city worldwide
- **Detailed Weather Info** - Visibility, sunrise/sunset times
- **Offline Support** - View cached weather data when offline
- **Dark Mode** - Supports light and dark themes

### Advanced Features
- **Hourly Forecast** - Hour-by-hour weather updates
- **Air Quality Index (AQI)** - Pollution levels
- **Severe Weather Alerts** - Real-time alert notifications
- **Location Services** - GPS-based automatic location detection
- **Analytics** - Weather trends and statistics

## 📱 Tech Stack

**Language:** Java/Kotlin  
**Architecture:** MVVM + Repository Pattern  
**UI:** Android Material Design 3  
**Networking:** Retrofit 2 + OkHttp3  
**Database:** Room Database  
**API:** OpenWeatherMap 5.0

## 🚀 Quick Start

### Prerequisites
- Android Studio 4.0+
- Android SDK API 24+
- OpenWeatherMap API Key (free)

### Installation

1. **Get API Key**
   - Visit https://openweathermap.org/api
   - Sign up and get API key

2. **Configure API Key**
   - Create `local.properties` in project root:
   ```properties
   OPENWEATHER_API_KEY=your_api_key_here
   ```

3. **Build and Run**
   ```bash
   Open in Android Studio
   File → Sync Now
   Run → Run 'app'
   ```

## 📁 Project Structure

```
weather-dashboard/
├── app/src/main/
│   ├── java/com/studyplanner/weather/
│   │   ├── activity/
│   │   ├── fragment/
│   │   ├── viewmodel/
│   │   ├── repository/
│   │   ├── api/
│   │   ├── db/
│   │   ├── model/
│   │   ├── adapter/
│   │   ├── util/
│   │   ├── service/
│   │   └── ui/
│   └── res/
├── docs/
├── build.gradle
└── README.md
```

## 🔧 Configuration

### Dependencies
- Retrofit 2 & OkHttp
- Room Database
- LiveData & ViewModel
- Hilt Dependency Injection
- Google Maps API
- MPAndroidChart
- Glide Image Loading

## 🌐 API Integration

### OpenWeatherMap Endpoints

```
Current Weather:
GET https://api.openweathermap.org/data/2.5/weather?q={city}&appid={API_KEY}

Forecast (5 days):
GET https://api.openweathermap.org/data/2.5/forecast?q={city}&appid={API_KEY}

Air Quality:
GET https://api.openweathermap.org/data/2.5/air_pollution?lat={lat}&lon={lon}
```

## 💾 Local Database

### Room Entities
- **weather** - Current weather data
- **location** - Saved locations
- **alert** - Weather alerts

## 🎨 UI Components

- Current Weather Card
- Forecast Cards  
- Hourly Forecast
- Detailed Info Card
- Air Quality Indicator
- Weather Alerts
- Search Suggestions
- Location Selector

## 🔐 Security

✅ Secure API key storage  
✅ HTTPS encryption  
✅ Input validation  
✅ Permission handling  

## 📊 Permissions

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
```

## 🧪 Testing

```bash
./gradlew test                    # Unit tests
./gradlew connectedAndroidTest   # Instrumented tests
```

## 🚀 Deployment

```bash
./gradlew assembleRelease         # Release APK
./gradlew bundleRelease           # App Bundle
```

## 📚 Documentation

- [Setup Guide](docs/SETUP.md)
- [API Documentation](docs/API.md)

## 📄 License

MIT License

## 👨‍💻 Author

**Harsh Parmar** - [@harshparmar70](https://github.com/harshparmar70)

---

**Made with ❤️ for weather enthusiasts**
