package system;

public class EnvironementVariable {

    public static void main(String[] args) {
        String env = "JAVA_HOME";
        String value = System.getenv(env);
        if (value != null) {
            System.out.format("%s=%s%n", env, value);
        } else {
            System.out.format("%s is not assigned.%n", env);
        }
    }

}
