import java.util.ArrayList;
import java.util.Collections;

public class SongDemo {
    public static void main(String[] args) {
        ArrayList<Song> songs=new ArrayList<>();


        songs.add(new Song("Shape Of You", "Ed Sheeran", 100, 10.30));
        songs.add(new Song("Believer", "Imagine Dragons", 750, 9.30));
        songs.add(new Song("Blinding Lights", "Weeknd", 30, 12.30));
        songs.add(new Song("Skyfall", "Adele", 90, 15.10));

        CustomOperation co=rating->rating + 2;

        for (Song s: songs){
            s.setRating(co.applycustom(s.getRating()));
        }

        System.out.println("Updated Ratings");
        for (Song s : songs) {
            System.out.println(s);
        }

        ConditionChecker cc=s->s.getDuration() >80;
        System.out.println("songs longer than 80");
        for (Song s: songs){
            if(cc.checkcondition(s)){
                System.out.println(s);
            }
        }

        System.out.println("\n-----Sorted By Rating-----");
        Collections.sort(songs,(s1, s2)->Double.compare(s1.getRating(),s2.getRating()));
        for (Song s : songs) {
            System.out.println(s);
        }

        System.out.println("\n-----Sorted By Title-----");
        Collections.sort(songs,(s1,s2)->s1.getTitle().compareTo(s2.getTitle()));

        for (Song s : songs) {
            System.out.println(s);
        }


    }
}
