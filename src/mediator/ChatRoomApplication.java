package mediator;

import java.util.ArrayList;
import java.util.List;
import java.util.Date; // For adding timestamps to messages

// 1. Mediator Interface
// Defines the interface for communication between Colleague objects.
interface ChatRoomMediator {
    void sendMessage(String message, User user);
    void addUser(User user);
}

// 2. Concrete Mediator
// Implements the mediator interface and manages communication between User objects.
class ChatRoom implements ChatRoomMediator {
    private List<User> users;

    public ChatRoom() {
        this.users = new ArrayList<>();
    }

    @Override
    public void addUser(User user) {
        users.add(user);
        System.out.println(new Date().toString() + " [" + user.getName() + "] joined the chat room.");
    }

    @Override
    public void sendMessage(String message, User sender) {
        System.out.println(new Date().toString() + " [" + sender.getName() + "] sends: " + message);
        for (User user : users) {
            // Do not send the message back to the sender
            if (user != sender) {
                user.receiveMessage(message);
            }
        }
    }
}

// 3. Colleague Abstract Class/Interface
// Defines a common interface for all User (Colleague) objects that interact via the mediator.
abstract class User {
    protected String name;
    protected ChatRoomMediator chatMediator;

    public User(String name, ChatRoomMediator chatMediator) {
        this.name = name;
        this.chatMediator = chatMediator;
    }

    public String getName() {
        return name;
    }

    // Method to send a message through the mediator
    public void send(String message) {
        chatMediator.sendMessage(message, this);
    }

    // Abstract method to receive a message from the mediator
    public abstract void receiveMessage(String message);
}

// 4. Concrete Colleague
// Implements the Colleague interface and communicates through the mediator.
class ChatUser extends User {
    public ChatUser(String name, ChatRoomMediator chatMediator) {
        super(name, chatMediator);
    }

    @Override
    public void receiveMessage(String message) {
        System.out.println(new Date().toString() + " [" + this.name + "] receives: " + message);
    }
}

// Client Code
public class ChatRoomApplication {
    public static void main(String[] args) {
        // Create the concrete mediator
        ChatRoomMediator chatRoom = new ChatRoom();

        // Create concrete colleague (User) objects and associate them with the mediator
        User user1 = new ChatUser("Alice", chatRoom);
        User user2 = new ChatUser("Bob", chatRoom);
        User user3 = new ChatUser("Charlie", chatRoom);

        // Add users to the chat room
        chatRoom.addUser(user1);
        chatRoom.addUser(user2);
        chatRoom.addUser(user3);

        System.out.println("\n--- Starting Chat ---\n");

        // Users send messages through the mediator
        user1.send("Hi everyone!");
        user2.send("Hey Alice! How are you?");
        user3.send("Hello Bob and Alice!");
        user1.send("I'm doing great, thanks!");
    }
}