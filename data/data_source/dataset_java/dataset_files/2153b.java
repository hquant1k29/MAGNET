public class GPTCloneBench  {

int findCombinationsCount (int amount, int coins [])  {
	
    if (coins.length == 1)  {
		
        return amount % coins [0] == 0 ? 1 : 0;
			
    
		} else  {
		
        int total = 0;
			
        int [] subCoins = arrayOfCoinsExceptTheLastOne (coins);
			
        for (int i = 0;
			
        i * coins [coins.length-1] <= amount;
			 ++ i)  {
			
            total += findCombinationsCount (amount - i * coins [coins.length-1], subCoins);
				
        
			}
        return total;
			
    
		}

	}


}