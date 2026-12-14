import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.*;

record NetflixTitle(
        String name,
        String genre,
        double rating,
        boolean alreadyWatched,
        int runTimeInMins
){}

public class NetflixRecommendation {
    public static void main(String[] args) {
        List<NetflixTitle> catalog = List.of(new NetflixTitle("Inception", "Action", 4.6,false, 148),
                                             new NetflixTitle("Interstellar", "Sci-Fi", 4.9, false, 169),
                                             new NetflixTitle("Dark","Sci-Fi", 4.7, true, 60));

        Set<String> movieNightGenres = Set.of("Action","Sci-Fi");

        //recommended

        List<String> finalRecommendation = catalog
                .stream()
                .filter(title-> movieNightGenres.contains(title.genre()))
                .filter(title-> !title.alreadyWatched())
                .filter(title-> title.rating()>=4.5)
                .filter(title-> title.runTimeInMins() <=150)
                .sorted(Comparator.comparingDouble(NetflixTitle::rating).reversed())
                .map(title-> title.name() + " | "+ title.rating() + " | "+title.runTimeInMins()+" mins")
                .limit(3)
                .toList();
        System.out.println("Recommendation:"+finalRecommendation);

        //unwatched

        List<NetflixTitle> unwatchedSciFi = catalog
                .stream()
                .filter(title->title.genre().equals("Sci-Fi"))
                .filter(title-> !title.alreadyWatched())
                .toList();
        System.out.println("Unwatched sci-fi movies:"+unwatchedSciFi);

    }

}
