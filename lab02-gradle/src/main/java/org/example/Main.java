package org.example;

import org.example.utils.StringProcessor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.util.Properties;

public final class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    private Main() {
    }

    public static void main(String[] args) throws Exception {
        StringProcessor processor = new StringProcessor();
        String sample = "gradle lab";
        String processed = processor.process(sample);
        log.info("Source string: {}", sample);
        log.info("Processed string (reverse + capitalize): {}", processed);
        printPassport();
    }

    private static void printPassport() throws Exception {
        try (InputStream in = Main.class.getClassLoader().getResourceAsStream("build-passport.properties")) {
            if (in == null) {
                log.warn("build-passport.properties not found. Run: gradlew build");
                return;
            }
            Properties props = new Properties();
            props.load(in);
            log.info("Build passport: user={}, project={}, java={}, commit={}, time={}",
                    props.getProperty("build.user"),
                    props.getProperty("build.project"),
                    props.getProperty("build.java.version"),
                    props.getProperty("build.git.commit"),
                    props.getProperty("build.timestamp"));
        }
    }
}
