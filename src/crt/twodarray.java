class twodarray {
    public static void main(String[] args) {
        int[][] numbers = { {10, 25, 30},{5, 40, 15},{20, 35, 50} };
        //System.out.println(numbers[1][2]); // Output: 15 (Row 1, Column 2)
        for (int i = 0; i < numbers.length; i++) { // Rows
            for (int j = 0; j < numbers[i].length; j++) { // Columns
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println(); // Move to next line
        }
    }
}