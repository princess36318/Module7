package homework7.Command;

public class Main {
    public static void main(String[] args) {
        // Receivers
        Light livingRoomLight = new Light("Гостиная");
        Door frontDoor = new Door("Входная дверь");
        Thermostat thermostat = new Thermostat(22);
        TV tv = new TV();

        // Commands
        ICommand lightOn = new LightOnCommand(livingRoomLight);
        ICommand lightOff = new LightOffCommand(livingRoomLight);

        ICommand doorOpen = new DoorOpenCommand(frontDoor);
        ICommand doorClose = new DoorCloseCommand(frontDoor);

        ICommand tempUp5 = new ThermostatIncreaseCommand(thermostat, 5);
        ICommand tempDown2 = new ThermostatDecreaseCommand(thermostat, 2);

        ICommand tvOn = new TVOnCommand(tv);
        ICommand tvOff = new TVOffCommand(tv);

        // Invoker с историей 10 команд
        Invoker remote = new Invoker(10);

        // Выполняем команды
        remote.executeCommand(lightOn);
        remote.executeCommand(doorOpen);
        remote.executeCommand(tempUp5);
        remote.executeCommand(tvOn);

        System.out.println("\n--- Отмена последней команды ---");
        remote.undoLast(); // выключит TV

        System.out.println("\n--- Выполняем ещё команды ---");
        remote.executeCommand(lightOff);
        remote.executeCommand(tempDown2);

        System.out.println("\n--- Отмена двух последних команд ---");
        remote.undo(2); // отменит tempDown2 и lightOff

        System.out.println("\n--- Попытка отменить больше, чем есть ---");
        remote.undo(10); // корректно обработает окончание истории

        System.out.println("\n--- Демонстрация ошибки: отмена без команд ---");
        // очистим историю полностью
        remote.undo(10);

        System.out.println("\n--- Готово ---");
    }
}
