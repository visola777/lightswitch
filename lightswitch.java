class Light {
  private boolean on = false;
  void turnOn() {
  on = true;
  System.out.println("Light on");
}
void turnoff() {
on = false;
System.out.println("Light off");
  }
}

public class Main {
  public static void main(String[] args)  {
     Light 1 = new Light();
     1.turnOn();
     1.turnOff();
  }
}