public class GPTCloneBench  {

 
public static boolean isAnagram(String s1, String s2)  {
	
    String sortedS1 = Stream.of(s1.split("")).sorted().collect(Collectors.joining());
		
    String sortedS2 = Stream.of(s2.split("")).sorted().collect(Collectors.joining());
		
    return sortedS1.equals(sortedS2);
		

	}


}