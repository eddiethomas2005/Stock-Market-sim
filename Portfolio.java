package org.uob.a4;

import java.util.HashMap;
import java.util.Map;
import java.util.Collection;
/**
 * Represents a user's stock portfolio.
 * Manages owned stocks, balance, and buy/sell operations.
 */
public class Portfolio {
    private static final double INITBAL = 100000;
    private String name;
    private double balance;
    private HashMap<String,OwnedStock> ownedStocks;

    public Portfolio(String name){
        this.name=name;
        this.balance = INITBAL;
        this.ownedStocks = new HashMap<>();
    }

    public String getName(){
        return name;
    }

    public double getBalance(){
        return balance;
    }

    public HashMap<String, OwnedStock> getOwnedStock(){
        return ownedStocks;
    }

    public void buyStock(Stock stock,double amount){ 
        if(amount*stock.getPrice()<=this.getBalance()){ //first it checks if user can afford the stock
            
            if(getOwnedStock().containsKey(stock.getTicker())){//case if user already owns the stock
                getOwnedStock().get(stock.getTicker()).buyStock(amount);
                balance-= stock.getPrice()*amount;
                String message =String.format("Bought %s (%s): $%.2f",stock.getName(),stock.getTicker(),stock.getPrice());
                throw new RuntimeException(message);
                
            }
            else{
                OwnedStock activeStock = new OwnedStock(stock.getName(),stock.getTicker(),stock.getPrice(),stock.getTrend(),amount);
                ownedStocks.put(stock.getTicker(),activeStock);
                balance-= stock.getPrice()*amount;
                String message =String.format("Bought %s (%s): $%.2f",stock.getName(),stock.getTicker(),stock.getPrice());
                throw new RuntimeException(message);
            }
                
            
        }
        else
            throw new IllegalArgumentException("You can't afford this quantity of "+stock.getName());
        
    }

    public void sellStock(Stock stock, double amount){
       if(this.getOwnedStock().containsKey(stock.getTicker())){//check if stock is owned
           OwnedStock activeStock = this.getOwnedStock().get(stock.getTicker());
           if(activeStock.getAmount()>= amount){
               activeStock.sellStock(amount);
               balance+=amount*activeStock.getPrice();
               String message =String.format("Sold %s (%s): $%.2f",stock.getName(),stock.getTicker(),stock.getPrice());
               checkZeroStock();
               throw new RuntimeException(message);
               
               
           }
           else
               throw new IllegalArgumentException("You don't own this quantity of "+stock.getName());
       }
        else 
           throw new IllegalArgumentException("You don't own "+stock.getName());
           
    }

    public void checkZeroStock(){
        Collection<OwnedStock> portfolio =this.ownedStocks.values();
        for(OwnedStock stock : portfolio ){
            if(stock.getAmount()==0)
               this.ownedStocks.remove(stock.getTicker());
            
        }
    }
   
    /**
     * Returns a formatted string representation of the portfolio,
     * including balance and owned stocks.
     *
     * @return string description of the portfolio
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Portfolio: ").append(name).append("\n");
        sb.append("Balance: $").append(String.format("%.2f", balance)).append("\n");
        sb.append("Owned Stocks:\n");
    
        if (ownedStocks.isEmpty()) {
            sb.append("  None\n");
        } else {
             for (Map.Entry<String, OwnedStock> entry : ownedStocks.entrySet()) {
                sb.append("  ").append(entry.getValue().toString()).append("\n");
            }
        }
    
        return sb.toString();
    }
}