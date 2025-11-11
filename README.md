# WeatherApp

WeatherApp is an Android application developed in **Kotlin** using **Jetpack Compose** and **Clean Architecture**. It allows users to check the current weather and forecast for any city in real time, fetching data from an external API. The project focuses on creating a clean, scalable, and maintainable codebase while following modern Android development practices.

## Overview

The app provides an intuitive and modern user interface built entirely with Jetpack Compose. It dynamically adapts to different screen sizes and orientations, ensuring a consistent user experience across devices. The architecture is divided into three layers: **Data**, **Domain**, and **Presentation**, ensuring a clear separation of concerns and easy testing.

Hilt is used for dependency injection to simplify component management and improve modularity. Coroutines and Flow are implemented for asynchronous data handling and reactive updates, allowing the UI to respond automatically to state changes. The app consumes a weather API to display real-time information such as temperature, humidity, and weather conditions.

WeatherApp also includes error handling for network failures, loading states, and user-friendly messages when data is unavailable. It is designed to be easily extendable, allowing future integration with location services, offline caching, and theming options such as dark mode.

## Technical Stack

The main technologies used are Kotlin, Jetpack Compose, Hilt, Coroutines, Flow, and Retrofit for network requests. The project follows Android’s modern development guidelines and leverages Material Design for a clean and accessible interface.

## Future Work

Upcoming improvements include integrating a geolocation feature for automatic city detection, implementing local caching for offline mode, and adding unit and UI tests to ensure stability and reliability across devices.
