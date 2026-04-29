import org.example.Main;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class Pr1Test {
    private static Main main;

    @BeforeAll
    static void setUp() {
        main = new Main();
    }

    @Test
    void test_pr1() {
        main.lst = new int[]{-2, 0, -4, 5, -6, 7, 0, 9, -10, 11};
        int[] result = main.replace();
        assertArrayEquals(new int[]{0, 0, 0, 5, 0, 7, 0, 9, 0, 11}, result);
        main.lst = new int[]{2, 3, 4, 5, 6, -7, 8, 9, 0, 11};
        result = main.replace();
        assertArrayEquals(new int[]{2, 3, 4, 5, 6, 0, 8, 9, 0, 11}, result);
        main.lst = new int[]{2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
        result = main.replace();
        assertArrayEquals(new int[]{2, 3, 4, 5, 6, 7, 8, 9, 10, 11}, result);
    }
}
