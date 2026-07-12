public class GPTCloneBench  {

 
public static void shuffle(Object[] a) {
	
    List<Object> list = new ArrayList<>();
		
    for(Object i : a) {
		
        list.add(i);
			
    
		}
    Collections.shuffle(list);
		
    int i=0;
		
    for(Object obj : list) {
		
        a[i++] = obj;
			
    
		}

	}


}