package org.example;

import org.uncommons.watchmaker.framework.operators.AbstractCrossover;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Crossover extends AbstractCrossover<Solution> {
    protected Crossover() {
        super(1);
    }

    protected List<Solution> mate(Solution p1, Solution p2, int i, Random random) {
        ArrayList<Solution> children = new ArrayList<>();
        List<Integer> p1Genes = p1.queens();
        List<Integer> p2Genes = p2.queens();
        List<Integer> childGenes = new ArrayList<>(p1Genes);
        int length = p1Genes.size();
        int a = random.nextInt(length);
        int b = random.nextInt(length - a) + a;
        int currentIndex = (b + 1) % length;
        for (int j = 0; j < length; j++) {
            int p2Gene = p2Genes.get((b + 1 + j) % length);
            if (!childGenes.subList(a, b + 1).contains(p2Gene)) {
                childGenes.set(currentIndex, p2Gene);
                currentIndex = (currentIndex + 1) % length;
            }
        }
        Solution child1 = new Solution(childGenes);
        children.add(child1);
        return children;
    }
}
