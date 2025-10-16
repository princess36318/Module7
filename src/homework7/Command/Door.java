package homework7.Command;

public class Door {
    private String name;
    private boolean isOpen = false;

    public Door(String name) {
        this.name = name;
    }

    public void open() {
        isOpen = true;
        System.out.println("Door [" + name + "] opened");
    }

    public void close() {
        isOpen = false;
        System.out.println("Door [" + name + "] closed");
    }

    public boolean isOpen() {
        return isOpen;
    }
}
