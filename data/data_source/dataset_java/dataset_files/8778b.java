public class GPTCloneBench  {

 public static void main(String[]args) {
	
    String name="AnuvratAnuvra";
		
    char[]arr=name.toCharArray();
		
    Map<Character,Integer>map=new HashMap<Character,Integer>();
		
    for(int i=0;
		i<arr.length;
		i++) {
		
        if(!map.containsKey(arr[i])) {
			
            map.put(arr[i],1);
				
        
			} else  {
			
            int value=map.get(arr[i]);
				
            map.put(arr[i],++value);
				
        
			}
    
		}
    for(Map.Entry<Character,Integer>entry:map.entrySet()) {
		
        if(entry.getValue() > 1) {
			
            Character key=entry.getKey();
				
            Object value=entry.getValue();
				
            System.out.println(key +" : "+ value);
				
        
			}
    
		}

	}


}