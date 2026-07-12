public class GPTCloneBench  {

  public int add (Distance newDistance)  {
	
    int newDistanceFeet = newDistance.getFeet ();
		
    int newDistanceInches = newDistance.getInches ();
		
    int sumInches = newDistanceInches + this.getInches ();
		
    int sumFeet = newDistanceFeet + this.getFeet ();
		
    int resultInches = sumInches % 12;
		
    int resultFeet = (sumInches/12) + sumFeet;
		
    int totalInches = resultFeet * 12 + resultInches;
		
    this.setFeet (resultFeet);
		
    this.setInches (totalInches);
		

	}


}