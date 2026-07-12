public class GPTCloneBench  {

 public int tortoiseMoves()  {
	
    Map<Integer, Integer> speedMap = new HashMap<>();
		
    for (int i = 1;
		 i <= 5;
		 i++) speedMap.put(i, 3);
		
    for (int i = 6;
		 i <= 8;
		 i++) speedMap.put(i, 1);
		
    for (int i = 9;
		 i <= 10;
		 i++) speedMap.put(i, -6);
		
    return speedMap.getOrDefault(tGen(), 0);
		

	}


}