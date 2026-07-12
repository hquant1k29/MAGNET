public class GPTCloneBench  {

public static void main (String [] args)  {
	
    List < Object > list1 = Arrays.asList ('A', 'B', 'C', 'D');
		
    List < Object > list2 = Arrays.asList ('a', 'b', 'c', 'd');
		
    List < Object > list3 = Arrays.asList (1, 2, 3, 4);
		
    List < List < Object > > llo = Arrays.asList(list1, list2, list3);
		
    CartesianIterable < Object > ci = new CartesianIterable < Object > (llo);
		
    ci.forEach(System.out::println);
		

	}


}