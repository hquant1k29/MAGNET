public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    String ch;
		
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
    System.out.print ("Enter the Statement:");
		
    ch = br.readLine ();
		    Map<Character, Integer> charCountMap = new HashMap<>();
		    for(int i = 0;
		 i < ch.length();
		 i++)  {
		
        char c = ch.charAt(i);
			
        if(Character.isLetter(c))  {
			
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
				
        
			}
    
		}    for(Map.Entry<Character, Integer> entry: charCountMap.entrySet())  {
		
        System.out.println(entry.getKey() + " " + entry.getValue() + " Times");
			
    
		}

	} 


}