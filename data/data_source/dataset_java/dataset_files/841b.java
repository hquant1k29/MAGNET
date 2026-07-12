public class GPTCloneBench  {

  public int add (Distance newDistance)  {
	
    int newDistanceFeet = newDistance.getFeet ();
		
    int newDistanceInches = newDistance.getInches ();
		
    int sumInches = newDistanceInches + this.getInches ();
		
    int sumFeet = newDistanceFeet + this.getFeet ();
		
    int totalFeet = (sumInches/12) + sumFeet;
		
    int totalInches = sumInches + (sumFeet * 12);
		
    this.setFeet (totalFeet);
		
    this.setInches (totalInches);
		

	}


}