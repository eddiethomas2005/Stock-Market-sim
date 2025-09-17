package org.uob.a4;

/**
 * Represents a stock that has been delisted from the market.
 * Extends the {@code Stock} class and adds delisting-related state.
 */
public class DelistedStock extends Stock{
    
    private int delistedTick;
    private boolean delisted;


    public DelistedStock(String name, String ticker, double delistedPrice, double trend){
        super(name,ticker,delistedPrice,trend);
        this.delisted=false;
        
    }

    public void delistStock(int currentTick){
        if(!this.isDelisted()){
            delistedTick=currentTick;
            delisted=true;
        }
    }

    public boolean isDelisted(){
        return delisted;
    }

    public int getDelistedTick(){
        return delistedTick;
    }
}