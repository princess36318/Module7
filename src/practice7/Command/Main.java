package practice7.Command;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        RemoteControl remote = new RemoteControl(3);

        Light livingRoomLight = new Light("Гостиная");
        AirConditioner ac = new AirConditioner();
        Television tv = new Television();

        ICommand lightOn = new LightOnCommand(livingRoomLight);
        ICommand lightOff = new LightOffCommand(livingRoomLight);
        ICommand acOn = new ACOnCommand(ac);
        ICommand acOff = new ACOffCommand(ac);
        ICommand tvOn = new TVOnCommand(tv);
        ICommand tvOff = new TVOffCommand(tv);

        remote.setCommand(0, lightOn, lightOff);
        remote.setCommand(1, acOn, acOff);
        remote.setCommand(2, tvOn, tvOff);

        System.out.println("---- Включаем свет ----");
        remote.pressOnButton(0);
        remote.pressUndoButton();

        System.out.println("---- Включаем кондиционер ----");
        remote.pressOnButton(1);
        remote.pressUndoButton();

        System.out.println("---- Включаем ТВ ----");
        remote.pressOnButton(2);
        remote.pressUndoButton();

        System.out.println("---- Макрокоманда: всё включить ----");
        ICommand macroOn = new MacroCommand(Arrays.asList(lightOn, acOn, tvOn));
        macroOn.execute();

        System.out.println("---- Макрокоманда: отменить всё ----");
        macroOn.undo();
    }
}
