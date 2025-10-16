package lab7.Command;

public class AirConditioner {
    private boolean ecoMode = false;

    public void on() {
        System.out.println("Кондиционер включен");
    }

    public void off() {
        System.out.println("Кондиционер выключен");
    }

    public void ecoModeOn() {
        ecoMode = true;
        System.out.println("Кондиционер в режиме энергосбережения");
    }
}
