public class GPTCloneBench  {

 public static Comparable[] findCommonElements(Comparable[][] collections)  {
	
    Comparable[] arr1 = collections[0];
		
    Comparable[] arr2 = collections[1];
		
    Comparable[] arr3 = collections[2];
		    Comparable[] x;
		
    Comparable[] y;
		
    Comparable[] z;
		    if (arr1.length <= arr2.length && arr1.length <= arr3.length)  {
		
        x = arr1;
			
        y = arr2;
			
        z = arr3;
			
    
		} else if (arr2.length <= arr1.length && arr2.length <= arr3.length)  {
		
        x = arr2;
			
        y = arr1;
			
        z = arr3;
			
    
		} else  {
		
        x = arr3;
			
        y = arr1;
			
        z = arr2;
			
    
		}    HashSet<Comparable> resultSet = new HashSet<>();
		    for (int i = 0;
		 i < x.length;
		 i++)  {
		
        for (int j = 0;
			 j < y.length;
			 j++)  {
			
            if (x[i].equals(y[j]))  {
				
                for (int k = 0;
					 k < z.length;
					 k++)  {
					
                    if (y[j].equals(z[k]))  {
						
                        resultSet.add(z[k]);
							
                    
						}
                
					}
            
				}
        
			}
    
		}    return resultSet.toArray(new Comparable[0]);
		

	}


}