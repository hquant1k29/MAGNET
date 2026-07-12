public class GPTCloneBench  {

public static void main(String args[])  {
	
    int largestSize = 4;
		
    int array [] =  {
		33, 55, 13, 46, 87, 42, 10, 34
		};
    int large [] = Arrays.copyOfRange(array, 0, largestSize);
		
    Arrays.sort(large);
		
    IntStream.range(largestSize, array.length)
             .filter(i -> array[i] > large[0])
             .forEach(i ->  {
		
                 large[0] = array[i];
			
                 Arrays.sort(large);
			
             
		});
		
    Arrays.stream(large).forEach(e -> System.out.println("Largest 5: " + e));
		
    System.out.println("Largest is: " + large[largestSize-1]);
		

	}


}