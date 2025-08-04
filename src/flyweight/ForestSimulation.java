package flyweight;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;

// 1. Flyweight Interface (or Abstract Class) - Defines the intrinsic state and operations
interface TreeProperties {
    String type();
    String color();
    String texture();
    void draw(int x, int y); // Operation takes extrinsic state (position)
}

// 2. Concrete Flyweight - Implements the Flyweight interface and stores intrinsic state
record ConcreteTreeProperties(String type, String color, String texture) implements TreeProperties {
    ConcreteTreeProperties(String type, String color, String texture) {
        this.type = type;
        this.color = color;
        this.texture = texture;
        System.out.println("Created new TreeProperties object: Type=" + type + ", Color=" + color + ", Texture=" + texture);
    }

    @Override
    public void draw(int x, int y) {
        System.out.println("Drawing a " + color + " " + texture + " " + type + " tree at (" + x + ", " + y + ")");
    }
}

// 3. Flyweight Factory - Manages and reuses Concrete Flyweight objects
class TreeFactory {
    private static final Map<String, TreeProperties> treePropertyCache = new HashMap<>();

    public static TreeProperties getTreeProperties(String type, String color, String texture) {
        // Create a unique key for the combination of intrinsic properties
        String key = type + "_" + color + "_" + texture;

        // If a flyweight for this key already exists, return it
        if (treePropertyCache.containsKey(key)) {
            return treePropertyCache.get(key);
        } else {
            // Otherwise, create a new flyweight, cache it, and return it
            ConcreteTreeProperties newProperties = new ConcreteTreeProperties(type, color, texture);
            treePropertyCache.put(key, newProperties);
            return newProperties;
        }
    }

    public static int getNumberOfUniqueTreeProperties() {
        return treePropertyCache.size();
    }
}

// 4. Context Class (Client-side object) - Holds extrinsic state and a reference to the Flyweight
class Tree {
    private final int x; // Extrinsic state: position
    private final int y; // Extrinsic state: position
    private final TreeProperties properties; // Reference to the intrinsic state (Flyweight)

    public Tree(int x, int y, TreeProperties properties) {
        this.x = x;
        this.y = y;
        this.properties = properties;
    }

    public void render() {
        // The draw method uses both intrinsic (from properties) and extrinsic (x, y) state
        properties.draw(x, y);
    }
}

// 5. Client (Main Application) - Creates and manages Tree objects
public class ForestSimulation {
    public static void main(String[] args) {
        List<Tree> forest = new ArrayList<>();
        Random random = new Random();

        // Scenario: 10,000 Oak trees with the same green color and Rough texture.
        System.out.println("--- Creating 10,000 Oak trees (Green, Rough) ---");
        // Get the shared TreeProperties object once for all 10,000 Oak trees
        TreeProperties commonOakProperties = TreeFactory.getTreeProperties("Oak", "Green", "Rough");
        for (int i = 0; i < 10000; i++) {
            int x = random.nextInt(10000); // Random X position
            int y = random.nextInt(10000); // Random Y position
            forest.add(new Tree(x, y, commonOakProperties));
        }

        // Scenario: 10,000 Pine trees with another common set of properties (yellow color, smooth texture)
        System.out.println("\n--- Creating 10,000 Pine trees (Yellow, Smooth) ---");
        // Get the shared TreeProperties object once for all 10,000 Pine trees
        TreeProperties commonPineProperties = TreeFactory.getTreeProperties("Pine", "Yellow", "Smooth");
        for (int i = 0; i < 10000; i++) {
            int x = random.nextInt(10000); // Random X position
            int y = random.nextInt(10000); // Random Y position
            forest.add(new Tree(x, y, commonPineProperties));
        }

        // Add a few more unique tree types to demonstrate factory caching
        System.out.println("\n--- Adding a few more diverse trees ---");
        forest.add(new Tree(100, 150, TreeFactory.getTreeProperties("Maple", "Red", "Smooth")));
        forest.add(new Tree(200, 250, TreeFactory.getTreeProperties("Oak", "Brown", "Knobby")));
        forest.add(new Tree(300, 350, TreeFactory.getTreeProperties("Birch", "White", "Peeling")));
        forest.add(new Tree(400, 450, TreeFactory.getTreeProperties("Maple", "Red", "Smooth"))); // This will reuse the existing "Maple, Red, Smooth" flyweight

        System.out.println("\n--- Simulation Summary ---");
        System.out.println("Total individual tree objects created: " + forest.size());
        System.out.println("Total unique TreeProperty objects (Flyweights) created: " + TreeFactory.getNumberOfUniqueTreeProperties());

        System.out.println("\n--- Rendering a few random trees from the forest ---");
        // Render a few random trees to show their properties and positions
        for (int i = 0; i < 10; i++) {
            forest.get(random.nextInt(forest.size())).render();
        }
    }
}