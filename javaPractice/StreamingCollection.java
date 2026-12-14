import java.util.*;

public class StreamingCollection {
    public static void main(String[] args) {
        //maintain watchlist
        List<String> watchList = new ArrayList<>();
        watchList.add("Stranger Things");
        watchList.add("Dark");
        watchList.add("Naruto");
        watchList.add("Dark");

        String recentlyWatched = watchList.get(0);
        watchList.remove("Dark");
        System.out.println(watchList);

        //game achievements
        Set<String> achievementsStore = new LinkedHashSet<>();
        achievementsStore.add("Defeat Ender Dragon");
        achievementsStore.add("Built first home");
        achievementsStore.add("Defeat Ender Dragon"); //hash -> does not allow
        System.out.println(achievementsStore);

        //profile page

        Map<String, String> profilePreferences = new HashMap<>();
        profilePreferences.put("Agilan", "Anime");
        profilePreferences.put("Rosh", "Comedy");

        System.out.println(profilePreferences);
        System.out.println(profilePreferences.get("Agilan"));
    }
}
