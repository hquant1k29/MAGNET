public class GPTCloneBench  {

public static void main (String args []) throws Exception  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("enter size of the array");
		
    int l = Integer.parseInt (br.readLine ());
		
    Set<Integer> a = new TreeSet<>();
		
    for (int i = 0;
		 i < l;
		 i ++)  {
		
        System.out.println ("enter an element");
			
        int el = Integer.parseInt (br.readLine ());
			
        a.add(el);
			
    
		}
    a.forEach(System.out::println);
		

	}


}