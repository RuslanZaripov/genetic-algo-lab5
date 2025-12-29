package org.example;

import org.uncommons.watchmaker.framework.EvolutionaryOperator;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Mutation implements EvolutionaryOperator<Solution> {
    public List<Solution> apply(List<Solution> population, Random random) {
        List<Solution> mutatedPopulation = new ArrayList<>(population.size());
        // implement swap mutation
        for (Solution solution : population) {
            List<Integer> genes = new ArrayList<>(solution.queens());
            int length = genes.size();
            // randomly choose two positions a and b
            int a = random.nextInt(length);
            int b = random.nextInt(length);
            // check that a and b are different
            while (a == b) {
                b = random.nextInt(length);
            }
            // swap genes at positions a and b
            int temp = genes.get(a);
            genes.set(a, genes.get(b));
            genes.set(b, temp);

            mutatedPopulation.add(new Solution(genes));
        }
        return mutatedPopulation;
    }
}
