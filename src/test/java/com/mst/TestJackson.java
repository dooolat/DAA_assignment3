package com.mst;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.*;

public class TestJackson {
    public static void main(String[] args) throws Exception {
        ObjectMapper om = new ObjectMapper();
        Map<String, Object> test = new HashMap<>();
        test.put("hello", "world");
        test.put("year", 2025);

        String json = om.writeValueAsString(test);
        System.out.println("Serialized: " + json);

        Map read = om.readValue(json, Map.class);
        System.out.println("Deserialized: " + read);
    }
}
