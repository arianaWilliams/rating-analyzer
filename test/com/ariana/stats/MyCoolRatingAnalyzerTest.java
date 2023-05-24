package com.ariana.stats;

import junit.framework.TestCase;
import org.junit.Test;
import org.stats.AnalyzerConfigurationException;
import org.stats.RatingAnalyzer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class MyCoolRatingAnalyzerTest extends TestCase {
    private MyCoolRatingAnalyzer analyzer;

    @Test
    public void testMode_shouldReturnMode_whenGivenAnArrayWithMoreThanOneNumberOnlyOnce() {
        analyzer = createAnalyzer(Arrays.asList(3, 5, 4));

        int[] ratingsMode = analyzer.mode();
        int[] tester = {3, 4, 5};
        assertTrue(Arrays.equals(tester, ratingsMode));
    }

    @Test
    public void testMode_shouldReturnMode_whenGivenAnArrayWithOneNum() {
        analyzer = createAnalyzer(Arrays.asList(4));

        int[] ratingsMode = analyzer.mode();
        int[] tester = {4};
        assertTrue(Arrays.equals(tester, ratingsMode));
    }

    @Test
    public void testMode_shouldReturnMode_whenGivenAnArrayWithMoreThanOneRepeatingNum() {
        analyzer = createAnalyzer(Arrays.asList(3, 5, 2, 3, 4, 1, 3, 4, 3));

        int[] ratingsMode = analyzer.mode();
        int[] tester = {3, 4};
        assertTrue(Arrays.equals(tester, ratingsMode));
    }

    @Test
    public void testMedian_shouldReturnMedian_whenGivenAnEvenArray() {
        analyzer = createAnalyzer(Arrays.asList(3, 5, 2, 3, 4, 1, 6, 4));

        double ratingsMedian = analyzer.median();
        assertEquals(3.5, ratingsMedian, .001);
    }

    @Test
    public void testMedian_shouldReturnMedian_whenGivenAnOddArray() {
        analyzer = createAnalyzer(Arrays.asList(3, 5, 2, 3, 4, 1, 3, 4, 3));

        double ratingsMedian = analyzer.median();
        assertEquals(3.0, ratingsMedian, .001);
    }

    @Test
    public void testMean_shouldReturnMean_whenGivenAnArray() {
        analyzer = createAnalyzer(Arrays.asList(3, 5, 2, 3, 4, 1, 3, 4, 3));

        double ratingsMean = analyzer.mean();
        assertEquals(3.1, ratingsMean, 001);
    }

    @Test
    public void testRatingAnalyzerImpl_shouldCreateAnInstanceOfRatingAnalyzer_whenSizeNotEmpty()
            throws AnalyzerConfigurationException {
        try {
            analyzer = createAnalyzer(Arrays.asList(3, 5, 2, 3, 4, 1, 3, 4, 3));

            assertTrue(analyzer instanceof RatingAnalyzer);
        } catch (AnalyzerConfigurationException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testRatingAnalyzerImpl_shouldThrowIllegalArgumentAcceptation_whenSizeIsEmptyOrNull()
            throws AnalyzerConfigurationException {
        try {
            analyzer = createAnalyzer(Arrays.asList());

            fail("Should have thrown AnalyzerConfigurationException");
        } catch (AnalyzerConfigurationException e) {
            assertEquals("Invalid size: 0. The ratings array cannot be null or empty.", e.getMessage());
        }
    }

    private MyCoolRatingAnalyzer createAnalyzer(Collection<Integer> ratings) {
       List<Integer> ratingsList = new ArrayList<>(ratings);
        return new MyCoolRatingAnalyzer(ratingsList);
    }
}