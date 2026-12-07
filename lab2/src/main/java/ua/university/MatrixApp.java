package ua.university;

import java.util.Random;
import java.util.Scanner;

public class MatrixApp {

    private static final int MAX_SIZE = 20;
    private static final int RANDOM_MIN = 1;
    private static final int RANDOM_MAX = 99;

    private static final int MODE_MANUAL = 1;
    private static final int MODE_RANDOM = 2;

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            int width = readInt("Введіть ширину матриці (1.." + MAX_SIZE + "): ", 1, MAX_SIZE);
            int height = readInt("Введіть висоту матриці (1.." + MAX_SIZE + "): ", 1, MAX_SIZE);
            int mode = readInt("Спосіб створення матриці (1 - з клавіатури, 2 - рандомно): ",
                    MODE_MANUAL, MODE_RANDOM);

            int[][] matrix = (mode == MODE_MANUAL)
                    ? createMatrixManually(width, height)
                    : createMatrixRandomly(width, height);

            printMatrix(matrix);
            printResults(matrix);

            running = readInt("Повторити? (1 - так, 0 - вийти): ", 0, 1) == 1;
            System.out.println();
        }
        System.out.println("Роботу завершено.");
    }

    private static int[][] createMatrixManually(int width, int height) {
        int[][] matrix = new int[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                matrix[i][j] = readInt("Елемент [" + i + "][" + j + "]: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
            }
        }
        return matrix;
    }

    private static int[][] createMatrixRandomly(int width, int height) {
        int[][] matrix = new int[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                matrix[i][j] = RANDOM_MIN + RANDOM.nextInt(RANDOM_MAX - RANDOM_MIN + 1);
            }
        }
        return matrix;
    }

    private static void printMatrix(int[][] matrix) {
        System.out.println("Матриця:");
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.printf("%6d", value);
            }
            System.out.println();
        }
    }

    private static void printResults(int[][] matrix) {
        System.out.println("Мінімальний елемент: " + findMin(matrix));
        System.out.println("Максимальний елемент: " + findMax(matrix));
        System.out.printf("Середнє арифметичне: %.4f%n", calculateArithmeticMean(matrix));

        double geometricMean = calculateGeometricMean(matrix);
        if (Double.isNaN(geometricMean)) {
            System.out.println("Середнє геометричне: не визначене (в матриці є від'ємні елементи)");
        } else {
            System.out.printf("Середнє геометричне: %.4f%n", geometricMean);
        }
    }

    private static int findMin(int[][] matrix) {
        int min = matrix[0][0];
        for (int[] row : matrix) {
            for (int value : row) {
                if (value < min) {
                    min = value;
                }
            }
        }
        return min;
    }

    private static int findMax(int[][] matrix) {
        int max = matrix[0][0];
        for (int[] row : matrix) {
            for (int value : row) {
                if (value > max) {
                    max = value;
                }
            }
        }
        return max;
    }

    private static double calculateArithmeticMean(int[][] matrix) {
        long sum = 0;
        int count = 0;
        for (int[] row : matrix) {
            for (int value : row) {
                sum += value;
                count++;
            }
        }
        return (double) sum / count;
    }

    /**
     * Середнє геометричне = (a1 * a2 * ... * an) ^ (1/n).
     * Щоб уникнути переповнення, обчислюється через суму натуральних логарифмів.
     * Якщо є від'ємний елемент - повертає NaN, якщо є нуль - повертає 0.
     */
    private static double calculateGeometricMean(int[][] matrix) {
        double logSum = 0;
        int count = 0;
        boolean hasZero = false;
        for (int[] row : matrix) {
            for (int value : row) {
                if (value < 0) {
                    return Double.NaN;
                }
                if (value == 0) {
                    hasZero = true;
                } else {
                    logSum += Math.log(value);
                }
                count++;
            }
        }
        return hasZero ? 0.0 : Math.exp(logSum / count);
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (SCANNER.hasNextInt()) {
                int value = SCANNER.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Число повинно бути в діапазоні від " + min + " до " + max + ".");
            } else {
                System.out.println("Потрібно ввести ціле число.");
                SCANNER.next();
            }
        }
    }
}
