package com.kmd.pandas;
import java.util.Map;
public record Row(Map<String, Object> values) {
    public Object get(String columnName) { return values.get(columnName); }
    @SuppressWarnings("unchecked")
    public <T> T getAs(String columnName, Class<T> clazz) {
        return (T) values.get(columnName);
    }
    public String toString() { return values.toString(); }
}