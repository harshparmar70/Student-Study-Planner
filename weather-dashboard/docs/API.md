# Weather Dashboard - API Documentation

## OpenWeatherMap API

### Base URL
```
https://api.openweathermap.org/data/2.5/
```

### Current Weather
```
GET /weather?q={city}&appid={key}&units=metric
```

**Response:**
```json
{
  "name": "London",
  "main": {
    "temp": 15.5,
    "feels_like": 14.2,
    "humidity": 72,
    "pressure": 1013
  },
  "weather": [
    {
      "main": "Clouds",
      "description": "broken clouds",
      "icon": "04d"
    }
  ],
  "wind": {
    "speed": 3.5,
    "deg": 230
  },
  "visibility": 10000,
  "dt": 1623880800
}
```

### 5-Day Forecast
```
GET /forecast?q={city}&appid={key}&units=metric
```

## Response Codes

- **200 OK** - Successful
- **401** - Invalid API key
- **404** - City not found
- **429** - Rate limit exceeded

## Rate Limits

- Free tier: 60 calls/minute
- 5-day forecast: Included
