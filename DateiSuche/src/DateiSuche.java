import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.Scanner;

public class DateiSuche {
    private static final Logger logger = Logger.getLogger(DateiSuche.class.getName());
    public static final String GREEN = "\u001B[32m";
    public static final String RESET = "\u001B[0m";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Datei Name eingeben:");
        String dateiName = input.nextLine();
        System.out.println("Basisverzeichnis eingeben:");
        String basisVerzeichnis = input.nextLine();

        //Zeit messen
        long start = System.currentTimeMillis();
        search(dateiName, basisVerzeichnis);
        long end = System.currentTimeMillis();
        long duration = end - start;
        logger.info("Das dauerte: " + duration + "ms");
    }

    public static void search(String dateiName, String basisVerzeichnis) {
        File basisverzeichnisFile = new File(basisVerzeichnis);
        File[] allFiles = basisverzeichnisFile.listFiles();
        List<SuchThread> threads = new ArrayList<>();
        if (allFiles == null) {
            logger.warning("Verzeichnis nicht gefunden oder Zugriff verweigert: " + basisVerzeichnis);
            return;
        }

        for (File file : allFiles) {
            logger.info(file.getAbsolutePath());
            if (file.isDirectory()) {
                SuchThread t = new SuchThread(dateiName, file.getAbsolutePath());
                t.start();
                threads.add(t);

            } else if (file.getName().equals(dateiName)) {
                logger.info(GREEN + file.getAbsolutePath() + " ================> FILE EXISTIERT" + RESET);
                break;
            }
        }
    }
}
