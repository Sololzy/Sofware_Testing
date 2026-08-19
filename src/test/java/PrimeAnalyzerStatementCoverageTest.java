import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Bộ kiểm thử nhằm bao phủ TẤT CẢ CÁC LỆNH (statement coverage)
 * trong lớp PrimeAnalyzer. Mục tiêu: mỗi dòng lệnh trong isPrime()
 * và countPrimes() phải được thực thi ít nhất 1 lần bởi toàn bộ
 * các test bên dưới.
 *
 * Ghi chú: main() không được test trực tiếp vì chỉ in ra màn hình,
 * không chứa logic nghiệp vụ cần kiểm thử; các lệnh bên trong main()
 * (in kết quả, gọi isPrime/countPrimes) được bao phủ gián tiếp qua
 * các test dưới đây.
 */
class PrimeAnalyzerStatementCoverageTest {

    private final PrimeAnalyzer analyzer = new PrimeAnalyzer();

    @Test
    @DisplayName("n < 2 -> bao phu lenh 'if (n < 2) return false'")
    void testLessThanTwo() {
        assertFalse(analyzer.isPrime(-5));
        assertFalse(analyzer.isPrime(0));
        assertFalse(analyzer.isPrime(1));
    }

    @Test
    @DisplayName("n == 2 -> bao phu lenh 'if (n == 2) return true'")
    void testEqualsTwo() {
        assertTrue(analyzer.isPrime(2));
    }

    @Test
    @DisplayName("n chan > 2 -> bao phu lenh 'if (n % 2 == 0) return false'")
    void testEvenGreaterThanTwo() {
        assertFalse(analyzer.isPrime(4));
    }

    @Test
    @DisplayName("n le, hop so, tim thay uoc trong vong lap -> bao phu than vong for va 'return false' ben trong")
    void testOddCompositeFoundInsideLoop() {
        assertFalse(analyzer.isPrime(9));
    }

    @Test
    @DisplayName("n le, nguyen to, vong lap chay het khong tim thay uoc -> bao phu lenh 'return true' cuoi cung")
    void testOddPrimeLoopCompletes() {
        assertTrue(analyzer.isPrime(23));
    }

    @Test
    @DisplayName("countPrimes: bao phu than vong for-each, lenh if(isPrime) va count++")
    void testCountPrimesMixedArray() {
        int[] numbers = {2, 4, 9, 17};
        assertEquals(2, analyzer.countPrimes(numbers));
    }
}
