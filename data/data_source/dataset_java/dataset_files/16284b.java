public class GPTCloneBench  {

public static String camelCaser (String input)  {
	
    String[] arr = input.split("_");
		
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        arr[i] = arr[i].substring(0,1).toUpperCase() + arr[i].substring(1);
			
    
		}
    return String.join("", arr);
		

	}


}