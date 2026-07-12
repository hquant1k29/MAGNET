public class GPTCloneBench  {

 
public void shuffle(int numberOfCards)  {
	
    int j;
		
    Random randGen = new Random();
		
    for (int i = 0;
		 i < numberOfCards;
		 i++)  {
		
      j = randGen.nextInt(protoDeck.length - i) + i;
			      Card temp = deck[i];
			
      int shiftPos = j;
			
      while (shiftPos > i)  {
			
        deck[shiftPos] = deck[shiftPos - 1];
				
        shiftPos--;
				
      
			}
      deck[i] = deck[j];
			
      deck[j] = temp;
			
    
		}

	}


}