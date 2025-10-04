import java.util.logging.Logger;
import java.util.logging.Level;

public class ServerLogger {
    public static final Logger logger = Logger.getLogger("MyHttpServer");

    public static void info(String message) {
        logger.log(Level.INFO, message);
    }

    public static void warn(String message) {
        logger.log(Level.WARNING, message);
    }

    public static void error(String message) {
        logger.log(Level.SEVERE, message);
    }
}
