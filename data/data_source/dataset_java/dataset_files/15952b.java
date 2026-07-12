public class GPTCloneBench  {

 public static int[] front11(int[] a, int[] b)  {
	
	int alen = a == null ? 0 : a.length;
			
	int blen = b == null ? 0 : b.length;
			
	int[] result = new int[2];
			
	if (alen > 0 && blen > 0)  {
				
		result[0] = a[0];
					
		result[1] = b[0];
				
	
		} else if (alen > 0)  {
				
		result[0] = a[0];
				
	
		} else if (blen > 0)  {
				
		result[0] = b[0];
				
	
		}	
	if (result[0] != 0 || result[1] != 0)  {
				
		return result;
				
	
		}
	return new int[0];
		

	}


}