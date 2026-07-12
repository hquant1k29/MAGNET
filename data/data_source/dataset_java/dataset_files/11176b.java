public class GPTCloneBench  {

public static int mode(int[][] arr)  {
	
    List<Integer> list = Arrays.stream(arr).flatMapToInt(Arrays::stream).boxed().collect(Collectors.toList());
		
    int[] vector = list.stream().mapToInt(i -> i).toArray();
		

	}


}