public class GPTCloneBench  {

 public int findCombinationsCount(int amount, int coins[], int checkFromIndex)  {
	
    if (amount == 0) 
        return 1;
		
    else if (amount < 0 || checkFromIndex == coins.length)
        return 0;
		
    int include = findCombinationsCount(amount-coins[checkFromIndex], coins, checkFromIndex);
		
    int exclude = findCombinationsCount(amount, coins, checkFromIndex+1);
		
    return include + exclude;
		

	}


}