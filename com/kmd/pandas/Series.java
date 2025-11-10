package com.kmd.pandas;
import java.util.*;
import java.util.function.Function;
import java.util.stream.IntStream;
public final class Series<T> {
    private final String name;
    private final Index index;
    private final List<T> data;
    public Series(String name, List<T> data) {
        this(name, Index.range(data.size()), data);
    }
    public Series(String name, Index index, List<T> data) {
        if (index.size() != data.size()) throw new IllegalArgumentException("Index and data size must match");
        this.name = name; this.index = index; this.data = new ArrayList<>(data);
    }
    public String getName() { return name; }
    public Index getIndex() { return index; }
    public int size() { return data.size(); }
    public T get(int i) { return data.get(i); }
    public List<T> toList() { return List.copyOf(data); }
    public <R> Series<R> map(Function<T, R> mapper) {
        List<R> mapped = data.stream().map(mapper).toList();
        return new Series<>(name, index, mapped);
    }
    public String toString() {
        StringBuilder sb = new StringBuilder("Series(").append(name).append(")\n");
        IntStream.range(0, size()).forEach(i -> sb.append(index.get(i)).append(" -> ").append(data.get(i)).append("\n"));
        return sb.toString();
    }
}