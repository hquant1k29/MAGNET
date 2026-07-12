public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    Integer n = Integer.parseInt (args [0]);
		
    Deque < Integer > dq = new LinkedList < Integer > ();
		
    while (System.in.available () > 0)  {
		
        dq.addFirst (System.in.read ());
			
    
		}
    while (dq.size () > n)  {
		
        dq.removeLast ();
			
    
		}
    System.out.println (dq.peekFirst ().toString ());
		

	}


}