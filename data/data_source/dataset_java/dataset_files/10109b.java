public class GPTCloneBench  {

 public static Comparable[] findCommonElements(Comparable[][] collections)  {
	
    Comparable[] arr1 = collections[0];
		
    Comparable[] arr2 = collections[1];
		
    Comparable[] arr3 = collections[2];
		    HashSet<Comparable> intersectionSet = new HashSet<>();
		    for (int i = 0;
		 i < arr1.length;
		 i++)  {
		
        for (int j = 0;
			 j < arr2.length;
			 j++)  {
			
            if (arr1[i].equals(arr2[j]))  {
				
                for (int k = 0;
					 k < arr3.length;
					 k++)  {
					
                    if (arr2[j].equals(arr3[k]))  {
						
                        intersectionSet.add(arr1[i]);
							
                    
						}
                
					}
            
				}
        
			}
    
		}    return intersectionSet.toArray(new Comparable[0]);
		

	}


}