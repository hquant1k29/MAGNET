public class GPTCloneBench  {

public static void main(String[] args) {
	
    int[] array =  {
		33, 55, 13, 46, 87, 42, 10, 34, 43, 56
		};
    IntStream stream = Arrays.stream(array).sorted().skip(5);
		
    System.out.println("Largest 5 is: " + Arrays.toString(stream.toArray()));
		

	}


}