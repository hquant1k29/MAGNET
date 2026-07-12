public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
   int steps = X;
		
   boolean [] leaf = new boolean[X+1];
		
   for(int i=0;
		i<A.length;
		i++) {
		
       if(!leaf[A[i]]) {
			
           leaf[A[i]]=true;
				
           steps--;
				
           if(steps==0) return i;
				
       
			}
   
		}
   return -1;
		

	}


}