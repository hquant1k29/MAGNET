public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] data =  {
		9, 5, 4, 3, 2, 1, 34, 53
		};
    int target = 4;
		
    java.util.Arrays.stream(data)
            .filter(n -> n <= target)
            .sorted()
            .forEach(n -> System.out.println("B = " + n));
		
    java.util.Arrays.stream(data)
            .filter(n -> n > target)
            .sorted()
            .forEach(n -> System.out.println("C = " + n));
		

	}


}