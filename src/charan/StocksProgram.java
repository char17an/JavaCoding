package charan;

public class StocksProgram {

	public int maxProfit(int[] prices) {
        int least=0;
        int profit=0;

        for(int i=1;i<prices.length;i++){
         if(prices[i]<prices[0]){
            least=i;
         }
}
       int large=least;
        for(int i=least+1;i<prices.length;i++){
         if(prices[i]>prices[large]){
          large=i;
        
    }
}
      if(least<large){
       profit=prices[large]-prices[least];
}
       return profit;
    }
	public static void main(String[] args) {
    	
    	int prices[]={7,1,5,3,6,4};
        
    StocksProgram obj=new StocksProgram();
    int output=obj.maxProfit(prices);
   
    System.out.println(output);
	}
}




