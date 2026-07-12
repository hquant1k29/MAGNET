public class GPTCloneBench  {

public static void main(String args[])  {
	
    int array [] =  {
		33, 55, 13, 46, 87, 42, 10, 34
		};
    Arrays.sort(array);
		
    IntStream.rangeClosed(1, 5)
             .map(i -> array[array.length - i])
             .forEach(e -> System.out.println("Largest 5: " + e));
		
    System.out.println("Largest is: " + array[array.length - 1]);
		

	}


}