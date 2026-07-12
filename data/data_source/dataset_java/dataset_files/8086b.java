public class GPTCloneBench  {

 public Void call()  {
	
            gameGUI.indicateDiceRoll(diceRoll);
		
            int newIndex = getPlayerIndexAfterRoll(diceRoll);
		
            ExecutorService executor = Executors.newFixedThreadPool(1);
		
            CompletableFuture<Void> moveScheduledFuture = executor.submit(() -> move(newIndex)).handle((result, exception) ->  {
		
                if (exception == null)  {
			
                    System.out.println("change turns");
				
                    swapTurns();
				
                    System.out.println(isComputerTurn());
				
                    gameGUI.updateCurrentTurnLabel();
				
                    if (newIndex == GameBoard.WIN_POINT)  {
				
                        boolean restartGame = gameBoard.playAgainOrExit();
					
                        if (restartGame)  {
					
                            Player winner = gameBoard.getCurrentPlayer();
						
                            gameGUI.updateScore(winner);
						
                            gameGUI.playAgain();
						
                        
					} else  {
					
                            System.exit(0);
						
                        
					}
                    
				}
                    return null;
				
                
			} else  {
			
                    throw invocationTargetException(exception);
				
                
			}
            
		});
		
            if (moveScheduledFuture != null)  {
		
                moveScheduledFuture.get();
			
            
		}
            return null;
		

	}


}