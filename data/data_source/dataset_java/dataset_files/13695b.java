public class GPTCloneBench  {

public static int findArray(int[] array, int[] subArray)  {
	
    int index = IntStream.range(0, array.length-subArray.length+1)
                         .filter(i -> IntStream.range(0, subArray.length).allMatch(j -> array[i+j] == subArray[j]))
                         .findFirst().orElse(-1);
		
    return index;
		

	}


}