public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    int [] array =  {
		1, 2, 3, 3, 2, 2, 4, 4, 5, 4
		};
    Map < Integer, Integer > counts = new HashMap < > ();
		
    for (Integer i : array)  {
		
        if (counts.containsKey (i))  {
			
            int count = counts.get(i);
				
            counts.put(i, ++count);
				
        
			}
        else  {
			
            counts.put (i, 1);
				
        
			}
    
		}
    int minVal = Integer.MAX_VALUE;
		
    for (Integer key : counts.keySet())  {
		
        minVal = Math.min(minVal, counts.get(key));
			
    
		}
    List < Integer > minElements = new ArrayList < > ();
		
    for (Entry < Integer, Integer > entry : counts.entrySet ())  {
		
        if (entry.getValue () == minVal)  {
			
            minElements.add (entry.getKey ());
				
        
			}
    
		}
    for (Integer i : minElements)  {
		
        System.out.println ("Element: " + i + " Number of occurences: " + minVal);
			
    
		}

	}


}