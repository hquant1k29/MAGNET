public class GPTCloneBench  {

 public static int mode(int[][] arr)  {
	
    List<Integer> list = new ArrayList<>();
		
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        for (int j = 0;
			 j < arr[i].length;
			 j++)  {
			
            list.add(arr[i][j]);
				
        
			}
    
		}
    int[] vector = list.stream().mapToInt(Integer::intValue).toArray();
		

	}


}