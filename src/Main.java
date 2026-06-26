public class Main {
    public static void main(String[] args) {
        // --- Задача 1: Бухгалтерия — сумма, максимум, минимум, среднее ---
        int[] inputArray1 = {15000, 23000, 18000, 30000, 22000};
        float[] outputArray1 = new float[4];
        int sum1 = 0;
        int max1 = inputArray1[0];
        int min1 = inputArray1[0];

        for (int value : inputArray1) {
            sum1 += value;
            if (value > max1) max1 = value;
            if (value < min1) min1 = value;
        }
        float avg1 = (float) sum1 / inputArray1.length;
        outputArray1[0] = sum1;
        outputArray1[1] = max1;
        outputArray1[2] = min1;
        outputArray1[3] = avg1;

        System.out.println("Задача 1 (Бухгалтерия):");
        System.out.print("inputArray1: [");
        boolean first = true;
        for (int value : inputArray1) {
            if (!first) System.out.print(", ");
            System.out.print(value);
            first = false;
        }
        System.out.println("]");

        System.out.print("outputArray1: [сумма=" + outputArray1[0] +
                ", макс=" + outputArray1[1] +
                ", мин=" + outputArray1[2] +
                ", среднее=" + outputArray1[3] + "]\n");
        System.out.printf("--------------------------------------------------------%n%n");

        // --- Задача 2: Налоговый отдел — налог 13% для каждой выплаты ---
        int[] inputArray2 = {50000, 62000, 48000, 70000, 55000};
        float[] outputArray2 = new float[inputArray2.length];

        int idx = 0;
        for (int value : inputArray2) {
            outputArray2[idx++] = (float) (value * 0.13);
        }

        System.out.println("Задача 2 (Налоговый отдел):");
        System.out.print("inputArray2: [");
        first = true;
        for (int value : inputArray2) {
            if (!first) System.out.print(", ");
            System.out.print(value);
            first = false;
        }
        System.out.println("]");

        System.out.print("outputArray2 (налог 13%): [");
        first = true;
        for (float value : outputArray2) {
            if (!first) System.out.print(", ");
            System.out.printf("%.2f", value);
            first = false;
        }
        System.out.println("]");
        System.out.printf("--------------------------------------------------------%n%n");

        // --- Задача 3: HR — бонусы выше 5000 ₽ (флаги true/false) ---
        int[] inputArray3 = {4500, 6000, 5200, 3900, 7100};
        boolean[] outputArray3 = new boolean[inputArray3.length];

        idx = 0;
        for (int value : inputArray3) {
            outputArray3[idx++] = value > 5000;
        }

        System.out.println("Задача 3 (HR):");
        System.out.print("inputArray3: [");
        first = true;
        for (int value : inputArray3) {
            if (!first) System.out.print(", ");
            System.out.print(value);
            first = false;
        }
        System.out.println("]");

        System.out.print("outputArray3 (бонус > 5000): [");
        first = true;
        for (boolean value : outputArray3) {
            if (!first) System.out.print(", ");
            System.out.print(value);
            first = false;
        }
        System.out.println("]");
        System.out.printf("--------------------------------------------------------%n%n");

        // --- Задача 4: Кредитный отдел — есть ли просрочка (хотя бы один отрицательный остаток) ---
        int[] inputArray4 = {1000, -200, 500, 300, 400}; // есть просрочка

        boolean hasOverdue = false;
        for (int balance : inputArray4) {
            if (balance < 0) {
                hasOverdue = true;
                break;
            }
        }

        boolean[] outputArray4 = new boolean[]{hasOverdue};

        System.out.println("Задача 4 (Кредитный отдел):");
        System.out.print("inputArray4: [");
        first = true;
        for (int value : inputArray4) {
            if (!first) System.out.print(", ");
            System.out.print(value);
            first = false;
        }
        System.out.println("]");
        System.out.println("outputArray4 (есть просрочка): " + outputArray4[0]);
        System.out.printf("--------------------------------------------------------%n%n");

        // --- Задача 5: CEO — сколько месяцев были рентабельными (прибыль > 0) ---
        int[] inputArray5 = {-15000, 20000, 0, 35000, -5000};
        int profitableMonths = 0;

        for (int profit : inputArray5) {
            if (profit > 0) {
                profitableMonths++;
            }
        }
        int[] outputArray5 = new int[]{profitableMonths};

        System.out.println("Задача 5 (CEO):");
        System.out.print("inputArray5: [");
        first = true;
        for (int value : inputArray5) {
            if (!first) System.out.print(", ");
            System.out.print(value);
            first = false;
        }
        System.out.println("]");
        System.out.println("outputArray5 (кол-во рентабельных месяцев): " + outputArray5[0]);
        System.out.printf("--------------------------------------------------------%n%n");
    }
}