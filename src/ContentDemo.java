import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class ContentDemo {

    public static void main(String[] args) {
        List<ContentItem> items = new ArrayList<>();

        items.add(new VideoLecture("Intro to Java", 2023, 60, "HD"));
        items.add(new VideoLecture("Advanced OOP", 2022, 90, "4K"));

        items.add(new PodcastEpisode("CS Talk", 2024, 45, "Alice Johnson"));
        items.add(new PodcastEpisode("Dev Stories", 2021, 30, "Bob Smith"));

        int currentYear = Year.now().getValue();

        for (ContentItem item : items) {
            double cost = item.getLicenseCost(currentYear);
            System.out.println(item.toString() + " | licenseCost=" + cost);

            if (item instanceof Downloadable downloadable) {
                downloadable.download();
                System.out.println("Max downloads per day: " +
                        downloadable.getMaxDownloadsPerDay());
            }

            System.out.println("----");
        }
    }
}
