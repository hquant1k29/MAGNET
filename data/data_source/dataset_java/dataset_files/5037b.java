public class GPTCloneBench  {

int combinationCount (int amount, int coins [], int checkToIndex)  {
	
    if (amount == 0) return 1;
		
    else if (amount < 0 || coins.length == checkToIndex) return 0;
		
    else  {
		
        int withLastCoin = combinationCount (amount - coins [checkToIndex], coins, checkToIndex);
			
        int withoutLastCoin = combinationCount (amount, coins, checkToIndex - 1);
			
        return withLastCoin + withoutLastCoin;
			
    
		}

	}


}