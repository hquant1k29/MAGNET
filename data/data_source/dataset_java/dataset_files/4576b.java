public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Akita akita = new Akita();
		
    Arab arab = new Arab();
		
    Animal animal = akita;
		
    Animal horseAnimal = new Arab();
		
    Akita upcastedAnimal = upcastToAkita(animal);
		
    akita.saySomething ();
		
    akita.getTheBall ();
		
    upcastedAnimal.saySomething ();
		
    upcastedAnimal.getTheBall ();
		
    arab.saySomething ();
		
    arab.getTheBall ();
		
    try  {
		
        Akita upcastedAkita = upcastToAkita(horseAnimal);
			
    
		} catch (Exception ex)  {
		
        System.out.println (ex.getClass ().getSimpleName () + ": Obviously a horse is not an akita!");
			
    
		}

	}


}