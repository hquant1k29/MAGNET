public class GPTCloneBench  {

public static void countString(String str, char searchKey)  {
	
    Map<Character, Long> numOfChars = str.chars()
    .mapToObj(i -> (char)i)
    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
    Long count = numOfChars.getOrDefault(searchKey, 0L);
		
    System.out.println("\nNumber of Occurrence of " + searchKey + " is " + count + " in string " + str);
		

	}


}