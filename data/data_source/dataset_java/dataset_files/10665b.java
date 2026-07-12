public class GPTCloneBench  {

 public void tick (float delta)  {
	
    Entity removeEntity = entities.stream().filter(e ->  {
		
        e.tick(delta);
			
        return e.checkStrength();
			
    
		}).findFirst().orElse(null);
		
    entities.remove(removeEntity);
		
    player.tick(delta);
		

	}


}