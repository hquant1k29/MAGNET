public class GPTCloneBench  {

 public void tick (float delta)  {
	
   Predicate<Entity> isWeak = e ->  {
		
       e.tick(delta);
			
       return e.checkStrength();
			
   
		};
   entities.removeIf(isWeak);
		
   player.tick(delta);
		

	}


}