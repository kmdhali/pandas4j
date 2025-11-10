package com.kmd.pandas;
import java.io.*; import java.nio.file.*; import java.util.*;
public final class DataFrameReader {
    private DataFrameReader() {}
    public static DataFrame readCsv(Path path, String delimiter) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(path)) {
            String header = br.readLine();
            if (header == null) throw new IllegalArgumentException("Empty CSV file");
            String[] headers = header.split(delimiter, -1);
            int cols = headers.length;
            List<List<String>> data = new ArrayList<>();
            for (int i=0;i<cols;i++) data.add(new ArrayList<>());
            String line;
            while ((line = br.readLine()) != null) {
                String[] vals = line.split(delimiter, -1);
                if (vals.length != cols) throw new IllegalArgumentException("Inconsistent column count");
                for (int i=0;i<cols;i++) data.get(i).add(vals[i]);
            }
            List<Column<?>> columns = new ArrayList<>();
            for (int i=0;i<cols;i++) {
                String name = headers[i];
                List<String> col = data.get(i);
                columns.add(new Column<>(name, DataType.STRING, col));
            }
            return DataFrame.ofColumns(columns, Index.range(data.get(0).size()));
        }
    }
    public static DataFrame readCsv(Path path) throws IOException { return readCsv(path, ","); }
}