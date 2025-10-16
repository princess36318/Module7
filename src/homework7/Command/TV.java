package homework7.Command;

public class TV {
    private boolean isOn = false;
    private String channel = "1";

    public void on() {
        isOn = true;
        System.out.println("TV is ON, channel " + channel);
    }

    public void off() {
        isOn = false;
        System.out.println("TV is OFF");
    }

    public void setChannel(String ch) {
        channel = ch;
        System.out.println("TV channel set to " + channel);
    }

    public boolean isOn() {
        return isOn;
    }
}
