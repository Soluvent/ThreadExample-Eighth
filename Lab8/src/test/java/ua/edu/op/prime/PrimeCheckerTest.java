package ua.edu.op.prime;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тести для PrimeChecker (версія БЕЗ параметризації)
 * Використовуйте цю версію, якщо не хочете додавати junit-jupiter-params
 */
@DisplayName("Тести для PrimeChecker (спрощена версія)")
class PrimeCheckerTestSimple {

    @Test
    @DisplayName("Перевірка негативних чисел")
    void testNegativeNumbers() {
        assertFalse(PrimeChecker.isPrime(-1), "-1 не є простим числом");
        assertFalse(PrimeChecker.isPrime(-5), "-5 не є простим числом");
        assertFalse(PrimeChecker.isPrime(-100), "-100 не є простим числом");
    }

    @Test
    @DisplayName("Перевірка чисел 0 та 1")
    void testZeroAndOne() {
        assertFalse(PrimeChecker.isPrime(0), "0 не є простим числом");
        assertFalse(PrimeChecker.isPrime(1), "1 не є простим числом");
    }

    @Test
    @DisplayName("Перевірка числа 2")
    void testTwo() {
        assertTrue(PrimeChecker.isPrime(2), "2 є простим числом");
    }

    @Test
    @DisplayName("Перевірка малих простих чисел")
    void testSmallPrimeNumbers() {
        assertTrue(PrimeChecker.isPrime(2), "2 має бути простим числом");
        assertTrue(PrimeChecker.isPrime(3), "3 має бути простим числом");
        assertTrue(PrimeChecker.isPrime(5), "5 має бути простим числом");
        assertTrue(PrimeChecker.isPrime(7), "7 має бути простим числом");
        assertTrue(PrimeChecker.isPrime(11), "11 має бути простим числом");
        assertTrue(PrimeChecker.isPrime(13), "13 має бути простим числом");
        assertTrue(PrimeChecker.isPrime(17), "17 має бути простим числом");
        assertTrue(PrimeChecker.isPrime(19), "19 має бути простим числом");
        assertTrue(PrimeChecker.isPrime(23), "23 має бути простим числом");
        assertTrue(PrimeChecker.isPrime(29), "29 має бути простим числом");
    }

    @Test
    @DisplayName("Перевірка малих складених чисел")
    void testSmallCompositeNumbers() {
        assertFalse(PrimeChecker.isPrime(4), "4 не є простим числом");
        assertFalse(PrimeChecker.isPrime(6), "6 не є простим числом");
        assertFalse(PrimeChecker.isPrime(8), "8 не є простим числом");
        assertFalse(PrimeChecker.isPrime(9), "9 не є простим числом");
        assertFalse(PrimeChecker.isPrime(10), "10 не є простим числом");
        assertFalse(PrimeChecker.isPrime(12), "12 не є простим числом");
        assertFalse(PrimeChecker.isPrime(14), "14 не є простим числом");
        assertFalse(PrimeChecker.isPrime(15), "15 не є простим числом");
    }

    @Test
    @DisplayName("Перевірка простих чисел від 50 до 100")
    void testPrimesFrom50To100() {
        assertTrue(PrimeChecker.isPrime(53), "53 має бути простим");
        assertTrue(PrimeChecker.isPrime(59), "59 має бути простим");
        assertTrue(PrimeChecker.isPrime(61), "61 має бути простим");
        assertTrue(PrimeChecker.isPrime(67), "67 має бути простим");
        assertTrue(PrimeChecker.isPrime(71), "71 має бути простим");
        assertTrue(PrimeChecker.isPrime(73), "73 має бути простим");
        assertTrue(PrimeChecker.isPrime(79), "79 має бути простим");
        assertTrue(PrimeChecker.isPrime(83), "83 має бути простим");
        assertTrue(PrimeChecker.isPrime(89), "89 має бути простим");
        assertTrue(PrimeChecker.isPrime(97), "97 має бути простим");
    }

    @Test
    @DisplayName("Перевірка простих чисел більше 100")
    void testPrimesOver100() {
        assertTrue(PrimeChecker.isPrime(101), "101 має бути простим");
        assertTrue(PrimeChecker.isPrime(103), "103 має бути простим");
        assertTrue(PrimeChecker.isPrime(107), "107 має бути простим");
        assertTrue(PrimeChecker.isPrime(109), "109 має бути простим");
        assertTrue(PrimeChecker.isPrime(113), "113 має бути простим");
    }

    @Test
    @DisplayName("Перевірка великих простих чисел")
    void testLargePrimeNumbers() {
        assertTrue(PrimeChecker.isPrime(997), "997 є простим числом");
        assertTrue(PrimeChecker.isPrime(1009), "1009 є простим числом");
        assertTrue(PrimeChecker.isPrime(7919), "7919 є простим числом");
    }

    @Test
    @DisplayName("Перевірка великих складених чисел")
    void testLargeCompositeNumbers() {
        assertFalse(PrimeChecker.isPrime(1000), "1000 не є простим числом");
        assertFalse(PrimeChecker.isPrime(1001), "1001 не є простим числом");
        assertFalse(PrimeChecker.isPrime(10000), "10000 не є простим числом");
    }

    @Test
    @DisplayName("Перевірка парних чисел")
    void testEvenNumbers() {
        assertTrue(PrimeChecker.isPrime(2), "2 є єдиним парним простим числом");
        assertFalse(PrimeChecker.isPrime(4), "4 не є простим");
        assertFalse(PrimeChecker.isPrime(6), "6 не є простим");
        assertFalse(PrimeChecker.isPrime(8), "8 не є простим");
        assertFalse(PrimeChecker.isPrime(100), "100 не є простим");
    }

    @Test
    @DisplayName("Перевірка квадратів простих чисел")
    void testSquaresOfPrimes() {
        assertFalse(PrimeChecker.isPrime(4), "2² = 4 не є простим");
        assertFalse(PrimeChecker.isPrime(9), "3² = 9 не є простим");
        assertFalse(PrimeChecker.isPrime(25), "5² = 25 не є простим");
        assertFalse(PrimeChecker.isPrime(49), "7² = 49 не є простим");
        assertFalse(PrimeChecker.isPrime(121), "11² = 121 не є простим");
    }

    @Test
    @DisplayName("Перевірка чисел Мерсенна")
    void testMersenneNumbers() {
        // 2^2 - 1 = 3 (просте)
        assertTrue(PrimeChecker.isPrime(3), "3 є простим числом Мерсенна");

        // 2^3 - 1 = 7 (просте)
        assertTrue(PrimeChecker.isPrime(7), "7 є простим числом Мерсенна");

        // 2^4 - 1 = 15 (не просте: 3 * 5)
        assertFalse(PrimeChecker.isPrime(15), "15 не є простим");

        // 2^5 - 1 = 31 (просте)
        assertTrue(PrimeChecker.isPrime(31), "31 є простим числом Мерсенна");

        // 2^7 - 1 = 127 (просте)
        assertTrue(PrimeChecker.isPrime(127), "127 є простим числом Мерсенна");
    }
}