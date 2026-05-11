# Currency Converter Application (Java API Project)

## Description
Currency Converter is a Java console-based application that converts one currency into another using real-time exchange rates fetched from an external API.

The project demonstrates:
- API Integration in Java
- HTTP Requests using HttpClient
- JSON Parsing using Gson
- BigDecimal for accurate currency calculations
- Clean OOP-based architecture

---

# Technologies Used

- Java
- Java HttpClient
- Gson Library
- REST API
- BigDecimal
- OOP Concepts

---

# Features

## Real-Time Currency Conversion
The application fetches live exchange rates from an external currency API.

Example:
- USD → PKR
- EUR → USD
- GBP → AED

---

## API Integration
Uses Java HttpClient to:
- Send GET requests
- Receive JSON responses
- Parse JSON into Java objects

---

## Accurate Financial Calculations
BigDecimal is used instead of float/double to avoid precision issues in currency calculations.

---

## Response Time Monitoring
The system measures:
- API response time in milliseconds

Useful for performance analysis.

---

# Project Structure

## Classes Overview

### Main
Handles:
- User input
- Currency selection
- Final output display

---

### ApiController
Responsible for:
- API calls
- JSON deserialization
- Currency conversion logic

---

### ApiMethods
Interface containing:
- API fetching method
- Conversion method

---

### ApiResponse
Model class representing API JSON response.

Stores:
- Base currency
- Target currency
- Conversion rate
- API result status

---

# API Used

ExchangeRate API:
https://www.exchangerate-api.com/

Example Endpoint:
https://v6.exchangerate-api.com/v6/API-KEY/pair/USD/PKR

---

# OOP Concepts Used

## Abstraction
Implemented using interface:
ApiMethods

---

## Encapsulation
API response data stored privately inside ApiResponse class.

---

## Modularity
Each class has a separate responsibility.

---

# How It Works

## Step 1
User enters:
- Base currency
- Target currency
- Amount

---

## Step 2
Application sends API request.

---

## Step 3
JSON response is converted into Java object using Gson.

---

## Step 4
Amount is converted using exchange rate.

---

## Step 5
Converted currency amount is displayed.

---

# Example Output

Enter your base currency? (USD-PKR-XXX)
USD

Enter your targeted currency? (USD-PKR-XXX)
PKR

Enter Amount to convert:
100

API Response Time: 532 ms

Given Amount: 100 USD
Converted Amount: 27850 PKR

---

# Why BigDecimal?

BigDecimal is used because:
- Currency calculations require high precision
- float/double may produce rounding errors

Example:
0.1 + 0.2 ≠ exact result in double

BigDecimal avoids this issue.

---

# Requirements

- Java 11+
- Gson Library
- Internet Connection

---

# Future Improvements

- GUI Interface using JavaFX/Swing
- Currency Conversion History
- Multi-Currency Conversion
- Spring Boot REST API Version
- Database Integration
- Error Handling Improvements
- Support for Crypto Currency

---

# Learning Outcomes

This project helps understand:
- REST API Consumption
- JSON Parsing
- HttpClient Usage
- Financial Calculations
- Java OOP Architecture
- Real-world API Integration

---

# Author

Developed by:
Syed Muneeb Ahmed

BS Software Engineering Student
Java & Spring Boot Developer

---

# License

This project is for educational and learning purposes only.