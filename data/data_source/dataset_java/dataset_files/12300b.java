public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    Set < Integer > values = new CopyOnWriteArraySet < Integer > ();
		
    int i = 0;
		
    for (int value: A)  {
		
      if (values.add(value)) X --;
			
      if (X==0) return i;
			
      i++;
			
    
		}
    return -1;
		

	}


}