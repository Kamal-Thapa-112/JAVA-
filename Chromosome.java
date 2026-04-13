import java.util.*;

public class Chromosome extends ArrayList<Item> implements Comparable<Chromosome> {
   // Used for random number generation
   private static Random rng = new Random();

   /**
    * Constructs an empty Chromosome.
    */
   public Chromosome() {
   }

   /**
    * Constructs a Chromosome by copying the given list of items.
    * Each copied item is randomly marked as included or not included.
    *
    * @param items the list of items to copy into this chromosome
    */
   public Chromosome(ArrayList<Item> items) {
      for (Item item : items) {
         Item copy = new Item(item);
         copy.setIncluded(rng.nextBoolean());
         this.add(copy);
      }
   }

   /**
    * Performs crossover between this chromosome and another chromosome.
    * For each item index, randomly selects the corresponding item
    * from one of the two parents and adds a copy to the child.
    *
    * @param other the other parent chromosome
    * @return a new child Chromosome created from both parents
    */
   public Chromosome crossover(Chromosome other) {
      Chromosome chld = new Chromosome();
      for (int i = 0; i < this.size(); i++) {
         Item src;
         int rd = rng.nextInt(10) + 1;
         if (rd <= 5) {
            src = this.get(i);
         } else {
            src = other.get(i);
         }
         Item copied = new Item(src);
         copied.setIncluded(src.isIncluded());
         chld.add(copied);

      }
      return chld;

   }

   /**
    * Performs mutation on this chromosome.
    * Each item's included field has a 10% chance of being flipped.
    */
   public void mutate() {
      for (Item item : this) {
         int random_n = rng.nextInt(10) + 1;

         if (random_n == 1) {
            item.setIncluded(!item.isIncluded());
         }
      }
   }

   /**
    * Calculates and returns the fitness of this chromosome.
    * If the total weight of included items exceeds 10,
    * the fitness is 0. Otherwise, fitness equals the total value
    * of included items.
    *
    * @return the fitness value of this chromosome
    */
   public int getFitness() {
      double total_weight = 0;
      int total_val = 0;
      for (Item item : this) {
         if (item.isIncluded()) {
            total_weight = total_weight + item.getWeight();
            total_val = total_val + item.getValue();
         }
      }
      if (total_weight > 10) {
         return 0;

      }
      return total_val;

   }

   /**
    * Compares this chromosome to another based on fitness.
    *
    * @param other the chromosome to compare against
    * @return -1 if this chromosome has greater fitness,
    *         1 if it has lower fitness,
    *         0 if both have equal fitness
    */
   @Override
   public int compareTo(Chromosome other) {
      if (this.getFitness() > other.getFitness()) {
         return -1;
      } else if (this.getFitness() < other.getFitness()) {
         return 1;
      }
      return 0;
   }

   /**
    * Returns a string representation of this chromosome.
    * Displays all included items followed by the fitness value.
    *
    * @return a formatted string containing included items and fitness
    */
   public String toString() {
      String rslt = "";
      for (Item item : this) {
         if (item.isIncluded()) {
            rslt += item.toString() + "\n"; // used AI here

         }
      }
      // used AI here
      rslt += "Fitness: " + getFitness();
      return rslt;
   }
}