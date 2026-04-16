# Improved Data Processing Application

This project addresses the critical and non-critical issues identified in the original codebase by implementing better type safety, precision handling, configurability, and maintainability.

## Key Improvements

### 1. Addressed Double Precision Issues with BigDecimal
- Replaced `double` type for monetary values with `BigDecimal` to prevent precision loss and rounding errors
- Added proper rounding using `RoundingMode.HALF_UP` for currency calculations

### 2. Configurable Category Threshold
- Replaced hardcoded magic number `100` with a configurable threshold value in `ImprovedCalculationService`
- Added methods to set and get the category threshold for flexibility

### 3. Improved Type Safety
- Replaced `List<Map<String, Object>>` return types with strongly-typed `List<Item>` 
- Created dedicated `Item` class to encapsulate item data with proper getters/setters
- Used enum for category types instead of string literals

### 4. Enum Implementation for Categories
- Created `Category` enum with `CHEAP` and `EXPENSIVE` values
- Added helper method to get lowercase string representation

### 5. Enhanced Logging (Non-Critical)
- Replaced `System.err` usage with proper Java logging (`java.util.logging.Logger`)
- Improved error handling and reporting

## Files Overview

### New Classes Created:
1. `Item.java` - Strongly-typed data model for items
2. `Category.java` - Enum representing item categories  
3. `ImprovedCalculationService.java` - Enhanced calculation service with BigDecimal support
4. `ImprovedDataProcessorService.java` - Data processing service using new types
5. `ImprovedIOService.java` - Input/output operations with Item objects
6. `ImprovedDataProcessor.java` - Main application class with logging

### Benefits of Changes:
- **Type Safety**: Eliminates runtime errors from incorrect type casting
- **Precision**: Prevents floating-point precision issues with monetary values  
- **Maintainability**: Easier to understand and modify code
- **Flexibility**: Configurable category thresholds for different business rules
- **Performance**: Better handling of large datasets with proper numeric types

## How to Run

```bash
javac *.java
java ImprovedDataProcessor