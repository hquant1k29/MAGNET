public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "aaabbbbbaccc";
		
    String output = Arrays.stream(s.split(""))
        .distinct()
        .map(ch -> ch + Long.toString(s.chars().filter(c -> c == ch.charAt(0)).count()))
        .collect(Collectors.joining());
		
    System.out.println(output);
		

	}


}