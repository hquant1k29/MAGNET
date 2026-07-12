public class GPTCloneBench  {

public static String join(String[] arr, String delim)  {
	
    if(arr.length == 0) return "";
		
    
    StringBuilder sb = new StringBuilder();
		
    
    sb.append(arr[0]);
		
    for (int i = 1;
		 i < arr.length;
		 i++)  {
		
        sb.append(delim);
			
        sb.append(arr[i]);
			
    
		}
    
    return sb.toString();
		

	} 


}