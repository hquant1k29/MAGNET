public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int firstArray[] =  {
		33, 55, 13, 46, 87, 42, 10, 34, 43, 56
		};
    int sortedArray[] = sortArray(firstArray);
		
    System.out.println("Largest 5 is: " + Arrays.toString(Arrays.copyOfRange(sortedArray, sortedArray.length - 5, sortedArray.length)));
		

	}


}