public class GPTCloneBench  {

public static String join(String delimiter, String... args)  {
	
    String result = "";
		
    for(int i=0;
		 i<args.length;
		 i++)  {
		
        result += args[i] + delimiter;
			
    
		}
    return result.substring(0, result.length()-delimiter.length());
		

	}


}