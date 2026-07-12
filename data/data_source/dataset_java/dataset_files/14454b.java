public class GPTCloneBench  {

 public static void countString(String str, char searchKey)  {
	
    String result = str.chars().filter(item -> item == searchKey).mapToObj(c -> String.valueOf((char)c)+"\n").collect(Collectors.joining());
		
    System.out.println(result + "\nNumber of Occurrence of " + searchKey + " is " + result.length() / 2 + " in string " + str);
		

	}


}