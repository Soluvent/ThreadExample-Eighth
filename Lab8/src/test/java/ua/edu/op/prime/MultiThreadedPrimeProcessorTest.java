package ua.edu.op.prime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тести для багатопоточного процесора простих чисел
 */
@DisplayName("Тести для MultiThreadedPrimeProcessor")
class MultiThreadedPrimeProcessorTest {
    
    private MultiThreadedPrimeProcessor processor;
    
    @TempDir
    Path tempDir;
    
    @BeforeEach
    void setUp() {
        processor = new MultiThreadedPrimeProcessor(2);
    }
    
    @Test
    @DisplayName("Конструктор з некоректною кількістю потоків")
    void testInvalidThreadCount() {
        assertThrows(IllegalArgumentException.class, 
                    () -> new MultiThreadedPrimeProcessor(0),
                    "Має викинути виняток при нульовій кількості потоків");
        
        assertThrows(IllegalArgumentException.class, 
                    () -> new MultiThreadedPrimeProcessor(-1),
                    "Має викинути виняток при від'ємній кількості потоків");
    }
    
    @Test
    @DisplayName("Обробка порожнього масиву")
    void testEmptyArray() throws InterruptedException {
        int[] emptyArray = {};
        List<Integer> result = processor.process(emptyArray);
        
        assertTrue(result.isEmpty(), "Результат має бути порожнім для порожнього масиву");
    }
    
    @Test
    @DisplayName("Обробка null масиву")
    void testNullArray() throws InterruptedException {
        List<Integer> result = processor.process(null);
        
        assertTrue(result.isEmpty(), "Результат має бути порожнім для null масиву");
    }
    
    @Test
    @DisplayName("Обробка масиву з одним простим числом")
    void testSinglePrimeNumber() throws InterruptedException {
        int[] array = {7};
        List<Integer> result = processor.process(array);
        
        assertEquals(1, result.size(), "Має знайти одне просте число");
        assertEquals(7, result.get(0), "Просте число має бути 7");
    }
    
    @Test
    @DisplayName("Обробка масиву з одним складеним числом")
    void testSingleCompositeNumber() throws InterruptedException {
        int[] array = {10};
        List<Integer> result = processor.process(array);
        
        assertTrue(result.isEmpty(), "Не має знайти жодного простого числа");
    }
    
    @Test
    @DisplayName("Обробка масиву з відомими простими числами")
    void testKnownPrimeNumbers() throws InterruptedException {
        int[] array = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
        List<Integer> result = processor.process(array);
        
        assertEquals(10, result.size(), "Всі числа мають бути простими");
        assertEquals(Arrays.asList(2, 3, 5, 7, 11, 13, 17, 19, 23, 29), result,
                    "Результат має містити всі прості числа у відсортованому порядку");
    }
    
    @Test
    @DisplayName("Обробка масиву змішаних чисел")
    void testMixedNumbers() throws InterruptedException {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        List<Integer> result = processor.process(array);
        
        List<Integer> expected = Arrays.asList(2, 3, 5, 7, 11, 13);
        assertEquals(expected, result, "Має знайти всі прості числа від 1 до 15");
    }
    
    @Test
    @DisplayName("Обробка масиву без простих чисел")
    void testNoПрimeNumbers() throws InterruptedException {
        int[] array = {4, 6, 8, 9, 10, 12, 14, 15, 16, 18};
        List<Integer> result = processor.process(array);
        
        assertTrue(result.isEmpty(), "Не має знайти жодного простого числа");
    }
    
    @Test
    @DisplayName("Результати відсортовані")
    void testResultsAreSorted() throws InterruptedException {
        int[] array = {29, 7, 13, 2, 19, 5, 11, 3, 23, 17};
        List<Integer> result = processor.process(array);
        
        List<Integer> expected = Arrays.asList(2, 3, 5, 7, 11, 13, 17, 19, 23, 29);
        assertEquals(expected, result, "Результати мають бути відсортовані");
    }
    
    @Test
    @DisplayName("Тестування з різною кількістю потоків")
    void testDifferentThreadCounts() throws InterruptedException {
        int[] array = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53};
        
        // Тестуємо з різною кількістю потоків
        for (int threadCount = 1; threadCount <= 8; threadCount++) {
            MultiThreadedPrimeProcessor proc = new MultiThreadedPrimeProcessor(threadCount);
            List<Integer> result = proc.process(array);
            
            assertEquals(16, result.size(), 
                        "Результат має бути однаковим незалежно від кількості потоків");
            assertEquals(Arrays.asList(2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53), 
                        result,
                        "Результат має містити всі прості числа для " + threadCount + " потоків");
        }
    }
    
    @Test
    @DisplayName("Збереження результатів у файл")
    void testSaveToFile() throws InterruptedException, IOException {
        int[] array = {2, 3, 5, 7, 11};
        Path outputFile = tempDir.resolve("test_primes.txt");
        
        List<Integer> result = processor.processAndSave(array, outputFile.toString());
        
        assertTrue(Files.exists(outputFile), "Файл має бути створений");
        
        String content = Files.readString(outputFile);
        assertTrue(content.contains("Знайдені прості числа"), "Файл має містити заголовок");
        assertTrue(content.contains("5"), "Файл має містити кількість знайдених чисел");
        assertTrue(content.contains("2"), "Файл має містити число 2");
        assertTrue(content.contains("11"), "Файл має містити число 11");
        
        assertEquals(5, result.size(), "Результат має містити 5 простих чисел");
    }
    
    @Test
    @DisplayName("Великий масив чисел")
    void testLargeArray() throws InterruptedException {
        // Масив чисел від 2 до 100
        int[] array = new int[99];
        for (int i = 0; i < 99; i++) {
            array[i] = i + 2;
        }
        
        MultiThreadedPrimeProcessor largeProcessor = new MultiThreadedPrimeProcessor(4);
        List<Integer> result = largeProcessor.process(array);
        
        // Прості числа від 2 до 100: 25 штук
        assertEquals(25, result.size(), "Має знайти 25 простих чисел від 2 до 100");
        
        // Перевіряємо перше та останнє просте число
        assertEquals(2, result.get(0), "Перше просте число має бути 2");
        assertEquals(97, result.get(result.size() - 1), "Останнє просте число має бути 97");
    }
    
    @Test
    @DisplayName("Масив з дублікатами")
    void testArrayWithDuplicates() throws InterruptedException {
        int[] array = {2, 2, 3, 3, 5, 5, 7, 7, 11, 11};
        List<Integer> result = processor.process(array);
        
        // Результат може містити дублікати, оскільки ми не видаляємо їх
        assertEquals(10, result.size(), "Має знайти всі прості числа (включно з дублікатами)");
    }
    
    @Test
    @DisplayName("Масив з від'ємними числами")
    void testArrayWithNegativeNumbers() throws InterruptedException {
        int[] array = {-5, -3, -1, 0, 1, 2, 3, 5, 7};
        List<Integer> result = processor.process(array);
        
        List<Integer> expected = Arrays.asList(2, 3, 5, 7);
        assertEquals(expected, result, "Має ігнорувати від'ємні числа та знайти тільки додатні прості");
    }
    
    @Test
    @DisplayName("Перевірка коректності роботи з числами першої сотні")
    void testFirstHundredNumbers() throws InterruptedException {
        int[] array = new int[100];
        for (int i = 0; i < 100; i++) {
            array[i] = i + 1;
        }
        
        List<Integer> result = processor.process(array);
        
        // Відомі прості числа від 1 до 100
        List<Integer> expectedPrimes = Arrays.asList(
            2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 
            53, 59, 61, 67, 71, 73, 79, 83, 89, 97
        );
        
        assertEquals(expectedPrimes, result, 
                    "Має знайти всі 25 простих чисел від 1 до 100");
    }
}
