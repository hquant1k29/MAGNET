public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    List < Character > characters = IntStream.rangeClosed('a', 'z').mapToObj(c -> (char)c).collect(Collectors.toList());
		    List<String> allStrings = new ArrayList<String>();
		
    characters.forEach(e1 -> characters.forEach(e2 -> characters.forEach(e3 -> characters.forEach(e4 ->
            allStrings.add("" + e1 + e2 + e3 + e4)))));
		    System.out.println(allStrings.size());
		

	}


}