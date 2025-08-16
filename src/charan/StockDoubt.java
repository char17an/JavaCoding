package charan;

class StockDoubt {
    public int maxProfit(int[] prices) {
        
        int least=prices[0];
        int profit=0;
        int lIndex=0,maxIndex=0;

        for(int i=0;i<prices.length;i++){
            if(prices[i]<least){
                least=prices[i];
                lIndex=i;
            }
        }
        System.out.println(least);
         
        int large=0;
        
        for(int j=lIndex+1;j<prices.length;j++){
            if(prices[j]>large){
                large=prices[j];
                maxIndex=j;
            }
        }
    System.out.println(large);     
    		if(lIndex<maxIndex)
    {
        profit=large-least;
    }
    return profit;
  }
    public static void main(String[] args) {
    	
    	int prices[]={2,4,1};
        
    StockDoubt obj=new StockDoubt();
    int output=obj.maxProfit(prices);
   
    System.out.println(output);
  }
}
	 

