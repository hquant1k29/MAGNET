public class GPTCloneBench  {

 public static int mode(int[][] arr)  {
	
    ArrayList<Integer> list = new ArrayList<>();
		
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        list.addAll(Arrays.stream(arr[i]).boxed().collect(Collectors.toList()));
			
    
		}
    int[] vector = list.stream().mapToInt(Integer::intValue).toArray();
		

	}


}