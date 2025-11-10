package com.kmd.pandas;
import java.util.List;
public record Index(List<Object> labels) {
    public int size() { return labels.size(); }
    public Object get(int i) { return labels.get(i); }
    public static Index range(int n) {
        return new Index(java.util.stream.IntStream.range(0, n)
                .boxed().map(i -> (Object) i).toList());
    }
}