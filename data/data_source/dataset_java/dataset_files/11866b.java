public class GPTCloneBench  {

public int tortoiseMoves ()  {
	
    Map<Integer, Integer> movesMap = new HashMap<Integer, Integer>() {
		
         {
			
            for (int i = 1;
				 i <= 5;
				 i++)
                put(i,3);
				
            for (int i = 6;
				 i <= 8;
				 i++)
                put(i,1);
				
            for (int i = 9;
				 i <= 10;
				 i++)
                put(i,-6);
				
        
			}
		};
    return movesMap.get(tGen());
		

	}


}