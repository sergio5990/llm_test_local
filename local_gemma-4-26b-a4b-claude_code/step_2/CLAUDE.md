# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Overview
This project contains a Java-based data processing utility (`DataProcessor.java`) that calculates totals for items based on price, quantity, and optional discounts. The current state is a monolithic implementation intended for refactoring into a more modular, robust architecture.

## Development Tasks
The primary goal in this repository is to refactor `DataProcessor.java` according to the requirements in `Task.md`.

### Refactoring Requirements (from Task.md)
- **Split responsibilities**: Break the monolithic `processData` method into logical classes (e.g., calculation engines, data models, processors).
- **Error handling**: Replace `System.out` prints with proper exceptions and logging. Do not swallow exceptions.
- **Documentation**: Add Javadoc for all new classes and public methods (including `@param`, `@return`, and `@throws`).
- **Bug Fixes**: Address potential null pointers, incorrect logic, or naming/style violations.
- **Behavior Preservation**: Ensure external behavior remains consistent for valid inputs.

## Build and Run
Since this is a single-file Java project without a build system (like Maven or Gradle) currently configured:

- **Compile**: `javac DataProcessor.java`
- **Run**: `java DataProcessor`
- **Test**: Currently, testing is performed via the `main` method in `DataProcessor.java`. For refactoring, it is recommended to introduce a proper testing framework like JUnit.
