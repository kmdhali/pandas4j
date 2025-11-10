package com.kmd.pandas;
import java.util.*;
public final class Column<T> {
    private final String name;
    private final DataType dataType;
    private final List<T> data;
    public Column(String name, DataType dataType) {
        this.name = name;
        this.dataType = dataType;
        this.data = new ArrayList<>();
    }
    public Column(String name, DataType dataType, List<T> values) {
        this.name = name;
        this.dataType = dataType;
        this.data = new ArrayList<>(values);
    }
    public String getName() { return name; }
    public DataType getDataType() { return dataType; }
    public int size() { return data.size(); }
    public T get(int index) { return data.get(index); }
    public void add(T value) { data.add(value); }
    public List<T> asList() { return Collections.unmodifiableList(data); }
}