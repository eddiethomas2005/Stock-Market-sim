package org.uob.a4;

import java.io.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;


/**
 * The {@code Terminal} class handles the core simulation logic for the stock trading program.
 * It manages commands, portfolio actions, stock price updates, and file I/O for saving/loading stock data.
 *
 * Supported commands include: buy, sell, delist, help, view, portfolio, history, graph, load, save, and tick.
 */
public class Terminal {
    
    private Portfolio user;
    private HashMap<String,Stock> stocks; 
    private HashMap<String, ArrayList<Double>> priceHistory;
    private HashMap<String,Double> alerts;
    private int count=0;

    private String[] topics ={ "buy", "sell", "delist", "help", "view", "portfolio", "history", "graph", "load", "save" ,"tick","t","alert","sma","stoploss","takeprofit"};

    public Terminal(){
        user = new Portfolio("Default");
        stocks = new HashMap<>();
        priceHistory = new HashMap<>();
        alerts=new HashMap<>();
    }

    public Terminal(String name){
        user = new Portfolio(name);
        stocks = new HashMap<>();
        priceHistory = new HashMap<>();
        alerts=new HashMap<>();
    }

    public String start(){
        return "LOADING TRADING TERMINAL FOR Default =======\n";
    }

    public String executeCommand(String[] command){
        int length = command.length;
        int i ;
        for(i=0 ; i<topics.length;i++){
            if(topics[i].equals(command[0]))
                break;
            
        }
        
        switch(i+1){
            case 1:
                return buy(command);
            case 2:
                return sell(command);
            case 3:
                return delist(command);
            case 4:
                return help(command);
            case 5:
                return view(command);
            case 6:
                return portfolio(command);
            case 7:
                return history(command);
            case 8:
                return graph(command);
            case 9:
                return load(command);
            case 10:
                return save(command);
            case 11:
                return tick(command);
            case 12:
                return tick(command);
            case 13:
                return alert(command);
            case 14:
                return sma(command);
            case 15:
                return stopLoss(command);
            case 16:
                return takeProfit(command);
            default:
                return "Invalid command";
            
        }
    }

    
    public String buy(String[] command){
        String ticker = command[1].toUpperCase();
        if(stocks.containsKey(ticker)){
            Stock activeStock = stocks.get(ticker);
            try{
                user.buyStock(activeStock,Double.valueOf(command[2]));
            }
            catch(IllegalArgumentException e){
                return e.getMessage();
            }
            catch(RuntimeException e){
                return e.getMessage();
            }
        }

        
        
        
        return "Stock does'nt exist";
    }

    public String sell(String[] command){
        String ticker = command[1].toUpperCase();
        if(user.getOwnedStock().containsKey(ticker)){
            Stock activeStock = stocks.get(ticker);
            try{
                user.sellStock(activeStock,Double.valueOf(command[2]));
            }
            catch(IllegalArgumentException e){
                return e.getMessage();
            }
            catch(RuntimeException e){
                return e.getMessage();
            }
            
        }
        return "This stock doesn't exist :";
    }

    public String delist(String[] command){ // figure out what DelistedStock class purpose is
        String ticker = command[1].toUpperCase();
        if(stocks.containsKey(ticker)) {
            Stock stock = stocks.get(ticker);
            String name = stock.getName();
            String tick = stock.getTicker();
             
            if(user.getOwnedStock().containsKey(ticker))
                user.sellStock(stock,user.getOwnedStock().get(tick).getAmount());
            stocks.remove(ticker);
            return "Delisted "+name;
        }
        return "Stock doesn't exist :";
    }

    public String help(String[] command){
        
        String[] instructions = {"Instruction is: buy <ticker> <amount>","Instruction is: sell <ticker> <amount>","Instruction is: delist <ticker>","Instruction is: help or help <topic>","Instruction is: view or view <stock>","Instruction is: portfolio","Instruction is: history <ticker>","Instruction is: graph <ticker>","Instruction is: load <filename>","Instruction is: save <filename>","Instruction is: tick t or <enter>","Instruction is: tick t or <enter>","Instruction is: alert <ticker> <price>","Instruction is: sma <ticker>"};
            
    
        if(command[1].equals("")){
            return "Please use: help <topic> for more information. Possible topics are: buy, sell, delist, help, view, portfolio, history, graphy, load, save, tick ,t ,end, alert, sma , stoploss and takeprofit";
        }
        else if(command[2].equals("")){
            for(int i = 0;i<topics.length;i++){
                if(topics[i].equals(command[1]))
                    return instructions[i];
            }
        }
        else{
            return "Invalid Command :";
        }
        return "Invalid Command :";
    }

    public String view(String[] command){
        Collection<Stock> collection = stocks.values();
        String solution ="";
        if(command[1].equals(solution)){
            for(Stock s : collection){
                String temp = String.format("%s (%s): $%.2f",s.getName(),s.getTicker(),s.getPrice());
                solution +=temp+"\n";
            }
            return solution;
        }
        else if(command[2].equals(solution)){
            for(Stock s : collection){
                if(s.getTicker().equals(command[1].toUpperCase()))
                    return String.format("%s (%s): $%.2f",s.getName(),s.getTicker(),s.getPrice());
            }
        }
        
        return "Invalid Command :";
        
    }

    public String portfolio(String[] command){
        Collection<OwnedStock> collection = user.getOwnedStock().values();
        String solution = "Portfolio: "+user.getName()+"\n" ;
        String balance = String.format("$%.2f",user.getBalance());
        solution +="Balance: "+balance+"\n";
        solution += "OwnedStocks: \n";
        for(OwnedStock s : collection){
            String message = String.format("%s (%s): $%.2f | Owned: %.2f shares | Total Value: $%.2f",s.getName(),s.getTicker(),s.getPrice(),s.getAmount(),s.getAmount()*s.getPrice());
            solution +=message+"\n";
            }
        return solution;
        
    }

    public  String history(String[] command){
        String ticker = command[1].toUpperCase();
        if(command[2].equals("")){
            if(stocks.containsKey(ticker)){
                ArrayList<Double> list = priceHistory.get(ticker);
                String solution = "[";
                for(double d :list){
                    solution+=d+",";
                }
                if (!solution.isEmpty()) {
                    solution = solution.substring(0, solution.length() - 1) + "]";
                }
                return solution;
            }
            else
                return "Stock doesn't exist : ";
        }
        return "Invalid Command : ";
    }

    public String graph(String[] command){
        ArrayList<Double> list = priceHistory.get(command[1].toUpperCase());
        if(list==null){
            return "no data";
        }
        double alpha = 0;
        String solution="";
        for(double d : list){
            if(alpha<d)
                alpha=d;
        }
        
        for(double ele : list){
            int count =(int)Math.round(ele/alpha*40);
            String temp="";
            for(int i = 0 ;i<count;i++){
                temp+="#";
            }
            solution+=temp+"\n";
        }
        return solution+String.format("0                   %.2f                   %.2f",alpha/2,alpha);
    }

    public String load(String[] command){
        try(BufferedReader br = new BufferedReader(new FileReader(command[1]))){
            String line;
            while((line=br.readLine())!=null){
                String[] data = line.split(",");
                double price =Double.parseDouble(data[2]);
                double trend = Double.parseDouble(data[3]);
                Stock s = new Stock(data[1],data[0],price,trend);
                stocks.put(data[0],s);
                ArrayList<Double> aList = new ArrayList<>();
                aList.add(price);
                priceHistory.put(data[0],aList);
            }
        }
        catch(IOException e){
            return "Error loading stock data: ";
        }
        return "File loaded successfully";
    }

    public String save(String[] command){
        try(PrintWriter pw = new PrintWriter(new FileWriter(command[1]))){
            Collection<Stock> collection = stocks.values();
            for(Stock s : collection){
                pw.println(s.getTicker()+","+s.getName()+","+s.getPrice()+","+s.getTrend());
            }
        }
            catch(IOException e){
                return e.getMessage();
            }
        return "File saved successfully";
        }

    public String tick(String[] command){
        count++;
        Collection<Stock> sCollection = stocks.values();
        HashMap<String,OwnedStock> owned = user.getOwnedStock();
        for(Stock s : sCollection){
            double newPrice = gbm(s.getPrice(),s.getTrend());
            if(alerts.containsKey(s.getTicker())){
                double alertPrice = alerts.get(s.getTicker());
                if((newPrice>=alertPrice&&s.getPrice()<=alertPrice)||(newPrice<=alertPrice&&s.getPrice()>=alertPrice))
                    System.out.println(String.format("%s has moved past your alert of $%.2f",s.getTicker(),alertPrice));
            }
            
            s.setPrice(newPrice);
            
            priceHistory.get(s.getTicker()).add(newPrice);
            if(owned.containsKey(s.getTicker())){
                owned.get(s.getTicker()).setPrice(newPrice);
            }

            if(alerts.containsKey(s.getTicker()+"stoploss")&&newPrice<=alerts.get(s.getTicker()+"stoploss")){
                OwnedStock os = user.getOwnedStock().get(s.getTicker());
                String[] sellWords = {"sell",os.getTicker(),String.valueOf(os.getAmount())};
                System.out.println(String.format("%s stoploss hit sold at $%.2f",s.getTicker(),newPrice)+"\n"+sell(sellWords));
                alerts.remove(s.getTicker()+"stoploss");
            }
            else if(alerts.containsKey(s.getTicker()+"takeprofit")&&newPrice>=alerts.get(s.getTicker()+"takeprofit")){
                OwnedStock os = user.getOwnedStock().get(s.getTicker());
                String[] sellWords = {"sell",os.getTicker(),String.valueOf(os.getAmount())};
                System.out.println(String.format("%s takeprofit hit sold at $%.2f",s.getTicker(),newPrice)+"\n"+sell(sellWords));
                alerts.remove(s.getTicker()+"takeprofit");
            }
        }
        return count+": Tick passed. Simulation updated.";
    }

    public static double gbm(double price,double trend){ //geometric browian motion
        Random random = new Random();
        
        double mu = trend * 0.02; //scale the trend to how much you want in a daily movve
        double time = 1.0; //one day of price action
        double sigma = 0.03;//this will scale the random noise to the program
        double z = random.nextGaussian();//this generates a random number using the nomral distribution


        double part1 = mu-(sigma*sigma*0.5);//adds the trend
        double part2 = sigma*Math.sqrt(time)*z;//adds randomness
        double solution = price*Math.exp(part1+part2);
        return solution;

        
            
    }
    public String alert(String[] command){
        String ticker = command[1].toUpperCase();
        if(stocks.containsKey(ticker)){
            alerts.put(ticker,Double.valueOf(command[2]));
            return String.format("Alert for %s placed at $%.2f",ticker,Double.valueOf(command[2]));
        }
        return "Stock not found";
    }

    public String sma(String[] command){
        if(priceHistory.containsKey(command[1].toUpperCase())){
            int n = 7;

            ArrayList<Double> prices = priceHistory.get(command[1].toUpperCase()) ;
            if(prices.size()<n){
                return "not enough data";
            }
            List<Double> sub=prices.subList(Math.max(0, prices.size() - n), prices.size());
            double sum = 0;
            for(double d :sub ){
                sum+=d;
            }
            sum/=7;
            return String.format("7day SMA for <%s> : $%.2f",command[1].toUpperCase(),sum);
        }
        return "Stock doesn't exist";
    }

    public String stopLoss(String[] command){
        String ticker = command[1].toUpperCase();
        if(user.getOwnedStock().containsKey(ticker)){
            alerts.put(ticker+"stoploss",Double.valueOf(command[2]));
            return String.format("Stop loss for %s placed at $%.2f",ticker,Double.valueOf(command[2]));
        }
        
        return "Invalid command:";
    }

    public String takeProfit(String[] command){
        String ticker = command[1].toUpperCase();
         if(user.getOwnedStock().containsKey(ticker)){
            alerts.put(ticker+"takeprofit",Double.valueOf(command[2]));
            return String.format("take profit for %s placed at $%.2f",ticker,Double.valueOf(command[2]));
        }
        return "Invalid command:";
    }

    }



