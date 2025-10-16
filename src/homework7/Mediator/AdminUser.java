package homework7.Mediator;

/**
 * Пример нового типа участника — администратор.
 * Пока что отличается только тем, что может отправлять системные уведомления.
 * Расширение не требует изменения ChatRoom.
 */
public class AdminUser extends User {
    public AdminUser(String name) {
        super(name);
    }

    public void sendSystemNotification(String message) {
        // админ отправляет уведомление всем (через посредника)
        System.out.println(getName() + " отправляет системное уведомление: " + message);
        // используем broadcast (в родительском классе require mediator)
        super.send("[СИСТЕМА] " + message);
    }
}
