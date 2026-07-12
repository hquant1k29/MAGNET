public class GPTCloneBench  {

 public static Comparable[] findCommonElements(Comparable[][] collections)  {
	
    Comparable[] arr1 = collections[0];
		
    Comparable[] arr2 = collections[1];
		
    Comparable[] arr3 = collections[2];
		    HashSet<Comparable> hashSet = new HashSet<>();
		
    hashSet.addAll(Arrays.asList(arr1));
		    List<Comparable> resultList = new ArrayList<>();
		
    for (Comparable c : arr2)  {
		
        if (hashSet.contains(c))  {
			
            resultList.add(c);
				
            hashSet.remove(c);
				
        
			}
    
		}    for (Comparable c : arr3)  {
		
        if (hashSet.contains(c))  {
			
            if (!resultList.contains(c))  {
				
                resultList.add(c);
					
                hashSet.remove(c);
					
            
				}
        
			}
    
		}    return resultList.toArray(new Comparable[0]);
		

	}


}