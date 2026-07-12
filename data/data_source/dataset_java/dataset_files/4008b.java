public class GPTCloneBench  {

 public Object [] tokenizer (String value, String [] divisions)  {
	
    List < String > partitions = new ArrayList < String > ();
		
    for (String s : divisions)  {
		
        if (value.contains (s))  {
			
            String [] splitArr = value.split ("\\" + s);
				
            for (String str : splitArr)  {
				
                partitions.add (str);
					
                if (! partitions.contains (s))  {
					
                    partitions.add (s);
						
                
					}
            
				}
        
			}
    
		}
    Object [] newPartition = partitions.toArray ();
		
    return newPartition;
		

	} 


}