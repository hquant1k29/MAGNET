public class GPTCloneBench  {

 int findCombinationsCount (int amount, int coins [], int checkFromIndex)  {
	
    if (amount == 0) return 1;
		
    else if (amount < 0 || coins.length == checkFromIndex) return 0;
		
    else  {
		
        int includeCurrentCoin = findCombinationsCount (amount - coins [checkFromIndex], coins, checkFromIndex);
			
        int excludeCurrentCoin = findCombinationsCount (amount, coins, checkFromIndex + 1);
			
        return includeCurrentCoin + excludeCurrentCoin;
			
    
		}

	}


}