public class GPTCloneBench  {

 public void tick (float delta)  {
	
    Entity removeEntity = entities.parallelStream().peek(e -> e.tick(delta)).filter(Entity::checkStrength).findAny().orElse(null);
		
    if(removeEntity != null) entities.remove(removeEntity);
		
    player.tick(delta);
		

	}


}