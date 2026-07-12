public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Integer n = Integer.parseInt (args [0]);
		
    TreeSet<Integer> ts = new TreeSet<>();
		
    while (System.in.available() > 0)
     {
		
        ts.add(System.in.readInt());
			
    
		}
    while (ts.size() > n)
     {
		
        ts.pollFirst();
			
    
		}
    System.out.println(ts.first().toString());
		

	}


}