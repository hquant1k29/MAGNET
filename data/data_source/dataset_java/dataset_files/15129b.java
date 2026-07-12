public class GPTCloneBench  {

public static int findArray(int[] array, int[] subArray)  {
	
    List<Integer> list = Arrays.stream(array).boxed().collect(Collectors.toList());
		
    List<Integer> sublist = Arrays.stream(subArray).boxed().collect(Collectors.toList());
		
    return list.indexOf(sublist.get(0));
		

	}


}