public class GPTCloneBench  {

public Void call ()  {
	
    gameGUI.indicateDiceRoll (diceRoll);
		
    int newIndex = getPlayerIndexAfterRoll (diceRoll);
		
    ScheduledFuture < Void > moveScheduledFuture = move (newIndex);
		
    if (moveScheduledFuture != null)  {
		
        moveScheduledFuture.get ();
			
    
		}
    System.out.println ("turn swapped");
		
    swapTurns ();
		
    System.out.println (isComputerTurn ());
		
    gameGUI.updateCurrentTurnLabel ();
		
    if (newIndex == GameBoard.WIN_POINT)  {
		
        boolean restartGame = gameBoard.playAgainOrExit ();
			
        if (restartGame)  {
			
            Player winner = gameBoard.getPreviousPlayer ();
				
            gameGUI.updateScore (winner);
				
            gameGUI.playAgain ();
				
        
			} else  {
			
            System.exit (0);
				
        
			}
    
		}
    return null;
		

	}


}