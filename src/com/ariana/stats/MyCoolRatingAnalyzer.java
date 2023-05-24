package com.ariana.stats;

import org.stats.AnalyzerConfigurationException;
import org.stats.RatingAnalyzer;

import java.util.*;

public class MyCoolRatingAnalyzer implements RatingAnalyzer {

    private final Collection<Integer> ratings;

    public MyCoolRatingAnalyzer(Collection<Integer> ratings) throws AnalyzerConfigurationException {
        if (ratings == null || ratings.isEmpty()) {
            throw new AnalyzerConfigurationException("Invalid size: " + ratings.size() +
                    ". The ratings array cannot be null or empty.");
        }
        this.ratings = ratings;
    }

    @Override
    public double mean() {
        double ratingsMean = 0;
        for (Integer currRating : ratings) {
            ratingsMean += currRating; // add the ratings together
        }
        ratingsMean = ratingsMean / ratings.size(); // divide the total of the ratings and divide by size
        return ratingsMean;
    }

    @Override
    public double median() {
        double ratingsMedian = 0;
        List<Integer> ratingsList = new ArrayList<>(ratings);
        Collections.sort(ratingsList);
        if (ratings.size() % 2 != 0) { // check if odd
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
        List<Integer> ratingsList = new ArrayList<>(ratings);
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
            for (int i = 0; i < ratingsList.size(); i++) {
                if (Collections.frequency(ratingsList, i) > 1) {
                    ratingsSet.add(i);
                }
            }

        }

        Integer[] array = ratingsSet.toArray(new Integer[0]);
        int[] result = Arrays.stream(array).mapToInt(Integer::intValue).toArray();
        return result;
    }

}
