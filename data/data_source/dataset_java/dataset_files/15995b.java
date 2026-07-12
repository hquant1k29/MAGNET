public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    int[] tempArr = Arrays.stream(arr).distinct().toArray();
		
    return Arrays.copyOf(tempArr, tempArr.length);
		

	}


}