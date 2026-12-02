import java.util.Scanner;
public class CustomerTransactionManager {
    static void swap(String[] id, double[] amount, double[][] item, int a, int b) {
        String s = id[a]; id[a] = id[b]; id[b] = s;
        double n = amount[a]; amount[a] = amount[b]; amount[b] = n;
        double[] row = item[a]; item[a] = item[b]; item[b] = row;
    }
    static boolean wrong(double a, double b, boolean asc) {
        return asc ? a > b : a < b;
    }
    static void bubble(String[] id, double[] a, double[][] d, boolean asc) {
        for (int i = 0; i < a.length - 1; i++)
            for (int j = 0; j < a.length - 1 - i; j++)
                if (wrong(a[j], a[j + 1], asc)) swap(id, a, d, j, j + 1);
    }
    static void selection(String[] id, double[] a, double[][] d, boolean asc) {
        for (int i = 0; i < a.length - 1; i++) {
            int best = i;
            for (int j = i + 1; j < a.length; j++)
                if (wrong(a[best], a[j], asc)) best = j;
            swap(id, a, d, i, best);
        }
    }
    static void insertion(String[] id, double[] a, double[][] d, boolean asc) {
        for (int i = 1; i < a.length; i++) {
            double value = a[i]; String name = id[i]; double[] row = d[i];
            int j = i - 1;
            while (j >= 0 && wrong(a[j], value, asc)) {
                a[j + 1] = a[j]; id[j + 1] = id[j]; d[j + 1] = d[j]; j--;
            }
            a[j + 1] = value; id[j + 1] = name; d[j + 1] = row;
        }
    }
    static void merge(String[] id, double[] a, double[][] d,
                      int left, int mid, int right, boolean asc) {
        String[] names = new String[right - left + 1];
        double[] nums = new double[names.length];
        double[][] rows = new double[names.length][3];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            int pick = wrong(a[i], a[j], asc) ? j++ : i++;
            names[k] = id[pick]; nums[k] = a[pick]; rows[k++] = d[pick];
        }
        while (i <= mid) { names[k] = id[i]; nums[k] = a[i]; rows[k++] = d[i++]; }
        while (j <= right) { names[k] = id[j]; nums[k] = a[j]; rows[k++] = d[j++]; }
        for (int x = 0; x < k; x++) {
            id[left + x] = names[x]; a[left + x] = nums[x]; d[left + x] = rows[x];
        }
    }
    static void mergeSort(String[] id, double[] a, double[][] d,
                          int left, int right, boolean asc) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(id, a, d, left, mid, asc);
            mergeSort(id, a, d, mid + 1, right, asc);
            merge(id, a, d, left, mid, right, asc);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of transactions: ");
        int n = sc.nextInt();
        if (n <= 0) { System.out.println("Invalid number."); sc.close(); return; }
        String[] ids = new String[n];
        double[] amount = new double[n];
        double[][] items = new double[n][3];
        String[] category = {"Food", "Clothes", "Other"};
        for (int i = 0; i < n; i++) {
            System.out.print("\nTransaction ID: ");
            ids[i] = sc.next();
            for (int j = 0; j < 3; j++) {
                System.out.print(category[j] + " amount: ");
                items[i][j] = sc.nextDouble();
                amount[i] += items[i][j];
            }
        }
        System.out.println("\n--- CUSTOMER SUMMARY ---");
        for (int i = 0; i < n; i++) {
            System.out.print(ids[i] + ": ");
            for (int j = 0; j < 3; j++) System.out.print(category[j] + "=" + items[i][j] + " ");
            System.out.println("Total=" + amount[i]);
        }
        System.out.println("\nA. Bubble  B. Selection  C. Insertion  D. Merge");
        System.out.print("Choose sorting: ");
        char choice = sc.next().toUpperCase().charAt(0);
        System.out.print("1. Ascending  2. Descending: ");
        boolean asc = sc.nextInt() == 1;
        switch (choice) {
            case 'A': bubble(ids, amount, items, asc); break;
            case 'B': selection(ids, amount, items, asc); break;
            case 'C': insertion(ids, amount, items, asc); break;
            case 'D': mergeSort(ids, amount, items, 0, n - 1, asc); break;
            default: System.out.println("Invalid choice."); sc.close(); return;
        }
        System.out.println("\n--- SORTED TRANSACTIONS ---");
        for (int i = 0; i < n; i++)
            System.out.printf("%s - PHP %.2f%n", ids[i], amount[i]);
        sc.close();
    }
}
