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
        if(!ratingsList.isEmpty()){
            return; // converted list instead of adding to it
        }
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
        //count how often each rating appears
        Map<Integer, Integer> counts = new HashMap<>();
        for (Integer rating : ratingsList) {
            counts.put(rating,counts.getOrDefault(rating, 0) + 1);
        }

        // the mode is the rating(s) with the highest count
        int maxCount = Collections.max(counts.values());
        List<Integer> modes = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()){
            if (entry.getValue() == maxCount) {
                modes.add(entry.getKey());
            }
        }
        // if multiple numbers result return in ascending order
        Collections.sort(modes);
        return modes.stream().mapToInt(Integer::intValue).toArray();

    }

}
