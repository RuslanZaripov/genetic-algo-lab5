package org.example;

import org.uncommons.watchmaker.framework.factories.AbstractCandidateFactory;

import java.util.Random;

public class Factory extends AbstractCandidateFactory<Solution> {

    private final int dimension;

    public Factory(int dimension) {
        this.dimension = dimension;
    }

    public Solution generateRandomCandidate(Random random) {
        Solution solution = new Solution(this.dimension);
        solution.randomizeRoute(random);
        return solution;
    }
}

