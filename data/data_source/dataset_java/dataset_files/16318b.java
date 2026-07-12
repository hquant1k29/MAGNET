public class GPTCloneBench  {

 public static void main (String...a)  {
	
    System.out.print ("Enter the String:");
		
    Scanner sc = new Scanner (System.in);
		
    String st = sc.nextLine ();
		
    Map<Character, Integer> map = new HashMap<Character, Integer>();
		
    for (int i = 0;
		 i < st.length ();
		 i++) {
		
        char ch = st.charAt (i);
			
        //Check if the character already exists in the map
       if (map.containsKey(ch))  {
			
            int count = map.get (ch);
				
            map.put (ch, ++count);
				
            //Put the character and the incremented count in the Map
        
			}
        else  {
			
            //If the character does not exist, put it and make the count as 1
            map.put (ch, 1);
				
        
			}
    
		}
    for (Map.Entry entry : map.entrySet ())  {
		
        System.out.print (entry.getKey () + "" + entry.getValue ());
			
    
		}

	}


}