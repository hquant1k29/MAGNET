public class GPTCloneBench  {

public static void countString (String str)  {
	
    str.chars().collect(HashMap :: new, (m,c)-> m.put((char)c, m.getOrDefault((char)c, 0)+1), Map::putAll)
    .forEach((k,v) -> System.out.println("Number of Occurrence of '" + k + "' is: " + v));
		

	}


}