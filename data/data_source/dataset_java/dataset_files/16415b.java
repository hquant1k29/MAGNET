public class GPTCloneBench  {

 public static int mode(int[][] arr)  {
	
    ArrayList<Integer> list = new ArrayList<>();
		
    Arrays.stream(arr).forEach(i -> list.addAll(Arrays.stream(i).boxed().collect(Collectors.toList())));
		
    int[] vector = list.stream().mapToInt(Integer::intValue).toArray();
		

	}


}