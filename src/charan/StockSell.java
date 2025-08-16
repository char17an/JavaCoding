package charan;

public class StockSell {

	    public int maxProfit(int[] prices) {
	        int least=0;
	        int large=0;
            int profit=0;

	        for(int i=1;i<prices.length;i++){
	         if(prices[i]<prices[0]){
	            least=i;
	         }
	}
	        System.out.println(prices[least]);
	
	for(int i=least+1;i<prices.length;i++){
	    if(prices[i]>prices[0]){
	        large=i;
	        break;
	    }
	}
	  System.out.println(prices[large]);
	if(least<large){
	     profit=prices[large]-prices[least];
	}
	return profit;
	    }

	    public static void main(String[] args) {
	    	
	    	int prices[]={7,1,5,3,6,4};
	        
	    StockSell obj=new StockSell();
	    int output=obj.maxProfit(prices);
	   
	    System.out.println(output);
	    }
}

