public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    System.out.println("Enter your input: ");
		
    String inValue = new java.util.Scanner(System.in).nextLine();
		
    java.util.Map<Character, Integer> map = new java.util.LinkedHashMap<Character, Integer>();
		
    for (char c : inValue.toCharArray())  {
		
        map.put(c, (map.containsKey(c))? map.get(c)+1:1);
			
    
		}
    for (char c : map.keySet())  {
		
        System.out.println(c + ":" + map.get(c));
			
    
		}

	}


}