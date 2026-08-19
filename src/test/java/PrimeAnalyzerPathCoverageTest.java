import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Bộ kiểm thử nhằm bao phủ TẤT CẢ CÁC ĐƯỜNG ĐI (path coverage) độc lập
 * qua các lệnh rẽ nhánh và vòng lặp trong PrimeAnalyzer.isPrime()
 * và PrimeAnalyzer.countPrimes().
 *
 * Các đường đi (path) qua isPrime(n):
 *   P1: n < 2                                  -> return false (ngay dau)
 *   P2: n == 2                                  -> return true
 *   P3: n > 2, n chan                           -> return false
 *   P4: n > 2, n le, vong lap chay 0 lan        -> return true
 *   P5: n > 2, n le, vong lap tim uoc o lan dau -> return false
 *   P6: n > 2, n le, vong lap tim uoc o lan sau -> return false (nhieu vong lap)
 *   P7: n > 2, n le, vong lap chay nhieu lan,
 *       khong tim thay uoc                      -> return true
 *
 * Các đường đi qua countPrimes(numbers):
 *   Q1: mang rong                     -> vong lap 0 lan
 *   Q2: tat ca phan tu la nguyen to    -> nhanh if luon dung
 *   Q3: tat ca phan tu la hop so       -> nhanh if luon sai
 *   Q4: mang hon hop                   -> ca hai nhanh cua if deu duoc di qua
 */
class PrimeAnalyzerPathCoverageTest {

    private final PrimeAnalyzer analyzer = new PrimeAnalyzer();

    // ---------- Cac duong di qua isPrime ----------

    @Test
    @DisplayName("P1: n < 2 -> false, thoat ngay dau ham")
    void testPathLessThanTwo() {
        assertFalse(analyzer.isPrime(-5));
        assertFalse(analyzer.isPrime(0));
        assertFalse(analyzer.isPrime(1));
    }

    @Test
    @DisplayName("P2: n == 2 -> true")
    void testPathEqualsTwo() {
        assertTrue(analyzer.isPrime(2));
    }

    @Test
    @DisplayName("P3: n chan, n > 2 -> false")
    void testPathEvenGreaterThanTwo() {
        assertFalse(analyzer.isPrime(4));
        assertFalse(analyzer.isPrime(100));
    }

    @Test
    @DisplayName("P4: n le, vong lap 'for' chay 0 lan (i*i > n ngay dieu kien dau) -> true")
    void testPathOddLoopZeroIterations() {
        // n = 3: i = 3, dieu kien i*i <= n la 9 <= 3 => false, vong lap khong chay
        assertTrue(analyzer.isPrime(3));
        assertTrue(analyzer.isPrime(5));
    }

    @Test
    @DisplayName("P5: n le, hop so, tim thay uoc ngay lan lap dau tien -> false")
    void testPathOddCompositeFoundFirstIteration() {
        // n = 9: i = 3, 9 % 3 == 0 => false ngay lan lap dau
        assertFalse(analyzer.isPrime(9));
    }

    @Test
    @DisplayName("P6: n le, hop so, tim thay uoc o lan lap sau (vong lap chay > 1 lan) -> false")
    void testPathOddCompositeFoundLaterIteration() {
        // n = 35 = 5 * 7: i=3 (35%3!=0), i=5 (35%5==0) => false o lan lap thu 2
        assertFalse(analyzer.isPrime(35));
    }

    @Test
    @DisplayName("P7: n le, nguyen to, vong lap chay nhieu lan va khong tim thay uoc -> true")
    void testPathOddPrimeLoopRunsFullyWithoutDivisor() {
        // n = 29: i chay qua 3, 5 (49 > 29 thi dung), khong tim thay uoc nao
        assertTrue(analyzer.isPrime(29));
    }

    // ---------- Cac duong di qua countPrimes ----------

    @Test
    @DisplayName("Q1: mang rong -> vong lap for-each chay 0 lan, count = 0")
    void testPathCountPrimesEmptyArray() {
        assertEquals(0, analyzer.countPrimes(new int[] {}));
    }

    @Test
    @DisplayName("Q2: moi phan tu deu la nguyen to -> nhanh if luon dung")
    void testPathCountPrimesAllPrime() {
        assertEquals(4, analyzer.countPrimes(new int[] {2, 3, 5, 7}));
    }

    @Test
    @DisplayName("Q3: moi phan tu deu la hop so -> nhanh if luon sai")
    void testPathCountPrimesAllComposite() {
        assertEquals(0, analyzer.countPrimes(new int[] {4, 6, 8, 9}));
    }

    @Test
    @DisplayName("Q4: mang hon hop -> ca hai nhanh cua if deu duoc thuc thi")
    void testPathCountPrimesMixed() {
        assertEquals(2, analyzer.countPrimes(new int[] {4, 5, 6, 7}));
    }
}
