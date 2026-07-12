public class GPTCloneBench  {

public static Comparable [] findCommonElements (Comparable [] [] collections)  {
	
    Comparable [] arr1 = collections [0];
		
    Comparable [] arr2 = collections [1];
		
    Comparable [] arr3 = collections [2];
		
    if (arr1.length < arr2.length && arr1.length < arr3.length || arr2.length <= arr3.length)  {
		
        hashArray = arr1;
			
        queryArray = ArrayUtils.addAll (arr2, arr3);
			
    
		} else if (arr2.length < arr1.length && arr2.length < arr3.length || arr1.length <= arr3.length)  {
		
        hashArray = arr2;
			
        queryArray = ArrayUtils.addAll (arr1, arr3);
			
    
		} else if (arr3.length < arr1.length && arr3.length < arr2.length || arr1.length <= arr2.length)  {
		
        hashArray = arr3;
			
        queryArray = ArrayUtils.addAll (arr1, arr2);
			
    
		}
    HashMap < Comparable, Integer > intersectionMap = new HashMap < > ();
		
    List < Comparable > arrayToHash = new ArrayList < > ();
		
    for (Comparable element : hashArray)  {
		
        arrayToHash.add (element);
			
    
		}
    for (Comparable element : queryArray)  {
		
        if (element != null)  {
			
            comparisons ++;
				
        
			}
        if (arrayToHash.contains (element))  {
			
            int value = intersectionMap.getOrDefault (element, 0);
				
            intersectionMap.put (element, ++value);
				
        
			}
    
		}
    List < Comparable > intersectionList = new ArrayList <> ();
		
    for (Map.Entry < Comparable, Integer > entry : intersectionMap.entrySet())  {
		
        if (entry.getValue () > 1)  {
			
            intersectionList.add (entry.getKey ());
				
        
			}
    
		}
    return intersectionList.toArray (new Comparable [0]);
		

	}


}