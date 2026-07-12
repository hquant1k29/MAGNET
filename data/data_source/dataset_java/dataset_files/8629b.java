public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Map<Character, Integer> map = new TreeMap<Character, Integer>();
		
    System.out.println("Enter an String:");
		
    Scanner sc = new Scanner(System.in);
		
    String s1 = sc.nextLine();
		
    for (int i = 0;
		 i < s1.length();
		i++)  {
		
        if (!map.containsKey(s1.charAt(i)))  {
			
            map.put(s1.charAt(i), 1);
				
        
			} else  {
			
            int count = map.get(s1.charAt(i));
				
            map.put(s1.charAt(i), ++count);
				
        
			}
    
		}
    System.out.println("The Characters are:" + map);
		

	}


}