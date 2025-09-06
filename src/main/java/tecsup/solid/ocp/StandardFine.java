package tecsup.solid.ocp;


public class StandardFine implements FineCalculator {

  @Override
  public int calculate(int delayDays) {
    return delayDays * 10;
  }

}
