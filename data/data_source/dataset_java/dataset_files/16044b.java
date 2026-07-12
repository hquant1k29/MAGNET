public class GPTCloneBench  {

 public static int[] front11(int[] a, int[] b)  {
	
    if (a == null || a.length == 0)  {
		
        return (b == null || b.length == 0) ? new int[0] : new int[] {
			b[0]
			};
    
		}
    return (b == null || b.length == 0) ? new int[] {
		a[0]
		} : new int[] {
		a[0], b[0]
		};

	}


}