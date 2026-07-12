public class GPTCloneBench  {

public static void main(String[] args)
 {
	 
        String name = "AnuvratAnuvra";
		
        int lng = name.length();
		
        Map<String, Integer> charMap = new HashMap<>();
		
        for (int i = 0;
		 i < lng;
		 i++)  {
		
            String ch = String.valueOf(name.charAt(i));
			
            if (charMap.containsKey(ch))  {
			
            charMap.put(ch, charMap.get(ch) + 1);
				
            
			} 
            else  {
			
            charMap.put(ch, 1);
				
            
			}     
        
		}
        for (Map.Entry<String, Integer> e : charMap.entrySet())  {
		
            if(e.getValue() > 1) 
             {
			
            System.out.println(e.getKey() + " : " + e.getValue());
				
            
			}
        
		}

	}


}