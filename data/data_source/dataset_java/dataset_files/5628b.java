public class GPTCloneBench  {

public int add (Distance newDistance)  {
	
    int newDistanceFeet = newDistance.getFeet ();
		
    int newDistanceInches = newDistance.getInches ();
		
    int sumInches = newDistanceInches + this.getInches ();
		
    int sumFeet = newDistanceFeet + this.getFeet ();
		
    if (sumInches > 12)  {
		
        sumFeet = sumFeet + (sumInches % 12);
			
        sumInches = 12;
			
    
		}
    this.setFeet (sumFeet);
		
    this.setInches (sumInches);
		

	}


}