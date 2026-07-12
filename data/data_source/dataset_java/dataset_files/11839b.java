public class GPTCloneBench  {

 public static int mode(int[][] arr)  {
	
    List<Integer> list = Arrays.stream(arr).flatMapToInt(Arrays::stream).boxed().collect(Collectors.toList());
		
    int[] vector = new int[list.size()];
		
    int index = 0;
		
    for (Integer i : list)  {
		
        vector[index++] = i;
			
    
		}

	}


}