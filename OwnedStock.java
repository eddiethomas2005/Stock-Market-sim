package org.uob.a4;

/**
 * Represents a stock currently owned in a portfolio.
 * Extends {@code Stock} by adding an owned amount and related operations.
 */
public class OwnedStock extends Stock{
    private double amount;


    public OwnedStock(String name, String ticker, double startingPrice, double trend, double amount){
        super(name,ticker,startingPrice,trend);
        this.amount=amount;
    }

    public double getAmount(){
        return amount;
    }
    
    public void buyStock(double amount){
        this.amount+=amount;
    }
    public void sellStock(double amount){
        this.amount-=amount;
    }
    
    public double getTotalValue(){
        return amount*this.price;
    }
    

    /**
     * Returns a string representation of the owned stock, including
     * the number of shares owned and total value.
     *
     * @return string description of the stock and ownership
     */
    @Override
    public String toString() {
        return super.toString()
            + String.format(" | Owned: %.2f shares | Total Value: $%.2f", amount, getTotalValue());
    }
}