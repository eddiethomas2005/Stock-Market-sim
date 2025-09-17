package org.uob.a4;

/**
 * Represents a stock available in the trading system.
 * Contains information such as name, ticker symbol, price, and market trend.
 */
public class Stock {
    protected String name;
    protected String ticker;
    protected double price;
    protected double trend;


    public Stock(String name, String ticker, double startingPrice, double trend){
        this.name=name; this.ticker=ticker; this.price= startingPrice; this.trend=trend;
    }

    public String getName(){
        return name;
    }

    public double getPrice(){
        return price;
    }

    public String getTicker(){
        return ticker;
    }

    public double getTrend(){
        return trend;
    }

    public void setPrice(double price){
        this.price=price;
    }

    
    
    
   
    /**
     * Returns a string representation of the stock, including its name, ticker, and price.
     *
     * @return formatted string showing stock details
     */
    @Override
    public String toString() {
        return String.format("%s (%s): £%.2f", name, ticker, price);
    }
   
}