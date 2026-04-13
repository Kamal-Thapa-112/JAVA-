public class Item {
   // A label for the item, such as “Jewelry” or “Kindle”
   private final String name;
   // The weight of the item in pounds
   private final double weight;
   // The value of the item rounded to the nearest dollar
   private final int value;
   // Indicates whether the item should be taken or not
   private boolean included;
   // Initializes the Item’s fields to the values that are passed in
   // The included field is initialized to false

   /**
    * Constructs an Item with the specified name, weight, and value.
    * The included field is initialized to false.
    *
    * @param name   the name of the item
    * @param weight the weight of the item in pounds
    * @param value  the value of the item in dollars
    */
   public Item(String name, double weight, int value) {
      this.name = name;
      this.weight = weight;
      this.value = value;
      this.included = false;
   }

   /**
    * Copy constructor.
    * Creates a new Item with the same field values as another item.
    *
    * @param other the item to copy
    */
   public Item(Item other) {
      this.name = other.name;
      this.weight = other.weight;
      this.included = other.included;
      this.value = other.value;

   }

   /**
    * Returns the weight of the item.
    *
    * @return the item's weight in pounds
    */
   public double getWeight() {
      return this.weight;

   }

   /**
    * Returns the value of the item.
    *
    * @return the item's value in dollars
    */
   public int getValue() {
      return this.value;
   }

   /**
    * Returns whether the item is included.
    *
    * @return true if the item is included, false otherwise
    */
   public boolean isIncluded() {
      return this.included;

   }

   /**
    * Sets whether the item is included.
    *
    * @param included true to include the item, false otherwise
    */
   public void setIncluded(boolean included) {
      this.included = included;

   }

   /**
    * Returns a string representation of the item in the form:
    * <name> (<weight> lbs, $<value>)
    *
    * @return a formatted string describing the item
    */
   @Override
   public String toString() {
      return name + " (" + weight + " lbs, $" + value + ")";

   }
}
