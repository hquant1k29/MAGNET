public class GPTCloneBench  {

 public static void main (String...a)  {
	
    System.out.print ("Enter the String:");
		
    Scanner sc = new Scanner (System.in);
		
    String st = sc.nextLine ();
		
    Map<Character, Integer> map = new HashMap<>();
		
    for (int i = 0;
		 i < st.length ();
		 i++)  {
		  
        //Checking whether the map contains the character 'st.charAt(i)'
        if (map.containsKey(st.charAt(i)))  {
			
            int count = map.get(st.charAt(i));
				
            map.put(st.charAt(i), ++count);
				
            //Put the character 'st.charAt (i)' and the incremented count in the Map
        
			} else  {
			    
            //If the character does not exist, put it and make the count as 1
            map.put(st.charAt(i), 1);
				
        
			}
    
		}
    for (Map.Entry entry: map.entrySet())  {
		
        System.out.print(entry.getKey() + "" + entry.getValue());
			
    
		}

	}


}