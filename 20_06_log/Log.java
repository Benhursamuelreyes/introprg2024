/*
 * En aquesta ocasió desenvoluparem una biblioteca d'utilitats per guardar un registre de l
 * es accions que van succeint al nostre programa.
 */

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Log {
    private static int sequencial = 1;

    public static String printError(String missatge) {
        return escriureLog("ERROR", missatge);
    }

    public static String printWarning(String missatge) {
        return escriureLog("WARNING", missatge);
    }

    public static String printInfo(String missatge) {
        return escriureLog("INFO", missatge);
    }

    public static String printDebug(String missatge) {
        return escriureLog("DEBUG", missatge);
    }

    public static void reset() {
        sequencial = 1;
    }

    private static String escriureLog(String tipus, String missatge) {
        String linia = String.format("[%d] %s: %s", sequencial++, tipus, missatge);
        try (FileWriter fw = new FileWriter("log.txt", true);
             PrintWriter pw = new PrintWriter(fw)) {
            pw.println(linia);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return linia;
    }
}