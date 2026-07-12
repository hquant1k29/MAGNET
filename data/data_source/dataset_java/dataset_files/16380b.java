public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String name = "AnuvratAnuvra";
		
    long distinct = name.chars().distinct().count();
		
    long total = name.length();
		
    if (total > distinct)  {
		
        name.chars().distinct().forEach(c -> System.out.println((char) c + ":" +
                name.length() - name.replaceAll(String.valueOf((char) c), "").length()));
			
    
		}

	}


}