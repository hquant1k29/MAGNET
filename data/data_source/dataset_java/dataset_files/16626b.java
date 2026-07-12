public class GPTCloneBench  {

public static void main(String[] args)  {
	
    List<Object> list1 = Arrays.asList('A', 'B', 'C', 'D');
		
    List<Object> list2 = Arrays.asList('a', 'b', 'c');
		
    List<Object> list3 = Arrays.asList(1, 2, 3, 4);
		
    List<List<Object>> list = Arrays.asList(list1, list2, list3);
		
    CartesianIterable<Object> cartesianIterable = new CartesianIterable<>(list);
		
    cartesianIterable.forEach(System.out::println);
		

	}


}