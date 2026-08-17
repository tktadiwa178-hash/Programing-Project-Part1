import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Series series = new Series();
        Scanner scanner = new Scanner(System.in);

        System.out.println("LATEST SERIES - 2025");
        System.out.println("************************");
        System.out.println("Enter (1) to launch menu "
                + "or any other key to exit");

        String launch = scanner.nextLine();

        if (!launch.equals("1")) {
            System.out.println("Application closed.");
            return;
        }

        while (true) {

            System.out.println("\nPlease select one of the "
                    + "following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");

            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    series.CaptureSeries();
                    break;

                case "2":
                    series.SearchSeries();
                    break;

                case "3":
                    series.UpdateSeries();
                    break;

                case "4":
                    series.DeleteSeries();
                    break;

                case "5":
                    series.SeriesReport();
                    break;

                case "6":
                    series.ExitSeriesApplication();
                    break;

                default:
                    System.out.println("Invalid menu option.");
            }

            System.out.println("\nEnter (1) to launch menu "
                    + "or any other key to exit");

            String again = scanner.nextLine();

            if (!again.equals("1")) {
                System.out.println("Application closed.");
                break;
            }
        }

        scanner.close();
    }
}
