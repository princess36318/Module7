package homework7.Command;

public class ThermostatDecreaseCommand implements ICommand {
    private Thermostat thermostat;
    private int delta;
    private int prevTemp;

    public ThermostatDecreaseCommand(Thermostat thermostat, int delta) {
        this.thermostat = thermostat;
        this.delta = delta;
    }

    @Override
    public void execute() {
        prevTemp = thermostat.getTemperature();
        thermostat.decrease(delta);
    }

    @Override
    public void undo() {
        thermostat.setTemperature(prevTemp);
    }

    @Override
    public String getName() {
        return "ThermostatDecrease(" + delta + ")";
    }
}
