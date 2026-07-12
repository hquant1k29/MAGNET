public class GPTCloneBench  {

 int findCombinationsCount (int amount, int coins [], int checkFromIndex)  {
	
    if (amount == 0) return 1;
		
    else if (amount < 0 || coins.length == checkFromIndex) return 0;
		
    else  {
		
        int countByIndcluding = findCombinationsCount (amount - coins [checkFromIndex], coins, checkFromIndex);
			
        int countByExcluding = findCombinationsCount (amount, coins, checkFromIndex + 1);
			
        return countByIndcluding + countByExcluding;
			
    
		}

	}


}