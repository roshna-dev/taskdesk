import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

record MovieTitle(String name, double rating, int releaseYear){

}

public class MovieSorting {
    public static void main(String args[]){
        List<MovieTitle> titles =new ArrayList<>();
        titles.add(new MovieTitle("Dune", 4.8, 2024));
        titles.add(new MovieTitle("Barbie", 4.6, 2023));
        titles.add(new MovieTitle("Spiderman", 4.9, 2026));

        //sort values based on ratings from critics

        titles.sort(Comparator.comparingDouble(MovieTitle::rating).reversed());
        System.out.println(titles);

        //sort values based on release date

        titles.sort(Comparator.comparingInt(MovieTitle::releaseYear).reversed());
        System.out.println(titles);
    }
}
