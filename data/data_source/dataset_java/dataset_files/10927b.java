public class GPTCloneBench  {

 public void tick(float delta)  {
	
    entities.removeIf(entity ->  {
		
        entity.tick(delta);
			
        return entity.checkStrength();
			
    
		});
		
    player.tick(delta);
		

	}


}