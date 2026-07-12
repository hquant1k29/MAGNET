public class GPTCloneBench  {

 public static int[] front11(int[] a, int[] b)  {
	
    return (a != null && a.length > 0 && b != null && b.length > 0) ? new int[] {
		a[0], b[0]
		} :
            (a != null && a.length > 0) ? new int[] {
		a[0]
		} :
            (b != null && b.length > 0) ? new int[] {
		b[0]
		} : new int[0];
		

	}


}