public class GPTCloneBench  {

 public int tortoiseMoves()  {
	
    TreeMap<Integer, Integer> speedMap = new TreeMap<>();
		
    speedMap.put(5, 3);
		
    speedMap.put(8, 1);
		
    speedMap.put(10, -6);
		
    return speedMap.floorEntry(tGen()).getValue();
		

	}


}