public class GPTCloneBench  {

 public static int [] removeDuplicates (int [] arr) 
 {
	 
    int end = arr.length;
		 
    int [] whitelist = new int [end];
		 
       
    int i = 0, j = 0;
		
    HashSet<Integer> set = new HashSet<>();
		 
       
    while ( i < end ) 
     {
		
        if ( set.add(arr[i]) ) 
         {
			 
            whitelist[j++] = arr[i];
				 
        
			} 
        i++;
			
    
		} 
       
    return whitelist;
		 

	} 


}