public class GPTCloneBench  {

int countCombinations (int total, int coins [], int startIndex)  {
	
    if (total == 0) return 1;
		
    else if (total < 0 || coins.length == startIndex) return 0;
		
    else  {
		
        int withFirstCoin = countCombinations (total - coins [startIndex], coins, startIndex);
			
        int withoutFirstCoin = countCombinations (total, coins, startIndex + 1);
			
        return withFirstCoin + withoutFirstCoin;
			
    
		}

	}


}