public class GPTCloneBench  {

public int union (Distance otherDistance)  {
	
    int otherDistanceFeet = otherDistance.getFeet ();
		
    int otherDistanceInches = otherDistance.getInches ();
		
    int combinedInches = otherDistanceInches + this.getInches ();
		
    int combinedFeet = otherDistanceFeet + this.getFeet ();
		
    combinedInches += (combinedInches % 12);
		
    combinedFeet += (combinedInches / 12);
		
    this.setFeet (combinedFeet);
		
    this.setInches (combinedInches);
		

	}


}