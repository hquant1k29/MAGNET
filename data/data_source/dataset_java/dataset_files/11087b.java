public class GPTCloneBench  {

 
public static void shuffle(Object[] a)  {
	
    List<Object> list = Arrays.asList(a);
		
    Collections.shuffle(list);
		
    a = list.toArray();
		

	}


}