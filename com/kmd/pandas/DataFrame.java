package com.kmd.pandas;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
public final class DataFrame {
    private final List<Column<?>> columns;
    private final Index index;
    private DataFrame(List<Column<?>> columns, Index index) {
        if (!columns.isEmpty()) {
            int size = columns.get(0).size();
            boolean allSameSize = columns.stream().allMatch(c -> c.size() == size);
            if (!allSameSize) throw new IllegalArgumentException("All columns must have the same length");
            if (index == null) this.index = Index.range(size);
            else if (index.size() != size) throw new IllegalArgumentException("Index size must match number of rows");
            else this.index = index;
        } else this.index = Index.range(0);
        this.columns = List.copyOf(columns);
    }
    public static DataFrame ofColumns(Column<?>... cols) { return new DataFrame(List.of(cols), null); }
    public static DataFrame ofColumns(List<Column<?>> cols, Index index) { return new DataFrame(cols, index); }
    public int rowCount() { return index.size(); }
    public int columnCount() { return columns.size(); }
    public List<String> columns() { return columns.stream().map(Column::getName).toList(); }
    public Index index() { return index; }
    public Optional<Column<?>> getColumn(String name) {
        return columns.stream().filter(c -> c.getName().equals(name)).findFirst();
    }
    public Row getRow(int rowIndex) {
        Map<String, Object> values = new LinkedHashMap<>();
        for (Column<?> c : columns) values.put(c.getName(), c.get(rowIndex));
        return new Row(values);
    }
    public List<Row> rows() {
        return IntStream.range(0, rowCount()).mapToObj(this::getRow).collect(Collectors.toList());
    }
    public DataFrame head(int n) {
        int limit = Math.min(n, rowCount());
        List<Column<?>> newCols = new ArrayList<>();
        for (Column<?> c : columns) {
            List<?> sliced = c.asList().subList(0, limit);
            newCols.add(new Column<>(c.getName(), c.getDataType(), sliced));
        }
        Index newIndex = new Index(index.labels().subList(0, limit));
        return new DataFrame(newCols, newIndex);
    }
    public DataFrame select(String... colNames) {
        Set<String> wanted = new LinkedHashSet<>(Arrays.asList(colNames));
        List<Column<?>> selected = columns.stream().filter(c -> wanted.contains(c.getName())).toList();
        return new DataFrame(selected, index);
    }
    public DataFrame filter(Predicate<Row> predicate) {
        List<Integer> kept = new ArrayList<>();
        for (int i = 0; i < rowCount(); i++) if (predicate.test(getRow(i))) kept.add(i);
        List<Column<?>> newCols = new ArrayList<>();
        for (Column<?> c : columns) {
            List<Object> newData = new ArrayList<>();
            for (int idx : kept) newData.add(c.get(idx));
            newCols.add(new Column<>(c.getName(), c.getDataType(), newData));
        }
        List<Object> newLabels = kept.stream().map(index::get).toList();
        return new DataFrame(newCols, new Index(newLabels));
    }
    public String toString() {
        StringBuilder sb = new StringBuilder("DataFrame[rows=").append(rowCount()).append(", cols=").append(columnCount()).append("]\n");
        sb.append("Index\t"); for (String colName : columns()) sb.append(colName).append("\t"); sb.append("\n");
        for (int i = 0; i < rowCount(); i++) {
            sb.append(index.get(i)).append("\t");
            for (Column<?> c : columns) sb.append(c.get(i)).append("\t");
            sb.append("\n");
        }
        return sb.toString();
    }
}