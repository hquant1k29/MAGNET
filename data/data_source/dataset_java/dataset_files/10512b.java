public class GPTCloneBench  {

public static int [] MaxNumber(String [] arr)  {
	
    java.util.Arrays.sort(arr);
		
    java.util.Map<String, Integer> map = new java.util.HashMap<>();
		
    for (String s: arr)  {
		
        map.put(s, map.getOrDefault(s, 0) + 1);
			
    
		}
    int i = 0;
		
    int[] res = new int[map.size()];
		
    for (int val : map.values())  {
		
        res[i++] = val;
			
    
		}
    return res;
		

	}


}