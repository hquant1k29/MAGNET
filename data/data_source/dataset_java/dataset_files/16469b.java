public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] numbers =  {
		9, 5, 4, 3, 2, 1, 34, 53
		};
    int limit = 4;
		
    java.util.stream.IntStream stream1 = java.util.Arrays.stream(numbers).filter(n -> n <= limit);
		
    java.util.stream.IntStream stream2 = java.util.Arrays.stream(numbers).filter(n -> n > limit);
		
    stream1.forEach(e -> System.out.println("B = " + e));
		
    stream2.forEach(e -> System.out.println("C = " + e));
		

	}


}