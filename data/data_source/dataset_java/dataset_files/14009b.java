public class GPTCloneBench  {

public static void main(String args[])  {
	
    int array[] =  {
		33, 55, 13, 46, 87, 42, 10, 34
		};
    Set<Integer> sortedSet = new TreeSet<>(Collections.reverseOrder());
		
    sortedSet.addAll(Arrays.stream(array).boxed().collect(Collectors.toList()));
		
    sortedSet.stream().limit(5).forEach(e -> System.out.println("Largest 5: " + e));
		
    System.out.println("Largest is: " + sortedSet.iterator().next());
		

	}


}