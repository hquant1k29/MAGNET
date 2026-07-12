public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    int [] array =  {
		1, 2, 3, 3, 2, 2, 4, 4, 5, 4
		};
    Map < Integer, Integer > counts = new HashMap < > ();
		
    for (int i : array)  {
		
        Integer value = counts.putIfAbsent(i, 1);
			
        if (value != null)  {
			
            counts.put(i, ++value);
				
        
			}
    
		}
    int minVal = counts.values().stream().min(Integer::compareTo).orElse(null);
		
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