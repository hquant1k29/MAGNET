public class GPTCloneBench  {

public static void main(String args[])  {
	
    int array [] =  {
		33, 55, 13, 46, 87, 42, 10, 34
		};
    List<Integer> large = Arrays.stream(array)
                                .boxed()
                                .collect(Collectors.toList());
		
    large.sort(Comparator.reverseOrder());
		
    large.subList(0, 5).forEach(e -> System.out.println("Largest 5: " + e));
		
    System.out.println("Largest is: " + large.get(0));
		

	}


}