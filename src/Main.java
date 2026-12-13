import java.time.LocalDateTime;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Vakt v = new Vakt(
                LocalDateTime.of(2026, 12, 13, 14, 0),
                LocalDateTime.of(2026, 12, 13, 21, 30));

        System.out.println(v.timer());
        System.out.println(v.lonn(200));
        Vakt natt = new Vakt(
                LocalDateTime.of(2026, 12, 13, 22, 0),
                LocalDateTime.of(2026, 12, 14, 6, 0));

        System.out.println(natt.timer());


        ArrayList<Vakt> vakter = new ArrayList<>();
        vakter.add(v);
        vakter.add(natt);

        double total = 0;

        for (Vakt vakt: vakter){

            total+= vakt.lonn(200);
        }
        System.out.println(total);



    }
}