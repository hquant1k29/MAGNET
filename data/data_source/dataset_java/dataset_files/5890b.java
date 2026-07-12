public class GPTCloneBench  {

private void initDataNew ()  {
	
    testData = new ArrayList < EventStatus > ();
		
    testData.add (new EventStatus ("Mach-1", 1477468500000L, 1, 0));
		
    testData.add (new EventStatus ("Mach-1", 1477472100000L, 2, 0));
		
    testData.add (new EventStatus ("Mach-1", 1477474200000L, 5, 0));
		
    testData.add (new EventStatus ("Mach-1", 1477476000000L, 3, 0));
		
    testData.add (new EventStatus ("Mach-1", 1477479600000L, 4, 0));
		
    testData.add (new EventStatus ("Mach-1", 1477486800000L, 1, 0));
		
    testData.add (new EventStatus ("Mach-2", 1477465200000L, 3, 1));
		
    testData.add (new EventStatus ("Mach-2", 1477472400000L, 2, 1));
		
    testData.add (new EventStatus ("Mach-2", 1477474200000L, 5, 1));
		
    testData.add (new EventStatus ("Mach-2", 1477476000000L, 2, 1));
		
    testData.add (new EventStatus ("Mach-2", 1477479600000L, 3, 1));
		
    testData.add (new EventStatus ("Mach-2", 1477486800000L, 4, 1));
		
    Set<String> set = new HashSet<>();
		
    for(EventStatus eventStatus : testData) {
		
        set.add(eventStatus.getName());
			
    
		}
    catArray = new String[set.size()];
		
    Iterator<String> itr = set.iterator();
		
    int i=0;
		
    while(itr.hasNext()) {
		
        catArray[i] = itr.next();
			
        i++;
			
    
		}

	}


}