public class GPTCloneBench  {

public static void countString (String str)  {
	
    IntStream.rangeClosed('a', 'z').mapToObj(i -> (char)i)
    .forEach(ch -> System.out.println("Number of Occurrence of '" + ch + "' is: " + str.chars().filter(c -> c == ch).count()));
		

	}


}