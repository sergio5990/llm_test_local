# Project Context: DataProcessor Java Refactoring

## Directory Overview

This directory contains a Java refactoring exercise. The goal is to take a monolithic "spaghetti code" `DataProcessor.java` and refactor it into a clean, well-structured, multi-class codebase with proper error handling, documentation, and bug fixes.

## Key Files

| File | Description |
|------|-------------|
| `Task.md` | Refactoring requirements: split responsibilities, add error handling, Javadoc, fix bugs, preserve behavior. |
| `DataProcessor.java` | Original monolithic Java class containing all logic in a single `processData` method and a `main` method with sample data. |

## Original Code Analysis

The original `DataProcessor.java` has the following issues:

- **Single responsibility violation**: Calculation, data processing, logging, and I/O are all mixed in one method.
- **Poor error handling**: Uses `System.out.println` to "skip" items instead of proper exception handling.
- **Type safety**: Raw casts using `((Number) item.get("price")).doubleValue()` without null/instance checks.
- **Missing Javadoc**: No documentation for the class or methods.
- **Hardcoded magic numbers**: Threshold `100` for category classification is hardcoded.
- **Resource/style issues**: Generic `Map<String, Object>` used instead of typed DTOs.

## Refactoring Requirements

1. **Split responsibilities** into logical classes (calculations, data processing, I/O).
2. **Error handling** – replace `System.out`/`System.err` with proper exceptions; no swallowed exceptions.
3. **Javadoc** – every new class and public method must have `@param`, `@return`, `@throws`.
4. **Fix bugs** – null pointers, index bounds, resource leaks, logic errors, naming/style.
5. **Preserve behavior** – correct external behavior for valid inputs must remain unchanged.

## Technologies

- **Language**: Java
- **Build**: No build system configured (plain `javac`/`java` expected).

## Building and Running

No build tool is configured. Compile and run manually:

```bash
javac *.java
java DataProcessor
```

## Development Conventions (for refactored code)

- Each class in its own `.java` file.
- Use proper typed classes/DTOs instead of raw `Map<String, Object>` where possible.
- All public methods and classes must have Javadoc.
- Exceptions should be descriptive and not swallowed.
- Maintain backward-compatible output for valid inputs.
