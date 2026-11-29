package block4.pract20.task5;

import java.util.Arrays;

public class Matrix<T extends Number> {
    private final T[][] values;
    private final int rows;
    private final int columns;

    public Matrix(T[][] values) {
        if (values.length == 0 || values[0].length == 0) {
            throw new IllegalArgumentException("Матрица пуста");
        }
        rows = values.length;
        columns = values[0].length;
        this.values = values.clone();
        for (int i = 0; i < rows; i++) {
            if (values[i].length != columns) {
                throw new IllegalArgumentException("Строки разной длины");
            }
            this.values[i] = values[i].clone();
        }
    }

    private void checkSize(Matrix<?> other) {
        if (rows != other.rows || columns != other.columns) {
            throw new IllegalArgumentException("Размеры матриц должны совпадать");
        }
    }

    public Matrix<Double> add(Matrix<?> other) {
        checkSize(other);
        Double[][] result = new Double[rows][columns];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                result[r][c] = values[r][c].doubleValue() + other.values[r][c].doubleValue();
            }
        }
        return new Matrix<>(result);
    }

    public Matrix<Double> subtract(Matrix<?> other) {
        checkSize(other);
        Double[][] result = new Double[rows][columns];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                result[r][c] = values[r][c].doubleValue() - other.values[r][c].doubleValue();
            }
        }
        return new Matrix<>(result);
    }

    public Matrix<Double> multiply(Matrix<?> other) {
        if (columns != other.rows) {
            throw new IllegalArgumentException("Число столбцов первой матрицы должно равняться числу строк второй");
        }
        Double[][] result = new Double[rows][other.columns];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < other.columns; c++) {
                double sum = 0;
                for (int k = 0; k < columns; k++) {
                    sum += values[r][k].doubleValue() * other.values[k][c].doubleValue();
                }
                result[r][c] = sum;
            }
        }
        return new Matrix<>(result);
    }

    @Override
    public String toString() {
        return Arrays.deepToString(values);
    }
}
