public class GPTCloneBench  {

 
public static void main(String[] args)  {
	
    Map<Character, Integer> map = new HashMap<>();
		
    String str = new Scanner(System.in).nextLine();
		
    for (char c : str.toCharArray())
        map.put(c, map.getOrDefault(c, 0) + 1);
		
    System.out.println(map);
		

	}


}