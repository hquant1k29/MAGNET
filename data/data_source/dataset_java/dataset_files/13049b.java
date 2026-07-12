public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int position [] = new int [X+1];
		
    int Xposition = 0;
		
    for(int i = 0;
		 i < A.length;
		 i++)  {
		
        if(A[i]<=X && position[A[i]]==0)  {
			
            position[A[i]]=1;
				
            Xposition++;
				
            if(Xposition==X) return i;
				
        
			}
    
		}
    return -1;
		

	}


}