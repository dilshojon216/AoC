import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class AdventOfCodeFetcher {

    private static final String SESSION = "53616c7465645f5fac9d761e289fecae515bcd7d9f57db7a90e728493f0e20586a4f5ddcc98bb3ca8ca73c25a13ce7e259fa0b332e3c7de454252795210ef069>"; // Replace with your session token
    private static final String USER_AGENT = "https://github.com/jonathanpaulson/AdventOfCode/blob/master/get_input.py by jonathanpaulson@gmail.com";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get year and day from the user or use defaults
        System.out.print("Enter year (default 2022): ");
        String yearInput = scanner.nextLine();
        int year = yearInput.isEmpty() ? 2022 : Integer.parseInt(yearInput);

        System.out.print("Enter day (default 1): ");
        String dayInput = scanner.nextLine();
        int day = dayInput.isEmpty() ? 1 : Integer.parseInt(dayInput);

        scanner.close();

        try {
            String input = fetchInput(year, day);
            System.out.println("Input data:");
            System.out.println(input);

            // Print the first 10 lines to stderr
            System.err.println("First 10 lines:");
            input.lines().limit(10).forEach(System.err::println);

        } catch (IOException | InterruptedException e) {
            System.err.println("Error fetching input: " + e.getMessage());
        }
    }

    private static String fetchInput(int year, int day) throws IOException, InterruptedException {
        if (SESSION.equals("53616c7465645f5fac9d761e289fecae515bcd7d9f57db7a90e728493f0e20586a4f5ddcc98bb3ca8ca73c25a13ce7e259fa0b332e3c7de454252795210ef069")) {
            throw new IllegalArgumentException("You must fill in the SESSION variable.");
        }

        String url = String.format("https://adventofcode.com/%d/day/%d/input", year, day);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", USER_AGENT)
                .header("Cookie", "session=" + SESSION)
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return response.body();
        } else {
            throw new IOException("Failed to fetch input: " + response.statusCode() + " " + response.body());
        }
    }
}