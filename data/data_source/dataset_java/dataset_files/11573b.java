public class GPTCloneBench  {

public int findCombinationsCount(int amount, int[] coins, int checkFromIndex)  {
	
    if (amount == 0)
        return 1;
		
    else if (amount < 0 || coins.length == checkFromIndex)
        return 0;
		
    else  {
		
        return Stream.of(
                findCombinationsCount(amount - coins[checkFromIndex], coins, checkFromIndex),
                findCombinationsCount(amount, coins, checkFromIndex + 1))
            .reduce(Integer::sum)
            .get();
			
    
		}

	}


}