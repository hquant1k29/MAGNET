public class GPTCloneBench  {

public static void main (String a[])  {
	
    System.out.print("Enter the String: ");
		
    Scanner sc = new java.util.Scanner(System.in);
		
    String str = sc.nextLine();
		
    java.util.Map<Character, Integer> charCountMap = new HashMap<>();
		
    for (char c : str.toCharArray())
        charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
		
    charCountMap.forEach((k, v) -> System.out.print(k));
		

	}


}