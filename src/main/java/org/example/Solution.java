package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * @param queens any required fields and methods
 */
public record Solution(List<Integer> queens) {
    public Solution(int dimension) {
        // default constructor
        this(new ArrayList<>());
        for (int i = 0; i < dimension; i++) {
            queens.add(i);
        }
    }

    public void randomizeRoute(Random random) {
        Collections.shuffle(queens, random);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Integer q : queens) {
            sb.append(q).append(" ");
        }
        return sb.toString().trim();
    }
}
