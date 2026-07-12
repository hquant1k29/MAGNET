public class GPTCloneBench  {

public static void main (String [] args)  {
	
	HashMap < Character, Integer > list = new HashMap < Character, Integer > ();
		
	System.out.println ("Enter an String:");
		
	Scanner x = new Scanner (System.in);
		
	String input = x.nextLine ();
		
	for (int i = 0;
		
	i < input.length ();
		 i ++)  {
		
		if (! list.containsKey (input.charAt (i)))  {
			
			list.put (input.charAt (i), (Integer) 1);
				
		
			} else  {
			
			list.put (input.charAt (i), list.get (input.charAt (i)) + 1);
				
		
			}
	
		}
	System.out.println ("The Charecters are:" + list);
		

	}


}