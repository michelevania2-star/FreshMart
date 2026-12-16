# FreshMart Customer App (Set B - Case 1)

An Android application developed in **Java** using a local **SQLite** database for the Mobile Application Development Final Examination (Semester 20261).

## Student Information
* Student Name: Michele Vania M Daeli
* Student ID: 012202500040
* Study Program: Information Systems
* Assigned Set & Case: Set B - Case 1

## Application Overview
FreshMart Customer App is a mobile grocery shopping application built for customers. It enables users to register an account, log in, view available products along with stock quantities and unit prices, select items to purchase with strict stock validation, and generate a complete transaction summary upon checkout.

## Implemented Features
* Customer Registration & Login: Allows new customers to create an account stored in the SQLite database and authenticate using their registered email and password.
* Product Menu Display: Retrieves and displays all available products from the database, including product name, available quantity (stock), and unit price.
* Item Selection & Stock Validation: Enables customers to enter purchase quantities while preventing checkout if the requested quantity exceeds the available stock (e.g., blocking a purchase of 10 Oranges when only 5 are available).
* Checkout & Transaction Summary: Deducts purchased quantities from the SQLite database and generates a transaction summary displaying the list of purchased products, each item's subtotal price, and the grand total price.

## Tech Stack & Architecture
* Programming Language: Java
* UI Layout: XML (`LinearLayout`, `RecyclerView`)
* Database: SQLite (`SQLiteOpenHelper`)
* Project Structure:
  * `LoginActivity.java` – Customer login and authentication screen
  * `RegisterActivity.java` – New customer registration screen
  * `ProductMenuActivity.java` – Product catalog display, quantity input, and stock validation
  * `TransactionSummaryActivity.java` – Checkout summary with item subtotals and total price
  * `ProductAdapter.java` – RecyclerView adapter for binding product items
  * `DatabaseHelper.java` – SQLite database creation, seeding, and CRUD operations
  * `Product.java` – Product data model

## How to Run
1. Clone or download this repository.
2. Open the project in **Android Studio**.
3. Wait for the Gradle build and sync to finish.
4. Run the app on an Android Emulator or physical Android device (Minimum SDK API 24).
