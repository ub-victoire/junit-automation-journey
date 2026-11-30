package com.example.journey;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SetupVerificationTest {
    @Test
    void javaVersionIsLeast17(){
        assertTrue(Runtime.version().feature()>=17,
                "Junit 6 requires Java 17 or newer");
    }
}