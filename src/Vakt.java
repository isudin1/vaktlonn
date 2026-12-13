import java.time.LocalDateTime;

public class Vakt {


    private LocalDateTime startTid;
    private LocalDateTime sluttTid;


    public Vakt(LocalDateTime startTid, LocalDateTime sluttTid) {

        this.startTid = startTid;
        this.sluttTid = sluttTid;
    }


}
