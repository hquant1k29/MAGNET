public class GPTCloneBench  {

public static void main (String...a)  {
	
    System.out.print("Enter the String: ");
		
    String str = new java.util.Scanner(System.in).nextLine();
		
    str.chars().collect(HashMap::new, (m,c) -> m.put(c,m.getOrDefault(c, 0)+1), HashMap::putAll)
        .forEach((k, v) -> System.out.print((char)k.intValue()));
		

	}


}