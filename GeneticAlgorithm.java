
//AI has been used in this coursework to generate javadocs, readme and in some parts of codes
import java.util.*;
import java.io.*;
public class GeneticAlgorithm {
 //Used AI in this part for cleaning 
 public static ArrayList<Item> readData(String filename)
 throws FileNotFoundException {
    ArrayList<Item> itms = new ArrayList<>();
    Scanner scnr = new Scanner(new File(filename));
    while (scnr.hasNextLine()) {
        String ln = scnr.nextLine();
         String[] parts = ln.split(", ");

            String name = parts[0];
            double weight = Double.parseDouble(parts[1]);
            int value = Integer.parseInt(parts[2]);

            itms.add(new Item(name, weight, value));
            }

        scnr.close();
        return itms;
    }
 
 // Creates and returns an ArrayList of populationSize Chromosome objects that
 // each contain the items, with their included field randomly set to true / false
 public static ArrayList<Chromosome> initializePopulation(ArrayList<Item> items,
 int populationSize) {
    ArrayList<Chromosome> Populetion = new ArrayList<>();
    for(int i=0;i<populationSize;i++)
    {
        Populetion.add(new Chromosome(items));
    }

    return Populetion;


 }
 
 //runs genetic algorithm
 public static void main(String[] args) throws FileNotFoundException {


    ArrayList<Item> items= readData("items.txt");
    
    ArrayList<Chromosome> Curr_population= initializePopulation(items, 10);
    
    Random rand = new Random();

    for(int gen=0; gen<20; gen++)
    {
        ArrayList<Chromosome> next_gen= new ArrayList<>();

        //copying the current population
        next_gen.addAll(Curr_population);


        //Crossing over
        while (next_gen.size()<20) {
            Chromosome a1= Curr_population.get(rand.nextInt(10));
            Chromosome a2= Curr_population.get(rand.nextInt(10));
            next_gen.add(a1.crossover(a2));
        }

        // step 4 mutating 10% of population
        int mut_count= next_gen.size()/10;
        for(int i = 0 ;i<mut_count;i++)
        {
            int first= rand.nextInt(next_gen.size());
            next_gen.get(first).mutate();
        }
        //Step 5 sorting by fitness
        Collections.sort(next_gen);

        //Step 6 and 7, logic to keep the top 10
        Curr_population.clear();
        for(int i=0;i<10;i++)
        {
            Curr_population.add(next_gen.get(i));
        }
    
    }

    // end result
    Collections.sort(Curr_population);
    System.out.println("Most fittest Chromosome:");  
    System.out.println(Curr_population.get(0));
    System.out.println("Least fittest Chromosome:");
    System.out.println(Curr_population.get(Curr_population.size()-1));
    
 }
}