public class GPTCloneBench  {

 public static int mode(int[][] arr)  {
	
    List<Integer> list = new ArrayList<>();
		
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        list.addAll(IntStream.of(arr[i]).boxed().collect(Collectors.toList()));
			
    
		}
    int[] vector = list.stream().mapToInt(i -> i).toArray();
		

	}


}