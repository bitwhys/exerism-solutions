public class Lasagna {
  private final int expectedCookTime = 40;

  public int expectedMinutesInOven() {
    return expectedCookTime;
  }

  public int remainingMinutesInOven(int timeInOven) {
    return expectedCookTime - timeInOven;
  }

  public int preparationTimeInMinutes(int layers) {
    return layers * 2;
  }

  public int totalTimeInMinutes(int layers, int timeInOven) {
    return (layers * 2) + timeInOven;
  }
}
