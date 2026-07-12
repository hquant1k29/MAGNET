public class GPTCloneBench  {

int findCombinationsCount (int amount, int coins [])  {
	
    if (coins.length == 1)  {
		
        return amount % coins [0] == 0 ? 1 : 0;
			
    
		} else  {
		
        int total = 0;
			
        int [] subCoins = arrayOfCoinsExceptTheLargestOne (coins);
			
        int maxCoin = coins[0];
			
        for (int i=1;
			 i<coins.length;
			i++)  {
			
            if (coins[i] > maxCoin)  {
				
                maxCoin = coins[i];
					
            
				}
        
			}
        for (int i = 0;
			
        i * maxCoin <= amount;
			 ++ i)  {
			
            total += findCombinationsCount (amount - i * maxCoin, subCoins);
				
        
			}
        return total;
			
    
		}

	}


}