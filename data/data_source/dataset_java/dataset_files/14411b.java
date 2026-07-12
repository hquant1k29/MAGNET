public class GPTCloneBench  {

public static void main (String [] args)  {
	
    ArrayList<TreeSet<Object>> list = new ArrayList<>();
		
    list.add(new TreeSet<>(Arrays.asList('A', 'B', 'C', 'D')));
		
    list.add(new TreeSet<>(Arrays.asList('a', 'b', 'c', 'd')));
		
    list.add(new TreeSet<>(Arrays.asList(1, 2, 3, 4)));
		
    new CartesianIterable<>(list)
            .forEach(System.out::println);
		

	}


}