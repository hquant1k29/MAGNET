public class GPTCloneBench  {

 int findCombinationsCount (int amount, int coins [], int checkFromIndex)  {
	
    if (amount == 0) return 1;
		
    else if (amount < 0 || coins.length == checkFromIndex) return 0;
		
    else  {
		
        int withFirstCoinAmount = findCombinationsCount (amount - coins [checkFromIndex], coins, checkFromIndex);
			
        int withoutFirstCoinAmount = findCombinationsCount (amount, coins, checkFromIndex + 1);
			
        return withFirstCoinAmount + withoutFirstCoinAmount;
			
    
		}

	}


}