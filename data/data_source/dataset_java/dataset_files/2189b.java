public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Animal dog = new Dog ();
		
    Animal horse = new Horse ();
		
    Animal animal = dog;
		
    Animal horseAnimal = new Horse ();
		
    Animal upcastedAnimal = upcastToAnimal (animal);
		
    dog.saySomething ();
		
    dog.getTheBall ();
		
    upcastedAnimal.saySomething ();
		
    upcastedAnimal.getTheBall ();
		
    horse.saySomething ();
		
    horse.getTheBall ();
		
    try  {
		
        Animal upcastedDog = upcastToAnimal (horseAnimal);
			
    
		} catch (Exception ex)  {
		
        System.out.println (ex.getClass ().getSimpleName () + ": Obviously a horse is not a dog!");
			
    
		}

	}


}