public class GPTCloneBench  {

 
public static void shuffle(Object[] a)  {
	
    List<Object> list = new ArrayList<>(Arrays.asList(a));
		
    Collections.shuffle(list, new SecureRandom());
		
    System.arraycopy(list.toArray(), 0, a, 0, a.length);
		

	}


}