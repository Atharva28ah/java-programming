package AlphaDSArray;
import java.util.*;

public class buyAndSellStock { // Fixed class name (Java naming convention)
    public static int buyAndSellStocks(int prices[]) {
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {
            if (buyPrice < prices[i]) { // Calculate profit if selling is possible
                int profit = prices[i] - buyPrice;
                maxProfit = Math.max(maxProfit, profit);
            } else {
                buyPrice = prices[i]; // Update buy price if a lower price is found
            }
        }

        return maxProfit; // Return max profit after checking all prices
    }

    public static void main(String[] args) {
        int prices[] = {7, 1, 5, 3, 6, 4};
        System.out.println("Max Profit: " + buyAndSellStocks(prices));
    }
}
