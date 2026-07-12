public class GPTCloneBench  {

public static String join (Object [] objects, String delimiter)  {
	
    if (objects.length == 0) 
        return "";
		
    
    String outp = "";
		
    for (Object o : objects) 
        outp += o + delimiter;
		
    return outp.substring(0, outp.length() - delimiter.length());
		

	}


}