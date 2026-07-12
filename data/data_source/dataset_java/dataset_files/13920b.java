public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
   int [] seen = new int [X+1];
		
   int count = 0;
		
   for(int i=0;
		i<A.length;
		i++) {
		
       if(seen[A[i]]==0)  {
			
           seen[A[i]]++;
				
           count++;
				
           if(count==X) return i;
				
       
			}
   
		}
   return -1;
		

	}


}