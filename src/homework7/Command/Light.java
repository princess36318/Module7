package homework7.Command;

public class Light {
    private String location;
    private boolean isOn = false;

    public Light(String location) {
        this.location = location;
    }

    public void on() {
        isOn = true;
        System.out.println("Light [" + location + "] is ON");
    }

    public void off() {
        isOn = false;
        System.out.println("Light [" + location + "] is OFF");
    }

    public boolean isOn() {
        return isOn;
    }
}
