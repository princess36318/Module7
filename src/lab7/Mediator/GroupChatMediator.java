package lab7.Mediator;

import java.util.HashMap;
import java.util.Map;

public class GroupChatMediator {
    private Map<String, ChatMediator> chatGroups;

    public GroupChatMediator() {
        chatGroups = new HashMap<>();
    }

    public void createGroup(String groupName) {
        if (!chatGroups.containsKey(groupName)) {
            chatGroups.put(groupName, new ChatMediator());
            System.out.println("Группа '" + groupName + "' создана.");
        }
    }

    public ChatMediator getGroup(String groupName) {
        return chatGroups.get(groupName);
    }
}
