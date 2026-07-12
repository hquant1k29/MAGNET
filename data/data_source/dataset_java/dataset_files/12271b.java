public class GPTCloneBench  {

 public int tortoiseMoves()  {
	
    List<Integer> speedList = Arrays.asList(3, 3, 3, 3, 3, 1, 1, 1, -6, -6);
		
    return speedList.get(tGen() - 1);
		

	}


}