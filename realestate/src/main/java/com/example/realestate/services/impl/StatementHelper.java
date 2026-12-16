package com.example.realestate.services.impl;

import org.springframework.stereotype.Component;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class StatementHelper {
    public String insertSQL(String table, Map<String, Object> map) {
        List<String> keys = map.keySet().stream().toList();
        String keyStr = String.join(", ", keys);
        System.out.println(keyStr);

        List<String> values = map.values().stream().map(v -> "'" + v + "'").toList();
        String valueStr = String.join(", ", values);
        System.out.println(valueStr);

        return "INSERT INTO " + table + " (" + keyStr + ") VALUES (" + valueStr + ")";
    }

    public String updateSQL(String table, long id, Map<String, Object> map) {
        List<String> items = map.entrySet().stream().map(e -> e.getKey() + " = '" + e.getValue() + "'").toList();
        String itemStr = String.join(", ", items);

        return "UPDATE " + table + " SET " + itemStr + " WHERE id = " + id;
    }
}
