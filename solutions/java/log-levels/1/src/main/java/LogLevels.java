public class LogLevels {

  public static String message(String logLine) {
    int startOfMessage = logLine.indexOf(':') + 1;
    return logLine.substring(startOfMessage).strip();
  }

  public static String logLevel(String logLine) {
    int indexOfClosingBracket = logLine.indexOf(']');
    return logLine.substring(1, indexOfClosingBracket).toLowerCase();
  }

  public static String reformat(String logLine) {
    String logLevel = logLevel(logLine);
    String message = message(logLine);
    return String.format("%s (%s)", message, logLevel);
  }
}
