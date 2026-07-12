public class GPTCloneBench  {

 private static int findCombinationsCount (int amount, int coins [], int checkFromIndex)  {
	
    if(amount == 0)
        return 1;
		
    else if (amount < 0 || checkFromIndex == coins.length)
        return 0;
		
    return findCombinationsCount(amount - coins[checkFromIndex], coins, checkFromIndex) + 
           findCombinationsCount(amount, coins, checkFromIndex + 1);
		

	}


}