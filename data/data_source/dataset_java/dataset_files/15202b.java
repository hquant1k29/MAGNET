public class GPTCloneBench  {

boolean isPrime(int n)  {
	
    if(n<3) return (n==2);
		
    for(int i=2;
		i*i<n;
		i++)
        if(n%i==0)return false;
		
    return true;
		

	}


}