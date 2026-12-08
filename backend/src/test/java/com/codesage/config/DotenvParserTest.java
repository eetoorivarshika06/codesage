package com.codesage.config;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DotenvParserTest {

    @Test
    void parsesKeysCommentsQuotesAndExport() {
        String content = """
                # database
                DB_URL=jdbc:postgresql://localhost/neondb?sslmode=require
                export DB_USERNAME=neondb_owner
                DB_PASSWORD="p@ss word"
                GEMINI_API_KEY='abc'
                
                EMPTY=
                """;

        Map<String, String> values = DotenvParser.parse(content);

        assertEquals("jdbc:postgresql://localhost/neondb?sslmode=require", values.get("DB_URL"));
        assertEquals("neondb_owner", values.get("DB_USERNAME"));
        assertEquals("p@ss word", values.get("DB_PASSWORD"));
        assertEquals("abc", values.get("GEMINI_API_KEY"));
        assertEquals("", values.get("EMPTY"));
        assertTrue(values.containsKey("EMPTY"));
    }

    @Test
    void keepsHashInsideAValue() {
        Map<String, String> values = DotenvParser.parse("DB_PASSWORD=abc#def");
        assertEquals("abc#def", values.get("DB_PASSWORD"));
    }
}
