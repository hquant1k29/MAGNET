public class GPTCloneBench  {

public static Comparable[] findCommonElements(Comparable[][] collections)  {
	
    Comparable[] arr1 = collections[0];
		
    Comparable[] arr2 = collections[1];
		
    Comparable[] arr3 = collections[2];
		
    Comparable[] smallestArray;
		
    Comparable[] largestArray;
		    if (arr1.length < arr2.length && arr1.length < arr3.length)  {
		
        smallestArray = arr1;
			
        largestArray = ArrayUtils.addAll(arr2, arr3);
			
    
		} else if (arr2.length < arr1.length && arr2.length < arr3.length)  {
		
        smallestArray = arr2;
			
        largestArray = ArrayUtils.addAll(arr1, arr3);
			
    
		} else  {
		
        smallestArray = arr3;
			
        largestArray = ArrayUtils.addAll(arr1, arr2);
			
    
		}    HashSet<Comparable> intersectionSet = new HashSet<>(Arrays.asList(smallestArray));
		
    intersectionSet.retainAll(new HashSet<>(Arrays.asList(largestArray)));
		    return intersectionSet.toArray(new Comparable[0]);
		

	}


}