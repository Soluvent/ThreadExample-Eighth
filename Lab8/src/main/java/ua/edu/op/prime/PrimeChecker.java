package ua.edu.op.prime;

/**
 * Утилітний клас для перевірки чи є число простим
 */
public class PrimeChecker {
    
    /**
     * Перевіряє чи є число простим
     * @param number число для перевірки
     * @return true якщо число просте, false інакше
     */
    public static boolean isPrime(int number) {
        // Числа менше 2 не є простими
        if (number < 2) {
            return false;
        }
        
        // 2 є простим числом
        if (number == 2) {
            return true;
        }
        
        // Парні числа (окрім 2) не є простими
        if (number % 2 == 0) {
            return false;
        }
        
        // Перевіряємо дільники до квадратного кореня з числа
        int sqrt = (int) Math.sqrt(number);
        for (int i = 3; i <= sqrt; i += 2) {
            if (number % i == 0) {
                return false;
            }
        }
        
        return true;
    }
}
