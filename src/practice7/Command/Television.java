package practice7.Command;

public class Television {
    private int channel;

    public void on() {
        System.out.println("Телевизор включен");
    }

    public void off() {
        System.out.println("Телевизор выключен");
    }

    public void setChannel(int channel) {
        this.channel = channel;
        System.out.println("Канал переключен на " + channel);
    }
}
