package org.example;

import org.uncommons.watchmaker.framework.FitnessEvaluator;

import java.util.List;
import java.util.Objects;

public class FitnessFunction implements FitnessEvaluator<Solution> {

    @Override
    public double getFitness(Solution solution, List<? extends Solution> list) {
        List<Integer> queens = solution.queens();
        int conflicts = 0;

        int n = queens.size();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (Objects.equals(queens.get(i), queens.get(j))) {
                    conflicts++;
                }

                if (Math.abs(i - j) == Math.abs(queens.get(i) - queens.get(j))) {
                    conflicts++;
                }
            }
        }

        return conflicts;
    }

    @Override
    public boolean isNatural() {
        return false;
    }
}
