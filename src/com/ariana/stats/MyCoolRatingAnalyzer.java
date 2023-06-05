package com.ariana.stats;

import org.stats.RatingAnalyzer;

import java.util.*;

public class MyCoolRatingAnalyzer implements RatingAnalyzer {

    private final int[] ratings;
    private final List<Integer> ratingsList = new ArrayList<>();

    public MyCoolRatingAnalyzer(int[] ratings) throws IllegalArgumentException {
        if (ratings == null || ratings.length == 0) {
            throw new IllegalArgumentException("Invalid size: " + ratings.length +
                    ". The ratings array cannot be null or empty.");
        }
        this.ratings = ratings;
    }

    public void convertRatings() {
        for (int currRating : ratings) {
            ratingsList.add(currRating);
        }
    }

    @Override

    public double mean() {
        convertRatings();
        double ratingsMean = 0.0;
        for (Integer currRating : ratingsList) {
            ratingsMean += currRating; // add the ratings together
        }
        ratingsMean = ratingsMean / ratingsList.size(); // divide the total of the ratings and divide by size
        return ratingsMean;
    }

    @Override
    public double median() {
        convertRatings();
        double ratingsMedian = 0;
        Collections.sort(ratingsList);
        if (ratings.length % 2 != 0) { // check if odd
            int x = (ratingsList.size() / 2);
            ratingsMedian = ratingsList.get(x);
        } else {
            int x = (ratingsList.size() / 2) - 1;
            double firstMiddle = ratingsList.get(x);
            double secondMiddle = ratingsList.get(x + 1);

            ratingsMedian = (firstMiddle + secondMiddle) / 2;
        }
        return ratingsMedian;
    }

    @Override
    public int[] mode() {
        convertRatings();
        Set<Integer> ratingsSet = new HashSet<>();
        boolean allFreqOne = true;

        // order the list
        ratingsList.sort(null);

        // if freq always equals 1
        for (Integer index : ratingsList) {
            if (Collections.frequency(ratingsList, index) == 1) {
                ratingsSet.add(index);
            } else {
                ratingsSet.removeAll(ratingsSet);
                allFreqOne = false;
                break;
            }
        }

        // if freq equals 2 or more
        if (!allFreqOne && ratingsList.size() >= 2) {
            for (Integer currIndex : ratingsList) {
                if (Collections.frequency(ratingsList, currIndex) > 1) {
                    ratingsSet.add(currIndex);
                }
            }

        }

        // convert the list back to an int[] array
        Integer[] array = ratingsSet.toArray(new Integer[0]);
        int[] result = Arrays.stream(array).mapToInt(Integer::intValue).toArray();
        return result;
    }

}
