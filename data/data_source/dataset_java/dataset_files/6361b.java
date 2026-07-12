public class GPTCloneBench  {

 public static Comparable[] findCommonElements(Comparable[][] collections)  {
	
    Comparable[] arr1 = collections[0];
		
    Comparable[] arr2 = collections[1];
		
    Comparable[] arr3 = collections[2];
		    Comparable[] smallArray;
		
    Comparable[] bigArray;
		    if (arr1.length < arr2.length && arr1.length < arr3.length)  {
		
        smallArray = arr1;
			 bigArray = ArrayUtils.addAll(arr2, arr3);
			
    
		} else if (arr2.length < arr1.length && arr2.length < arr3.length)  {
		
        smallArray = arr2;
			 bigArray = ArrayUtils.addAll(arr1, arr3);
			
    
		} else  {
		
        smallArray = arr3;
			 bigArray = ArrayUtils.addAll(arr1, arr2);
			
    
		}    HashSet<Comparable> intersectionSet = new HashSet<>();
		    for (Comparable element : smallArray)  {
		
        for (Comparable element2 : bigArray)  {
			
            if (element.equals(element2))  {
				
                intersectionSet.add(element);
					
            
				}
        
			}
    
		}    return intersectionSet.toArray(new Comparable[0]);
		

	}


}