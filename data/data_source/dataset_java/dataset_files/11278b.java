public class GPTCloneBench  {

public static String compressBad(String str)  {
	
    StringBuilder result = new StringBuilder();
		
    IntStream.range(0, str.length())
    .forEach(i ->  {
		
        int count = (int)str.chars().filter(ch -> ch == str.charAt(i)).count();
			
        result.append(str.charAt(i)).append(count);
			
        str = str.replace(String.valueOf(str.charAt(i)), "");
			
        i=0;
			
    
		});
		
    return result.toString();
		

	}


}