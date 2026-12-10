# COMC 2742 - Exercise 2G

John Heim

### Ex2G: Android App for Sensor Readings - Completed 12/10/2026

Created an Android application that requests the most recent readings for a sensor from the
Property Monitor web API and displays them in a scrolling list. Each item shows the reading ID,
the date and time, and the value, and tapping an item displays its reading ID in a message.

The Sensor, SensorReading, and SensorReadingJSONParser classes were brought over from exercise 2F.
The parser was changed to take the JSON as a string and to use the org.json library that is built
into Android. A SensorReadingHolder and SensorReadingAdapter connect the list of readings to a
RecyclerView, and the web request is made in the background with the LoopJ AsyncHttpClient. If the
server cannot be reached, the app displays a message and shows test readings from exercise 2F.

## Project

- Android Studio project, written in Java
- Package: `edu.southeastmn.jheim2742ex2g1`
- Minimum SDK: API 26 (Android 8.0), needed for `LocalDateTime`

## Classes

| Class | Purpose |
|---|---|
| `MainActivity` | Requests the readings from the web API and displays them |
| `Sensor` | A sensor and its collection of readings (from exercise 2F) |
| `SensorReading` | One reading: ID, sensor ID, date and time, value (from exercise 2F) |
| `SensorReadingJSONParser` | Parses the JSON from the web API into `SensorReading` objects |
| `SensorReadingHolder` | Holds the views for one reading in the list and handles the tap |
| `SensorReadingAdapter` | Supplies the RecyclerView with a holder for each reading |

## Running

Open the project in Android Studio, let Gradle sync, and run the `app` configuration on an
emulator or device with API 26 or higher. The sensor ID is the number in the URL in
`MainActivity.loadSensorReadings()`.
