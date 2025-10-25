package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        originalOut = System.out;
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void main_printsExpectedOutput() throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream testOut = new PrintStream(baos, true, StandardCharsets.UTF_8.name());
        System.setOut(testOut);

        Main.main(new String[0]);

        testOut.flush();
        String output = baos.toString(StandardCharsets.UTF_8.name());

        StringBuilder expected = new StringBuilder();
        expected.append("Hello and welcome!");
        for (int i = 1; i <= 5; i++) {
            expected.append("i = ").append(i).append(System.lineSeparator());
        }

        assertEquals(expected.toString(), output);
    }
}
