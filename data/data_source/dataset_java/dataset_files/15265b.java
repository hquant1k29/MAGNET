public class GPTCloneBench  {

 public static void main (String args [])  {
	
    Scanner inp = new Scanner (System.in);
		
    String str = inp.nextLine ();
		
    char[] arr = str.toCharArray();
		 
    Arrays.sort(arr);
		
    Map<Character, Integer> map = new HashMap<Character, Integer>();
		    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        if(!map.containsKey(arr[i])) {
			
            map.put(arr[i], 1);
				
        
			} else  {
			
            map.put(arr[i], map.get(arr[i]) + 1);
				
        
			}
    
		}
    for(Character c: map.keySet()) {
		
        System.out.println("Frequency of " + c + "  is:   " + map.get(c));
			
    
		}

	}


}