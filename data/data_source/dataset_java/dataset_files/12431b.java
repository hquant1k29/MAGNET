public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Map<Character, Integer> map = new HashMap<>();
		
    for (char c : new Scanner(System.in).nextLine().toCharArray())
        map.compute(c, (k, v) -> (v == null) ? 1 : ++v);
		
    System.out.println(map);
		

	}


}