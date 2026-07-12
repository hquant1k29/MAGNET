public class GPTCloneBench  {

 public static int countLines (String str)  {
	
    if (str == null || str.isEmpty ())  {
		
        return 0;
			
    
		}    String[] arrOfStr = str.split("\\r?\\n");
		
    return arrOfStr.length;
		

	}


}