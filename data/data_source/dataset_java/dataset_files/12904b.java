public class GPTCloneBench  {

 public static int mode(int[][] arr)  {
	
    Set<Integer> list = new HashSet<>();
		
    for (int[] row : arr)  {
		
        for (int num : row)  {
			
            list.add(num);
				
        
			}
    
		}
    int[] vector = list.stream().mapToInt(i -> i).toArray();
		

	}


}