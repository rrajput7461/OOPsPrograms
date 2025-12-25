public class Stock {

    private final String stockName;
    private final int numberOfShares;
    private final double sharePrice;

    public Stock(String stockName, int numberOfShares, double sharePrice) {
        this.stockName = stockName;
        this.numberOfShares = numberOfShares;
        this.sharePrice = sharePrice;
    }
    public double getStockValue() {
        return numberOfShares * sharePrice;
    }
    public String getStockName() {
        return stockName;
    }
}
