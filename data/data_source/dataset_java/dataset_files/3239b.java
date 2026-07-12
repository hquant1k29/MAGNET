public class GPTCloneBench  {

  public int add (Distance newDistance)  {
	
    int newDistanceFeet = newDistance.getFeet ();
		
    int newDistanceInches = newDistance.getInches ();
		
    int sumInches = newDistanceInches + this.getInches ();
		
    int sumFeet = newDistanceFeet + this.getFeet ();
		
    int resultFeet = (sumInches/12) + sumFeet;
		
    int resultInches = sumInches + (sumFeet * 12);
		
    this.setFeet (sumFeet);
		
    this.setInches (sumInches);
		

	}


}