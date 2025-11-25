package ua.edu.op.prime;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Багатопоточний процесор для перевірки простих чисел
 */
public class MultiThreadedPrimeProcessor {
    private final int threadCount;
    
    /**
     * Конструктор процесора
     * @param threadCount кількість потоків для обробки
     */
    public MultiThreadedPrimeProcessor(int threadCount) {
        if (threadCount < 1) {
            throw new IllegalArgumentException("Кількість потоків має бути більше 0");
        }
        this.threadCount = threadCount;
    }
    
    /**
     * Обробляє масив чисел у багатопоточному режимі
     * @param numbers масив чисел для перевірки
     * @return список простих чисел
     * @throws InterruptedException якщо потік було перервано
     */
    public List<Integer> process(int[] numbers) throws InterruptedException {
        if (numbers == null || numbers.length == 0) {
            return new ArrayList<>();
        }
        
        // Список для зберігання результатів (потокобезпечний через синхронізацію)
        List<Integer> primeResults = Collections.synchronizedList(new ArrayList<>());
        
        // Створюємо потоки
        List<Thread> threads = new ArrayList<>();
        int numbersPerThread = (int) Math.ceil((double) numbers.length / threadCount);
        
        System.out.println("=== Початок багатопоточної обробки ===");
        System.out.println("Всього чисел: " + numbers.length);
        System.out.println("Кількість потоків: " + threadCount);
        System.out.println("Чисел на потік: ~" + numbersPerThread);
        System.out.println();
        
        // Запускаємо потоки
        for (int i = 0; i < threadCount; i++) {
            int startIndex = i * numbersPerThread;
            int endIndex = Math.min(startIndex + numbersPerThread, numbers.length);
            
            // Якщо всі числа вже розподілені, виходимо з циклу
            if (startIndex >= numbers.length) {
                break;
            }
            
            String threadName = "Потік-" + (i + 1);
            PrimeWorker worker = new PrimeWorker(numbers, startIndex, endIndex, 
                                                 primeResults, threadName);
            Thread thread = new Thread(worker, threadName);
            threads.add(thread);
            thread.start();
        }
        
        // Чекаємо завершення всіх потоків
        for (Thread thread : threads) {
            thread.join();
        }
        
        System.out.println();
        System.out.println("=== Обробка завершена ===");
        System.out.println("Знайдено простих чисел: " + primeResults.size());
        
        // Сортуємо результати
        Collections.sort(primeResults);
        
        return primeResults;
    }
    
    /**
     * Обробляє масив та зберігає результати у файл
     * @param numbers масив чисел для перевірки
     * @param outputFileName ім'я файлу для збереження результатів
     * @return список простих чисел
     * @throws InterruptedException якщо потік було перервано
     * @throws IOException якщо виникла помилка запису у файл
     */
    public List<Integer> processAndSave(int[] numbers, String outputFileName) 
            throws InterruptedException, IOException {
        List<Integer> primes = process(numbers);
        savePrimesToFile(primes, outputFileName);
        return primes;
    }
    
    /**
     * Зберігає прості числа у текстовий файл
     * @param primes список простих чисел
     * @param fileName ім'я файлу
     * @throws IOException якщо виникла помилка запису
     */
    public void savePrimesToFile(List<Integer> primes, String fileName) throws IOException {
        Path filePath = Paths.get(fileName);
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath.toFile()))) {
            writer.write("=== Знайдені прості числа ===\n");
            writer.write("Всього знайдено: " + primes.size() + "\n");
            writer.write("================================\n\n");
            
            // Записуємо числа по 10 в рядку для зручності читання
            for (int i = 0; i < primes.size(); i++) {
                writer.write(String.format("%6d", primes.get(i)));
                
                if ((i + 1) % 10 == 0) {
                    writer.write("\n");
                } else if (i < primes.size() - 1) {
                    writer.write(", ");
                }
            }
            
            if (primes.size() % 10 != 0) {
                writer.write("\n");
            }
        }
        
        System.out.println("\nРезультати збережено у файл: " + fileName);
    }
}
