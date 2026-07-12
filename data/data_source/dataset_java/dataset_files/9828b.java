public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int n = Integer.parseInt (args [0]);
		
    ArrayDeque < Integer > q = new ArrayDeque < Integer > ();
		
    while (System.in.available () > 0)  {
		
        q.addLast (System.in.read ());
			
    
		}
    while (q.size () > n)  {
		
        q.removeFirst ();
			
    
		}
    System.out.println (q.peekFirst ().toString ());
		

	}


}