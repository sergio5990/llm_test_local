/**
 * Enum representing the category of an item based on its total amount.
 */
public enum Category {
    CHEAP,
    EXPENSIVE;
    
    /**
     * Gets the string representation of the category.
     *
     * @return The lowercase name of the enum constant
     */
    public String getValue() {
        return this.name().toLowerCase();
    }
}