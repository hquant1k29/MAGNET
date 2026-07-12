public class GPTCloneBench  {

public static int [] MaxNumber (String [] arr)  {
	
    java.util.Map<String, Integer> frequencyMap = new java.util.HashMap<>();
		
    for(String value : arr) {
		
        frequencyMap.put(value, frequencyMap.getOrDefault(value, 0) + 1);
			
    
		}
    return frequencyMap.values().stream().mapToInt(i->i).toArray();
		

	}


}