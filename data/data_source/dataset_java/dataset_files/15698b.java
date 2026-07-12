public class GPTCloneBench  {

 static String encrypt(String data)  {
	
    char[] arr = data.toCharArray();
		
    for(int i = 0;
		 i < arr.length;
		 i++) {
		
        if(arr[i] >= 'a' && arr[i] <= 'z') {
			
           arr[i] = arr[i] == 'z' ? 'a' : (char)(arr[i] + 1);
				
        
			}
    
		}
    return new String(arr);
		

	}


}