public class GPTCloneBench  {

public static void countString (String str)  {
	
    str.chars().distinct().sorted()
    .forEach(ch -> System.out.println("Number of Occurrence of '" + (char)ch + "' is: " + str.chars().filter(c -> c == ch).count()));
		

	}


}