package utils;

public final class TestConfig {

    private TestConfig() {
    }

    public static String get(String systemProperty, String envVariable, String defaultValue) {
        String fromSystemProperty = System.getProperty(systemProperty);
        if (fromSystemProperty != null && !fromSystemProperty.trim().isEmpty()) {
            return fromSystemProperty.trim();
        }

        String fromEnv = System.getenv(envVariable);
        if (fromEnv != null && !fromEnv.trim().isEmpty()) {
            return fromEnv.trim();
        }

        return defaultValue;
    }
}
