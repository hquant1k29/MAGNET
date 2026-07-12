public class GPTCloneBench  {

 public static Comparable[] findCommonElements(Comparable[][] collections)  {
	
    Comparable[] arr1 = collections[0];
		
    Comparable[] arr2 = collections[1];
		
    Comparable[] arr3 = collections[2];
		    Map<Comparable, Integer> map = new HashMap<>();
		
    int count = 0;
		    for (Comparable c : arr1)  {
		
        map.put(c, count);
			
        count++;
			
    
		}    List<Comparable> resultList = new ArrayList<>();
		
    for (Comparable c : arr2)  {
		
        if (map.containsKey(c))  {
			
            resultList.add(c);
				
        
			}
    
		}    for (Comparable c : arr3)  {
		
        if (map.containsKey(c))  {
			
            if (!resultList.contains(c))  {
				
                resultList.add(c);
					
            
				}
        
			}
    
		}    return resultList.toArray(new Comparable[0]);
		

	}


}