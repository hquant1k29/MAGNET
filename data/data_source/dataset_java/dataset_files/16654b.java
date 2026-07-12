public class GPTCloneBench  {

 public static int mode(int[][] arr)  {
	
    ArrayList<Integer> list = new ArrayList<>();
		
    for (int[] ints : arr)  {
		
        for (int anInt : ints)  {
			
            list.add(anInt);
				
        
			}
    
		}
    return list.stream().reduce((a, b) -> b).orElse(0);
		

	}


}