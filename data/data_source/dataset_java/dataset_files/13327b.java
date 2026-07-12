public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String name = "AnuvratAnuvra";
		
    char [] arr = name.toCharArray ();
		
    HashMap < Character, Integer > map = new HashMap < Character, Integer > ();
		
    for (int i = 0;
		 i < arr.length;
		 i++) {
		
        if (map.containsKey(arr[i])) {
			
            int currentValue = map.get(arr[i]);
				
            map.put(arr[i], ++currentValue);
				
        
			} else  {
			
            map.put(arr[i], 1);
				
        
			}
    
		}
    map.forEach((k,v)-> {
		
        if(v>1) {
			
            System.out.println(k+":"+v);
				
        
			}
    
		});
		

	}


}