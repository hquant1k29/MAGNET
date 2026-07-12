public class GPTCloneBench  {

public static void main (String [] args)  {
	
	HashMap < Character, Integer > chars = new HashMap < Character, Integer > ();
		
	System.out.println ("Enter an String:");
		
	Scanner scan = new Scanner (System.in);
		
	String str = scan.nextLine ();
		
	for (int i = 0;
		
	i < str.length ();
		 i ++)  {
		
		if (! chars.containsKey (str.charAt (i)))  {
			
			chars.put (str.charAt (i), (Integer) 1);
				
		
			} else  {
			
			chars.put (str.charAt (i), chars.get (str.charAt (i)) + 1);
				
		
			}
	
		}
	System.out.println ("The Charecters are:" + chars);
		

	}


}