import java.util.HashMap;
import java.util.Map;

public class TreeTypeFactory {
    private static final Map<String, TreeType> cache = new HashMap<>();
    public static TreeType get(String name, String color, String texture) {
        String key = name + "|" + color + "|" + texture;
        if (!cache.containsKey(key)) cache.put(key, new TreeType(name, color, texture));
        return cache.get(key);
    }
    public static int typesCreated() { return cache.size(); }
}
