public class GPTCloneBench  {

public static void main (String [] args)  {
	
    HashMap < Character, Integer > hm = new HashMap < Character, Integer > ();
		
    System.out.println ("Enter an String:");
		
    Scanner sc = new Scanner (System.in);
		
    String s1 = sc.nextLine ();
		
    for (int i = 0;
		
    i < s1.length ();
		 i ++)  {
		
        Character c = Character.valueOf (s1.charAt (i));
			
        if (! hm.containsKey (c))  {
			
            hm.put (c, (Integer) 1);
				
        
			} else  {
			
            hm.put (c, hm.get (c) + 1);
				
        
			}
    
		}
    System.out.println ("The Charecters are:" + hm);
		

	}


}