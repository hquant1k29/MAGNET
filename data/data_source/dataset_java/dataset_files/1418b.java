public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    GoldenRetriever goldenRetriever = new GoldenRetriever();
		
    Connemara connemara = new Connemara();
		
    Animal animal = goldenRetriever;
		
    Animal horseAnimal = new Connemara();
		
    GoldenRetriever upcastedAnimal = upcastToGoldenRetriever(animal);
		
    goldenRetriever.saySomething ();
		
    goldenRetriever.getTheBall ();
		
    upcastedAnimal.saySomething ();
		
    upcastedAnimal.getTheBall ();
		
    connemara.saySomething ();
		
    connemara.getTheBall ();
		
    try  {
		
        GoldenRetriever upcastedGoldenRetriever = upcastToGoldenRetriever(horseAnimal);
			
    
		} catch (Exception ex)  {
		
        System.out.println (ex.getClass ().getSimpleName () + ": Obviously a horse is not a golden retriever!");
			
    
		}

	}


}