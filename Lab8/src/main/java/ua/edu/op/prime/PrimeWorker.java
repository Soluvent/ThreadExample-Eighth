package ua.edu.op.prime;

import java.util.ArrayList;
import java.util.List;

/**
 * Робочий потік для перевірки простих чисел у частині масиву
 */
public class PrimeWorker implements Runnable {
    private final int[] numbers;
    private final int startIndex;
    private final int endIndex;
    private final List<Integer> primeResults;
    private final String threadName;
    
    /**
     * Конструктор робочого потоку
     * @param numbers масив чисел для перевірки
     * @param startIndex початковий індекс (включно)
     * @param endIndex кінцевий індекс (не включно)
     * @param primeResults список для збереження знайдених простих чисел
     * @param threadName ім'я потоку для логування
     */
    public PrimeWorker(int[] numbers, int startIndex, int endIndex, 
                       List<Integer> primeResults, String threadName) {
        this.numbers = numbers;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.primeResults = primeResults;
        this.threadName = threadName;
    }
    
    @Override
    public void run() {
        System.out.println(threadName + " почав обробку індексів [" + 
                          startIndex + ", " + endIndex + ")");
        
        List<Integer> localPrimes = new ArrayList<>();
        
        // Обробляємо призначену частину масиву
        for (int i = startIndex; i < endIndex && i < numbers.length; i++) {
            int number = numbers[i];
            if (PrimeChecker.isPrime(number)) {
                localPrimes.add(number);
            }
        }
        
        // Синхронізовано додаємо результати до спільного списку
        synchronized (primeResults) {
            primeResults.addAll(localPrimes);
        }
        
        System.out.println(threadName + " завершив роботу. Знайдено простих чисел: " + 
                          localPrimes.size());
    }
}
