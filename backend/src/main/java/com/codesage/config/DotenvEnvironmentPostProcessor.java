package com.codesage.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Loads a .env file before Spring resolves {@code ${DB_URL}} and the other
 * placeholders in application.yml. The file is searched from the working
 * directory upward so {@code backend/mvnw} still finds the repo-root .env.
 * <p>
 * The source is added last, so a real environment variable overrides the file.
 */
public class DotenvEnvironmentPostProcessor implements EnvironmentPostProcessor {

    private static final Logger log = LoggerFactory.getLogger(DotenvEnvironmentPostProcessor.class);
    private static final int MAX_PARENTS = 5;

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        Path envFile = findEnvFile(Path.of("").toAbsolutePath());
        if (envFile == null) {
            log.info("No .env file found. Using process environment variables only.");
            return;
        }

        try {
            Map<String, Object> values = new LinkedHashMap<>(DotenvParser.parse(Files.readString(envFile)));
            environment.getPropertySources().addLast(new MapPropertySource("dotenv", values));
            log.info("Loaded {} keys from {}", values.size(), envFile);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not read " + envFile, exception);
        }
    }

    private static Path findEnvFile(Path start) {
        Path directory = start;
        for (int i = 0; i < MAX_PARENTS && directory != null; i++) {
            Path candidate = directory.resolve(".env");
            if (Files.isRegularFile(candidate)) {
                return candidate;
            }
            directory = directory.getParent();
        }
        return null;
    }
}
