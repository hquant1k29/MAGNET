public class GPTCloneBench  {

static void merge(int[] a, int[] l, int[] r)  {
	
    System.arraycopy(l, 0, a, 0, l.length);
		
    System.arraycopy(r, 0, a, l.length, r.length);
		
    Arrays.sort(a);
		

	}


}