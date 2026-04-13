# Project Overview
This project implements a Genetic Algorithm in java to solve a variation of knapsack problem.
end goal is to maximize the total value of items with active consideration of weight which cannot exced more than 10.
Ai has been used while generating javadocs, writing readme and also in some part of codes.

## How it works

### Initialization
- 10 chromosomes are created
- all of them are marked included or not randomly

### Fitness function
- if the total weight is more than 10 then the fitness is automatically 0
- otherwise it is the total value of included items

### Evolution
1. Copy current population
2. until size is 20 , crossover is performed
3. Mutate 10% of chromosomes
4. Sort by fitness
5. Keep top 10

## File Structure

- GeneticAlgorithm.java
- Chromosome.java
- Item.java
- items.txt
- README.md

## How to Compile and Run

Compile:

```bash
javac *.java
```

Run:

```bash
java GeneticAlgorithm
```

Make sure items.txt is in the same folder.