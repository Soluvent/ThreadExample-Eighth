package ua.edu.op.prime;

import java.io.IOException;
import java.util.List;
import java.util.Random;

/**
 * Головний клас для демонстрації роботи багатопоточної програми
 */
public class Main {
    
    public static void main(String[] args) {
        try {
            // Демонстрація 1: Невеликий масив
            System.out.println("╔════════════════════════════════════════════════╗");
            System.out.println("║   Демонстрація 1: Невеликий масив (50 чисел)  ║");
            System.out.println("╚════════════════════════════════════════════════╝\n");
            
            int[] smallArray = generateArray(50, 1, 200);
            processArray(smallArray, 3, "primes_small.txt");
            
            System.out.println("\n" + "=".repeat(50) + "\n");
            
            // Демонстрація 2: Великий масив
            System.out.println("╔════════════════════════════════════════════════╗");
            System.out.println("║   Демонстрація 2: Великий масив (1000 чисел)  ║");
            System.out.println("╚════════════════════════════════════════════════╝\n");
            
            int[] largeArray = generateArray(1000, 1, 10000);
            processArray(largeArray, 4, "primes_large.txt");
            
            System.out.println("\n" + "=".repeat(50) + "\n");
            
            // Демонстрація 3: Тестовий масив з відомими простими числами
            System.out.println("╔════════════════════════════════════════════════╗");
            System.out.println("║   Демонстрація 3: Тестовий масив              ║");
            System.out.println("╚════════════════════════════════════════════════╝\n");
            
            int[] testArray = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15,
                              17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67,
                              71, 73, 79, 83, 89, 97, 100, 101, 103, 107, 109, 113};
            
            System.out.println("Вхідний масив: ");
            printArray(testArray);
            System.out.println();
            
            processArray(testArray, 2, "primes_test.txt");
            
        } catch (Exception e) {
            System.err.println("Виникла помилка: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Генерує масив випадкових чисел
     */
    private static int[] generateArray(int size, int min, int max) {
        Random random = new Random();
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(max - min + 1) + min;
        }
        return array;
    }
    
    /**
     * Обробляє масив та виводить результати
     */
    private static void processArray(int[] array, int threadCount, String outputFile) 
            throws InterruptedException, IOException {
        
        long startTime = System.currentTimeMillis();
        
        MultiThreadedPrimeProcessor processor = new MultiThreadedPrimeProcessor(threadCount);
        List<Integer> primes = processor.processAndSave(array, outputFile);
        
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        
        System.out.println("\n📊 Статистика обробки:");
        System.out.println("   • Час виконання: " + duration + " мс");
        System.out.println("   • Знайдено простих чисел: " + primes.size() + 
                          " з " + array.length + " (" + 
                          String.format("%.1f%%", (primes.size() * 100.0 / array.length)) + ")");
        
        // Виводимо перші та останні прості числа
        if (!primes.isEmpty()) {
            System.out.println("   • Найменше просте число: " + primes.get(0));
            System.out.println("   • Найбільше просте число: " + primes.get(primes.size() - 1));
        }
    }
    
    /**
     * Виводить масив на екран
     */
    private static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
            if ((i + 1) % 15 == 0) {
                System.out.println();
            }
        }
        if (array.length % 15 != 0) {
            System.out.println();
        }
    }
}
