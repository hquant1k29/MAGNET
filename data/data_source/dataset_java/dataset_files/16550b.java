public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s1 = new Scanner(System.in).nextLine();
		
    char[] chars = s1.toCharArray();
		
    SortedMap<Character, Integer> map = new TreeMap<>();
		
    for (char c : chars)
        map.merge(c, 1, Integer::sum);
		
    System.out.println(map);
		

	}


}