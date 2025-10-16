package homework7.Command;

public class ThermostatIncreaseCommand implements ICommand {
    private Thermostat thermostat;
    private int delta;
    private int prevTemp;

    public ThermostatIncreaseCommand(Thermostat thermostat, int delta) {
        this.thermostat = thermostat;
        this.delta = delta;
    }

    @Override
    public void execute() {
        prevTemp = thermostat.getTemperature();
        thermostat.increase(delta);
    }

    @Override
    public void undo() {
        thermostat.setTemperature(prevTemp);
    }

    @Override
    public String getName() {
        return "ThermostatIncrease(" + delta + ")";
    }
}

