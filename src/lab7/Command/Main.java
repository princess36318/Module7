package lab7.Command;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Устройства
        Light light = new Light();
        Television tv = new Television();
        AirConditioner ac = new AirConditioner();

        // Команды
        ICommand lightOn = new LightOnCommand(light);
        ICommand lightOff = new LightOffCommand(light);
        ICommand tvOn = new TVOnCommand(tv);
        ICommand tvOff = new TVOffCommand(tv);
        ICommand acOn = new ACOnCommand(ac);
        ICommand eco = new ACEcoCommand(ac);

        // Пульт
        RemoteControl remote = new RemoteControl();

        System.out.println("=== Управление светом ===");
        remote.setCommand(lightOn);
        remote.pressButton();
        remote.pressUndo();

        System.out.println("\n=== Управление телевизором ===");
        remote.setCommand(tvOn);
        remote.pressButton();
        remote.setCommand(tvOff);
        remote.pressButton();

        System.out.println("\n=== Управление кондиционером ===");
        remote.setCommand(acOn);
        remote.pressButton();
        remote.setCommand(eco);
        remote.pressButton();
        remote.pressUndo();

        System.out.println("\n=== Макрокоманда (включить всё) ===");
        ICommand allOn = new MacroCommand(Arrays.asList(lightOn, tvOn, acOn));
        remote.setCommand(allOn);
        remote.pressButton();
        remote.pressUndo();
    }
}
