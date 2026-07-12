public class GPTCloneBench  {

int findCombinationsCount (int amount, int coins [])  {
	
    if (coins.length == 1)  {
		
        int val = amount % coins [0];
			 
        return val == 0 ? 1 : 0;
			
    
		} else  {
		
        int total = 0;
			
        int [] subCoins = arrayOfCoinsExceptTheFirstOne (coins);
			
        int maxIterations = amount/coins[0];
			
        for (int i = 0;
			 i <= maxIterations;
			 ++ i)  {
			
            total += findCombinationsCount (amount - i * coins [0], subCoins);
				
        
			}
        return total;
			
    
		}

	}


}