import java.time.Duration;
import java.time.LocalDateTime;

public class Vakt {


    private LocalDateTime startTid;
    private LocalDateTime sluttTid;


    public Vakt(LocalDateTime startTid, LocalDateTime sluttTid) {

        this.startTid = startTid;
        this.sluttTid = sluttTid;
    }

    public double timer() {


        long minutter = Duration.between(startTid, sluttTid).toMinutes();

        double timer = minutter / 60.0;

        return timer;

    }

    public double lonn(double timelonn){

        double lonn = timelonn* timer();

        return lonn;
    }


}


