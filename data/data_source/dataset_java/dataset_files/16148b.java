public class GPTCloneBench  {

 public static void main (String [] args)  {
	 
    String name = "AnuvratAnuvra";
		 
    char [] arr = name.toCharArray ();
		 
    Map<Character, Integer> duplicates = new HashMap<Character, Integer>();
		 
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		 
        if (duplicates.containsKey(arr[i]))  {
			 
            int count = duplicates.get(arr[i]);
				 
            count++;
				 
            duplicates.put(arr[i],count);
				 
        
			} 
        else  {
			 
            duplicates.put(arr[i],1);
				 
        
			} 
    
		} 
    for (Map.Entry<Character, Integer> entr: duplicates.entrySet())  {
		 
        if (entr.getValue() > 1) 
            System.out.println(entr.getKey() + " : " + entr.getValue());
			 
    
		} 

	}


}