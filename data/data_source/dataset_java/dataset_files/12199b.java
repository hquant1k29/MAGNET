public class GPTCloneBench  {

public static void main (String [] args)  {
	
 Set<String> set = new HashSet<>(Arrays.asList("Cat", "Mouse", "Dog"));
		
 List<String> list = new LinkedList<>(set);
		
 Collections.sort(list);
		
 System.out.println(list);
		

	}


}