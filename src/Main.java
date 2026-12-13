import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Vakt v = new Vakt(
                LocalDateTime.of(2026, 12, 13, 14, 0),
                LocalDateTime.of(2026, 12, 13, 21, 30));

        System.out.println(v.timer());
    }
}