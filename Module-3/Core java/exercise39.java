import java.lang.reflect.*;
public class exercise39 {
    static class EventService {
        private String portalName = "Community Portal";

        public String getEventName(int id) {
            return "Event #" + id;
        }

        public void printWelcome(String name) {
            System.out.println("Welcome to " + portalName + ", " + name + "!");
        }

        private int calculateFee(int seats) {
            return seats * 50;
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== Java Reflection Demo ===\n");
        Class<?> clazz = Class.forName("ReflectionDemo$EventService");
        System.out.println("Class name: " + clazz.getName());
        System.out.println("Simple name: " + clazz.getSimpleName());
        System.out.println("\nDeclared Methods:");
        for (Method m : clazz.getDeclaredMethods()) {
            System.out.println("  " + m.getReturnType().getSimpleName()
                + " " + m.getName() + "(" + getParamTypes(m) + ")");
        }
        System.out.println("\nDeclared Fields:");
        for (Field f : clazz.getDeclaredFields()) {
            System.out.println("  " + f.getType().getSimpleName() + " " + f.getName());
        }
        Object instance = clazz.getDeclaredConstructor().newInstance();

        Method getEvent = clazz.getMethod("getEventName", int.class);
        Object result = getEvent.invoke(instance, 42);
        System.out.println("\nInvoked getEventName(42): " + result);

        Method printWelcome = clazz.getMethod("printWelcome", String.class);
        printWelcome.invoke(instance, "Alice");
        Method privateFee = clazz.getDeclaredMethod("calculateFee", int.class);
        privateFee.setAccessible(true);
        Object fee = privateFee.invoke(instance, 10);
        System.out.println("\nPrivate calculateFee(10): " + fee);
    }

    static String getParamTypes(Method m) {
        StringBuilder sb = new StringBuilder();
        for (Class<?> c : m.getParameterTypes()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(c.getSimpleName());
        }
        return sb.toString();
    }
}
