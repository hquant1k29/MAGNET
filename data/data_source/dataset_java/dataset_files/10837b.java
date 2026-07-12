public class GPTCloneBench  {

 
public static void main(String[] args)  {
	
    String in = new Scanner(System.in).nextLine();
		
    Map<Character, Integer> map = new LinkedHashMap<>();
		
    for (int i = 0;
		 i < in.length();
		 i++) 
        map.put(in.charAt(i), map.getOrDefault(in.charAt(i), 0) + 1);
		
    System.out.println(map);
		

	}


}