import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SeriesTest {

    private final Series series = new Series();

    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        assertTrue(series.SeriesAgeRestriction("2"));
        assertTrue(series.SeriesAgeRestriction("10"));
        assertTrue(series.SeriesAgeRestriction("18"));
    }

    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInvalid() {
        assertFalse(series.SeriesAgeRestriction("1"));
        assertFalse(series.SeriesAgeRestriction("19"));
        assertFalse(series.SeriesAgeRestriction("abc"));
    }

    @Test
    public void TestSearchSeries_SeriesFound() throws Exception {
        SeriesModel testSeries =
                new SeriesModel("S001", "Test Series", "16", "10");

        java.lang.reflect.Field field =
                Series.class.getDeclaredField("seriesList");
        field.setAccessible(true);

        java.util.ArrayList<SeriesModel> list =
                (java.util.ArrayList<SeriesModel>) field.get(series);

        list.add(testSeries);

        SeriesModel result = series.SearchSeries("S001");

        assertNotNull(result);
        assertEquals("S001", result.SeriesId);
        assertEquals("Test Series", result.SeriesName);
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        SeriesModel result = series.SearchSeries("999");

        assertNull(result);
    }

    @Test
    public void TestUpdateSeries_SeriesFound() throws Exception {
        SeriesModel testSeries =
                new SeriesModel("S002", "Old Name", "16", "10");

        java.lang.reflect.Field field =
                Series.class.getDeclaredField("seriesList");
        field.setAccessible(true);

        java.util.ArrayList<SeriesModel> list =
                (java.util.ArrayList<SeriesModel>) field.get(series);

        list.add(testSeries);

        boolean result =
                series.UpdateSeries("S002", "New Name", "18", "20");

        assertTrue(result);
        assertEquals("New Name", testSeries.SeriesName);
        assertEquals("18", testSeries.SeriesAge);
        assertEquals("20", testSeries.SeriesNumberOfEpisodes);
    }

    @Test
    public void TestDeleteSeries_SeriesFound() throws Exception {
        SeriesModel testSeries =
                new SeriesModel("S003", "Delete Me", "16", "10");

        java.lang.reflect.Field field =
                Series.class.getDeclaredField("seriesList");
        field.setAccessible(true);

        java.util.ArrayList<SeriesModel> list =
                (java.util.ArrayList<SeriesModel>) field.get(series);

        list.add(testSeries);

        boolean result = series.DeleteSeries("S003");

        assertTrue(result);
        assertNull(series.SearchSeries("S003"));
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        boolean result = series.DeleteSeries("999");

        assertFalse(result);
    }
}
