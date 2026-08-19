/**
 * Chương trình phân tích số nguyên tố.
 * Minh họa việc sử dụng vòng lặp (for) và lệnh rẽ nhánh (if/else)
 * trong cùng một phương thức.
 */
public class PrimeAnalyzer {

    /**
     * Kiểm tra một số nguyên có phải là số nguyên tố hay không.
     * Phương thức này chứa nhiều lệnh rẽ nhánh (if) và một vòng lặp (for).
     *
     * @param n số cần kiểm tra
     * @return true nếu n là số nguyên tố, ngược lại false
     */
    public boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        for (int i = 3; (long) i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Đếm số lượng số nguyên tố có trong mảng đầu vào.
     * Sử dụng vòng lặp for-each kết hợp gọi isPrime (có rẽ nhánh bên trong).
     *
     * @param numbers mảng các số nguyên
     * @return số lượng phần tử là số nguyên tố
     */
    public int countPrimes(int[] numbers) {
        int count = 0;
        for (int number : numbers) {
            if (isPrime(number)) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        PrimeAnalyzer analyzer = new PrimeAnalyzer();
        int[] numbers = {-5, 0, 1, 2, 3, 4, 9, 17, 20, 23};

        System.out.println("Phan tich cac so:");
        for (int number : numbers) {
            String result = analyzer.isPrime(number)
                    ? "la so nguyen to"
                    : "khong phai so nguyen to";
            System.out.println(number + " -> " + result);
        }

        int primeCount = analyzer.countPrimes(numbers);
        System.out.println("Tong so luong so nguyen to trong mang: " + primeCount);
    }
}
