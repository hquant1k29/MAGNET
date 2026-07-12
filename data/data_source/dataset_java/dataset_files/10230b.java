public class GPTCloneBench  {

public static void main (String [] args)  {
	
    List < Object > list1 = List.of('A', 'B', 'C', 'D');
		
    List < Object > list2 = List.of('a', 'b', 'c', 'd');
		
    List < Object > list3 = List.of(1, 2, 3, 4);
		
    CartesianIterable<Object> cartesianIterable = new CartesianIterable<>(
            List.of(list1, list2, list3)
    );
		
    cartesianIterable.forEach(System.out::println);
		

	}

}