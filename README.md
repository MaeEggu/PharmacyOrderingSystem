# PharmacyOrderingSystem

## Description

PharmacyOrderingSystem is a console-based pharmacy ordering program written in Java.
It allows a clerk to manage pharmacy inventory, search for products, add items to a cart, and process checkout.

The program is implemented using **parallel arrays, loops, and string operations** only (no ArrayList, files, or custom classes).

---

## Features

* **List Products** – Displays all items with code, name, price, and stock.
* **Search Product** – Case-insensitive keyword search.
* **Add to Cart** – Add items by product code with quantity validation.
* **View Cart** – Shows cart items and subtotal.
* **Checkout** – Applies discount codes and confirms purchase.
* **Reports & Restock**

  * Low stock report (stock < 5)
  * Restock items by product code.

---

## Discount Codes

* **SENIOR20** – 20% discount
* **PWD15** – 15% discount
* **NONE / blank** – No discount
* Invalid codes prompt the user to try again.

---

## How to Compile and Run (Manually)

Compile:

```id="o7c5l1"
javac PharmacySystem.java
```

Run:

```id="1q0d6z"
java PharmacySystem
```
Otherwise, you can use any Java compiler of your choice. Online or IDE.

---

## Program Design

The system uses **parallel arrays**:

```id="emhbiy"
productCodes[]
productNames[]
prices[]
stock[]
cartQty[]
```

Each index represents one product across all arrays.

---

## Concepts Used

* Loops (`for`, `while`)
* Parallel arrays
* String methods (`toLowerCase()`, `contains()`, `trim()`)
* Input validation
* Formatted output using `printf`

---
