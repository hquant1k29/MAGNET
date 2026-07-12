public class GPTCloneBench  {

public static void main (String...a)  {
	
    System.out.print("Enter the String");
		
    Scanner sc = new Scanner (System.in);
		
    String st = sc.nextLine();
		
    Map<Character, Integer> occurMap = new HashMap<>();
		
    for (int i = 0;
		 i < st.length();
		 i++)  {
		
        char c = st.charAt(i);
			
        occurMap.put(c, occurMap.containsKey(c) ? occurMap.get(c) + 1 : 1);
			
    
		}
    for (char c : occurMap.keySet())  {
		
        if (occurMap.get(c) == 1)  {
			
            System.out.print(c);
				
        
			} else  {
			
            System.out.print(c + "" + occurMap.get(c));
				
        
			}
    
		}

	}


}