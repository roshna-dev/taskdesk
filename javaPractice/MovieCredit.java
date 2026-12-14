import java.util.function.*;
import java.util.*;
class MovieDatabase {
    static String getDirector(String title) {
        return switch (title) {
            case "inception" -> "Nolan";
            case "parasite" -> "Bong Joon ho";
            case "dune" -> "Denis";
            default -> "unknown";
        };
    }
}

    public class MovieCredit {
        public static void main(String[] args) {
            Function<String, String> getDirector = MovieDatabase::getDirector;
            System.out.println("Director :: "+getDirector.apply("inception"));

            List<String> movieTitles = List.of("inception","parasite","dune");
            List<String> creditLine = movieTitles
                    .stream()
                    .map(String::toUpperCase)
                    .map(title->title+ " directed by "+getDirector.apply(title.toLowerCase()))
                    .toList();
            creditLine.forEach(System.out::println);

        }
    }
