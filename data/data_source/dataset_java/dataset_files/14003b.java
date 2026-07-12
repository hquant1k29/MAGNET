public class GPTCloneBench  {

public static void main (String...args)  {
	
    System.out.print("Enter the String: ");
		
    String st = new java.util.Scanner(System.in).nextLine();
		
    java.util.Map<Character, Integer> freqMap = st.chars().boxed()
        .collect(java.util.stream.Collectors.groupingBy(k -> Character.valueOf((char) k.intValue()), java.util.stream.Collectors.summingInt(e -> 1)));
		
    freqMap.entrySet().stream().forEach(e -> System.out.print(e.getKey()));
		

	}


}