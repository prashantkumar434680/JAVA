class TwoDArray {

    static void display(int arr[][]) {
        int n;
        for (int i = 0; i < 6; i++) {
            if (i % 2 == 0)
                n = 3;
            else
                n = 4;
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void inserting(int arr[][]) {
        // Initialize array elements individually
        int[] row0 = {5, 6, 7};
        int[] row1 = {8, 9, 10, 11};
        int[] row2 = {12, 13, 14};
        int[] row3 = {15, 16, 17, 18};
        int[] row4 = {19, 20, 21};
        int[] row5 = {22,23,24,25};

        // Assign rows to the array
        arr[0] = row0;
        arr[1] = row1;
        arr[2] = row2;
        arr[3] = row3;
        arr[4] = row4;
        arr[5] = row5;
    }

    public static void main(String[] args) {
        int[][] arr = new int[6][];
        
        for (int i = 0; i < 6; i++) {
            if (i % 2 == 0)
                arr[i] = new int[3];
            else
                arr[i] = new int[4];
        }
        
        // Call methods to insert elements and display the array
        inserting(arr);
        display(arr);
    }
}
