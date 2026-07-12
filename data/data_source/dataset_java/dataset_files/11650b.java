public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Integer n = Integer.parseInt (args [0]);
		
    List<Integer> intlist = new ArrayList<Integer>();
		    while (System.in.available() > 0) 
     {
		
        intlist.add(System.in.read());
			
    
		}    intlist.sort(null);
		    while (intlist.size() > n) 
     {
		
        intlist.remove(0);
			
    
		}
    System.out.println(intlist.get(0).toString());
		

	}


}