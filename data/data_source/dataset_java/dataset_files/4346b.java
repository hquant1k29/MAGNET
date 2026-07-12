public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Creature dog = new Dog ();
		
    Creature horse = new Horse ();
		
    Creature animal = dog;
		
    Creature horseAnimal = new Horse ();
		
    Creature upcastedAnimal = upcastToCreature (animal);
		
    dog.saySomething ();
		
    dog.getTheBall ();
		
    upcastedAnimal.saySomething ();
		
    upcastedAnimal.getTheBall ();
		
    horse.saySomething ();
		
    horse.getTheBall ();
		
    try  {
		
        Creature upcastedDog = upcastToCreature (horseAnimal);
			
    
		} catch (Exception ex)  {
		
        System.out.println (ex.getClass ().getSimpleName () + ": Obviously a horse is not a dog!");
			
    
		}

	}


}