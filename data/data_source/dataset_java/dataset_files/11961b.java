public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    Integer n = Integer.parseInt (args [0]);
		
    ArrayDeque<Integer> ad = new ArrayDeque<>();
		
    while(System.in.available() > 0)  {
		
        ad.addFirst(System.in.readInt());
			
    
		}    while(ad.size() > n)  {
		
        ad.removeLast();
			
    
		}
    System.out.println(ad.peekFirst().toString());
		

	}


}