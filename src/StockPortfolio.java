import java.util.ArrayList;
public class StockPortfolio {
    private final ArrayList<Stock> stocks = new ArrayList<>();
    public void addStock(Stock stock) {
        stocks.add(stock);
    }
    public void printReport() {
        double totalValue = 0;
        System.out.println("\n--- Stock Report ---");
        for (Stock s : stocks) {
            double value = s.getStockValue();
            totalValue += value;
            System.out.println("Stock Name: " + s.getStockName() + " | Value: " + value );
        }
        System.out.println("---------------------");
        System.out.println("Total Stock Value: " + totalValue);
    }
}
