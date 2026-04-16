package edu.stonybrook.cs.bmidb.biggeocoding;

public class WeightedScore {
    public WeightedScore() {
    }

    public static double probability(double[] xs) {
        double score = (double)0.0F;
        int num = 0;
        if (xs[5] == (double)2.0F) {
            ++num;
        }

        if (xs[6] == (double)2.0F) {
            ++num;
        }

        if (xs[7] == (double)0.0F) {
            ++num;
        }

        if (num >= 2) {
            score += 0.3;
        } else if (num == 1) {
            score += 0.15;
        }

        if (xs[0] == (double)1.0F && xs[1] < (double)5.0F) {
            score += 0.175;
        }

        score += Math.max((double)1.0F - xs[3], (double)0.0F) * 0.7 * (double)0.75F * 0.7 / 0.92 + xs[2] * 0.7 * (double)0.75F * 0.11 / 0.92 + xs[4] * 0.7 * (double)0.75F * 0.11 / 0.92;
        return score;
    }
}
