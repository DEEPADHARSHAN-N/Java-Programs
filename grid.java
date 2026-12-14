
import java.util.Arrays;

public class grid {

    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {

        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {

        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] sheet1 = {
            {"Java", 100, 25.5},
            {"Python", 200, new Object[]{"A", "B"}}
        };

        Object[][] sheet2 = {
            {"Java", 100, 25.5},
            {"Python", 200, new Object[]{"A", "B"}}
        };

        System.out.println(areSheetsEqual(sheet1, sheet2));

        System.out.println(sheetDigest(sheet1));
        System.out.println(sheetDigest(sheet2));

        System.out.println(sheetDigest(sheet1) ==
                           sheetDigest(sheet2));
    }
}

