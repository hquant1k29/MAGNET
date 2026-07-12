public class GPTCloneBench  {

int findCombinationsCount (int amount, int coins [])  {
	
    if (coins.length == 1)  {
		
        return (amount % coins [0] == 0) ? 1 : 0;
			
    
		} else  {
		
        int total = 0;
			
        int [] subCoins = arrayOfCoinsExceptTheFirstOne (coins);
			
        int loopCounter = amount/coins[0];
			
        for (int i = 0;
			 i <= loopCounter;
			 i++)  {
			
            total += findCombinationsCount (amount - i * coins [0], subCoins);
				
        
			}
        return total;
			
    
		}

	}


}