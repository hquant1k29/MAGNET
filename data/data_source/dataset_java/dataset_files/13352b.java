public class GPTCloneBench  {

public static void main(String args[])  {
	
    int array [] =  {
		33, 55, 13, 46, 87, 42, 10, 34
		};
    int largestSize = 4;
		
    List<Integer> large = Arrays.stream(array)
                                .boxed()
                                .sorted(Comparator.reverseOrder())
                                .limit(largestSize)
                                .collect(Collectors.toList());
		
    large.forEach(e -> System.out.println("Largest 5: " + e));
		
    System.out.println("Largest is: " + large.get(0));
		

	}


}