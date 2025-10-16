package homework7.Command;

public class Thermostat {
    private int temperature;

    public Thermostat(int initialTemp) {
        this.temperature = initialTemp;
        System.out.println("Thermostat initial temperature: " + temperature);
    }

    public void increase(int delta) {
        temperature += delta;
        System.out.println("Thermostat increased to " + temperature + "°C");
    }

    public void decrease(int delta) {
        temperature -= delta;
        System.out.println("Thermostat decreased to " + temperature + "°C");
    }

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temp) {
        this.temperature = temp;
        System.out.println("Thermostat set to " + temp + "°C");
    }
}
