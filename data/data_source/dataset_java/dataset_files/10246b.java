public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] numbers =  {
		33, 55, 13, 46, 87, 42, 10, 34, 43, 56
		};
    IntStream sortedNumbers = Arrays.stream(numbers).sorted();
		
    int[] largestNumbers = sortedNumbers.limit(5).toArray();
		
    System.out.println("Largest 5 is: " + Arrays.toString(largestNumbers));
		

	}


}