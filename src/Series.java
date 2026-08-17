import java.util.ArrayList;
import java.util.Scanner;

public class Series {

    private final ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    // Capture a new series
    public void CaptureSeries() {

        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("*********************");

        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        String age;

        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();

            if (SeriesAgeRestriction(age)) {
                break;
            }

            System.out.println("You have entered an incorrect series age!!!");
            System.out.println("Please re-enter the series age >>");
        }

        System.out.print("Enter the number of episodes for "
                + name + ": ");
        String episodes = scanner.nextLine();

        SeriesModel newSeries =
                new SeriesModel(id, name, age, episodes);

        seriesList.add(newSeries);

        System.out.println("Series processed successfully!!!");
    }

    // Search for a series
    public SeriesModel SearchSeries(String id) {

        for (SeriesModel series : seriesList) {

            if (series.SeriesId.equals(id)) {
                return series;
            }
        }

        return null;
    }

    // Interactive search
    public void SearchSeries() {

        System.out.print("Enter the series id to search: ");
        String id = scanner.nextLine();

        SeriesModel series = SearchSeries(id);

        if (series != null) {

            System.out.println("--------------------------------");
            System.out.println("SERIES ID: " + series.SeriesId);
            System.out.println("SERIES NAME: " + series.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: "
                    + series.SeriesAge);
            System.out.println("SERIES NUMBER OF EPISODES: "
                    + series.SeriesNumberOfEpisodes);
            System.out.println("--------------------------------");

        } else {

            System.out.println("Series with Series Id: "
                    + id + " was not found!");
        }
    }

    // Update an existing series
    public boolean UpdateSeries(String id, String name,
                                String age, String episodes) {

        SeriesModel series = SearchSeries(id);

        if (series == null) {
            return false;
        }

        if (!SeriesAgeRestriction(age)) {
            return false;
        }

        series.SeriesName = name;
        series.SeriesAge = age;
        series.SeriesNumberOfEpisodes = episodes;

        return true;
    }

    // Interactive update
    public void UpdateSeries() {

        System.out.print("Enter the series id to update: ");
        String id = scanner.nextLine();

        SeriesModel series = SearchSeries(id);

        if (series == null) {
            System.out.println("Series with Series Id: "
                    + id + " was not found!");
            return;
        }

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        String age;

        while (true) {
            System.out.print("Enter the age restriction: ");
            age = scanner.nextLine();

            if (SeriesAgeRestriction(age)) {
                break;
            }

            System.out.println("You have entered an incorrect series age!!!");
            System.out.println("Please re-enter the series age >>");
        }

        System.out.print("Enter the number of episodes: ");
        String episodes = scanner.nextLine();

        series.SeriesName = name;
        series.SeriesAge = age;
        series.SeriesNumberOfEpisodes = episodes;

        System.out.println("Series updated successfully!");
    }

    // Delete a series
    public boolean DeleteSeries(String id) {

        SeriesModel series = SearchSeries(id);

        if (series == null) {
            return false;
        }

        seriesList.remove(series);
        return true;
    }

    // Interactive delete
    public void DeleteSeries() {

        System.out.print("Enter the series id to delete: ");
        String id = scanner.nextLine();

        SeriesModel series = SearchSeries(id);

        if (series == null) {
            System.out.println("Series with Series Id: "
                    + id + " was not found!");
            return;
        }

        System.out.print("Are you sure you want to delete Series "
                + id + " from the system? Yes (y) to delete: ");

        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("y")) {

            seriesList.remove(series);

            System.out.println("Series with Series Id: "
                    + id + " WAS deleted!");
        } else {

            System.out.println("Delete cancelled.");
        }
    }

    // Validate age restriction
    public boolean SeriesAgeRestriction(String age) {

        try {

            int ageRestriction = Integer.parseInt(age);

            return ageRestriction >= 2 && ageRestriction <= 18;

        } catch (NumberFormatException e) {

            return false;
        }
    }

    // Generate report
    public void SeriesReport() {

        if (seriesList.isEmpty()) {
            System.out.println("No series have been captured.");
            return;
        }

        for (int i = 0; i < seriesList.size(); i++) {

            SeriesModel series = seriesList.get(i);

            System.out.println("\nSeries " + (i + 1));
            System.out.println("--------------------------------");
            System.out.println("SERIES ID: "
                    + series.SeriesId);
            System.out.println("SERIES NAME: "
                    + series.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: "
                    + series.SeriesAge);
            System.out.println("NUMBER OF EPISODES: "
                    + series.SeriesNumberOfEpisodes);
            System.out.println("--------------------------------");
        }
    }

    // Exit application
    public void ExitSeriesApplication() {

        System.out.println("Exiting application...");
        scanner.close();
        System.exit(0);
    }
        public void addSeriesForTesting(String id,
                String name,
                String age,
                String episodes) {

            SeriesModel series =
                    new SeriesModel(id, name, age, episodes);

            seriesList.add(series);
        }
    }

