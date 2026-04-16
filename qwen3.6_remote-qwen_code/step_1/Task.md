You are a Java refactoring expert. Refactor the attached "spaghetti code" in `DataProcessor.java` with the following requirements:

1. **Split responsibilities** – break the monolithic method into logical classes (e.g., separate classes for calculations, data processing, I/O, etc.).
2. **Error handling** – replace all `System.out` / `System.err` prints with proper exceptions. Do not swallow exceptions. Use logging if needed.
3. **Javadoc** – add Javadoc for every new class and public method (include `@param`, `@return`, `@throws`).
4. **Fix bugs** – detect and fix potential issues: null pointers, index bounds, resource leaks, incorrect logic, naming/style violations.
5. **Preserve behavior** – keep correct external behavior for valid inputs.

Output format:
- Short analysis of original problems
- Refactored code (each class in a separate block: `// File: Name.java`)
- Brief explanation of key changes and error handling strategy