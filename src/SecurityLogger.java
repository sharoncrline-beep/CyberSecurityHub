import java.util.ArrayList;
import java.util.List;

public class SecurityLogger {

    private static SecurityLogger instance;
    private List<String> logList;

    // [UAS] - Bukti Pemahaman
    private SecurityLogger() {
        logList = new ArrayList<>();
    }

    public static synchronized SecurityLogger getInstance() {
        if (instance == null) {
            instance = new SecurityLogger();
        }
        return instance;
    
    }
    //! [UAS] - Bukti Pemahaman : Constructor dibuat private agar objek SecurityLogger
    //! hanya bisa dibuat satu kali lewat getInstance(), mencegah banyak instance logger
    public synchronized void catatLog(String aksi) {
        logList.add(aksi);
        System.out.println("SECURITY LOG >> " + aksi);
    }
}