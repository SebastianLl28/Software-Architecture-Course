package tecsup.solid.ocp;


public class StudentFine implements FineCalculator {

  @Override
  public int calculate(int delayDays) {
    return delayDays * 5;
  }

}
