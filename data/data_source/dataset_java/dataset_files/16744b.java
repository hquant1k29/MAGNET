public class GPTCloneBench  {

public static void main (String args []) throws IOException  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    int length = Integer.parseInt(br.readLine());
		
    Set<Integer> sortedSet = new TreeSet<>();
		 
    for(int idx = 0 ;
		 idx < length ;
		 idx++) sortedSet.add(Integer.parseInt(br.readLine()));
		
    sortedSet.forEach(System.out::println);
		

	}


}