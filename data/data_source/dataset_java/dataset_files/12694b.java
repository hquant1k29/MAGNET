public class GPTCloneBench  {

 public int tortoiseMoves()  {
	
    int num = tGen();
		
    return (num<=5 ? 3 : (num<=8 ? 1 : (num<=10 ? -6 : 0)));
		

	}


}