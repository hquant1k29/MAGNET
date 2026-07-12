public class GPTCloneBench  {

public static String join(String[] arr, String delim)  {
	
    if(arr.length == 0) 
        return "";
		
    
    StringBuilder stringBuilder = new StringBuilder(arr[0]);
		
    for (int i = 1;
		 i < arr.length;
		 i++)  {
		
        stringBuilder.append(delim);
			
        stringBuilder.append(arr[i]);
			
    
		}
    
    return stringBuilder.toString();
		

	} 


}