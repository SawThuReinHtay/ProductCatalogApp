# 🛍️ Product Catalog App (Android - MVVM + Clean Architecture)

A modern Android application built as an **interview test project**, demonstrating real-world app development skills using **MVVM architecture, Retrofit, Room, Coroutines, and Jetpack Compose UI**.

This app consumes products from the **DummyJSON API** and provides a complete shopping-style experience including authentication, product browsing, details view, favorites, and search functionality.

---

## 🚀 Features

### 🔐 Authentication
- Simple **Login screen**
- Basic validation and navigation flow control

---

### 📦 Product Listing
- Fetches product data from:
  👉 https://dummyjson.com/products
- Displays products in a clean, modern UI
- Supports:
  - Loading state
  - Error handling
  - Empty state UI

---

### 🔍 Search Functionality
- Real-time search across product list
- Smooth filtering experience

---

### 📄 Product Details Screen
- Full product information view including:
  - Images gallery (swipeable)
  - Price & discount
  - Stock availability
  - Rating & reviews
  - Shipping & warranty info

---

### ❤️ Favorites (Local Storage)
- Save/remove favorite products
- Implemented using **Room Database**
- Offline persistence support

---

### 📱 Modern UI/UX
- Clean and minimal design
- Jetpack Compose UI components
- Responsive layout handling
- Smooth navigation between screens

---

## 🧠 Architecture & Tech Stack

### 🏗️ Architecture
- MVVM (Model - View - ViewModel)
- Repository Pattern
- Clean Architecture principles
- Separation of concerns

---

### ⚙️ Tech Stack

- Kotlin
- Jetpack Compose
- Retrofit – API networking
- Room Database – local storage
- Coroutines & Flow – async operations
- ViewModel
- Material 3 UI

---

## 📡 API Integration

Data is fetched from:

https://dummyjson.com/products

Handled using:
- Retrofit service layer
- Repository pattern
- Coroutine-based async calls

---

## 💾 Local Storage

Favorites are stored using:

- Room Database
- DAO pattern
- Offline persistence support

---

## 🧩 Project Highlights

This project was built as an **interview assessment**, but goes beyond basic requirements by focusing on:

- Clean MVVM architecture
- Scalable project structure
- Proper state handling (loading, error, empty)
- Swipeable image and review UI
- Expandable sections (reviews, shipping, warranty, metadata)
- Professional UI using Jetpack Compose
- Real-world e-commerce app behavior

---

## 🛠️ Key Learnings

- Building a production-style Android app structure
- Managing UI state effectively in Jetpack Compose
- Retrofit + Coroutines API handling
- Room database integration
- Clean architecture implementation
- Improving UX with modern UI patterns

---

## 📌 Future Improvements

- JWT authentication system
- Shopping cart & checkout flow
- Pagination for product list
- Dark mode support
- Better offline caching
- Unit & UI testing

---

## 👨‍💻 Author

Built by **Saw Thu Rein Htay**

Android Developer focused on modern, scalable mobile applications.

---

## ⭐ Note

This project was developed as part of an **interview test assignment**, enhanced with additional features and UI improvements to demonstrate real-world Android development skills.
