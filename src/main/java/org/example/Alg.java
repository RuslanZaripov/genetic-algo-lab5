package org.example;

import org.uncommons.watchmaker.framework.*;
import org.uncommons.watchmaker.framework.operators.EvolutionPipeline;
import org.uncommons.watchmaker.framework.selection.RankSelection;
import org.uncommons.watchmaker.framework.termination.GenerationCount;

import java.util.ArrayList;
import java.util.Random;

public class Alg {
    public static RunResult runAlgorithm(
            int dimension,
            int populationSize,
            int generations,
            long seed,
            boolean verbose
    ) {
        Random random = new Random(seed);

        CandidateFactory<Solution> factory = new Factory(dimension);

        ArrayList<EvolutionaryOperator<Solution>> operators = new ArrayList<>();
        operators.add(new Crossover());
        operators.add(new Mutation());

        EvolutionPipeline<Solution> pipeline = new EvolutionPipeline<>(operators);
        SelectionStrategy<Object> selection = new RankSelection();
        FitnessEvaluator<Solution> evaluator = new FitnessFunction();

        EvolutionEngine<Solution> algorithm =
                new SteadyStateEvolutionEngine<>(
                        factory,
                        pipeline,
                        evaluator,
                        selection,
                        populationSize,
                        false,
                        random
                );

        final double[] bestFitness = {Double.MAX_VALUE};
        final int[] bestIteration = {-1};

        algorithm.addEvolutionObserver(populationData -> {
            double f = populationData.getBestCandidateFitness();
            int gen = populationData.getGenerationNumber();

            if (f < bestFitness[0]) {
                bestFitness[0] = f;
                bestIteration[0] = gen;
            }

            if (verbose) {
                System.out.println("Gen " + gen + " best = " + f);
            }
        });

        TerminationCondition terminate = new GenerationCount(generations);

        long start = System.nanoTime();
        algorithm.evolve(populationSize, 1, terminate);
        long end = System.nanoTime();

        double timeSeconds = (end - start) / 1e9;

        return new RunResult(timeSeconds, bestFitness[0], bestIteration[0]);
    }


    static void main(String[] args) {
        int dimension = 128;
        int populationSize = 100;
        int generations = 20_000;
        int runs = 10;

        runAlgorithm(dimension, populationSize, generations, 0L, false);

        double sumTime = 0.0;
        double sumFitness = 0.0;
        double sumIteration = 0.0;

        for (int i = 0; i < runs; i++) {
            RunResult r = runAlgorithm(
                    dimension,
                    populationSize,
                    generations,
                    1000L + i,
                    false
            );

            System.out.printf(
                    "Run %d → time=%.3fs, bestFitness=%.6f, bestIter=%d%n",
                    i + 1, r.timeSeconds(), r.bestFitness(), r.bestIteration()
            );

            sumTime += r.timeSeconds();
            sumFitness += r.bestFitness();
            sumIteration += r.bestIteration();
        }

        System.out.println("\n=== AVERAGES ===");
        System.out.printf("Avg time: %.3f s%n", sumTime / runs);
        System.out.printf("Avg best fitness: %.6f%n", sumFitness / runs);
        System.out.printf("Avg best iteration: %.1f%n", sumIteration / runs);

    }
}
