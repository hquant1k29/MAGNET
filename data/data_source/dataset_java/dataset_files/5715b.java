public class GPTCloneBench  {

public boolean onKeyDown (int keyCode, KeyEvent event)  {
	
    super.onKeyDown (keyCode, event);
		
    if (keyCode == KeyEvent.KEYCODE_VOLUME_DOWN)  {
		
        AlertDialog.Builder myAlert = new AlertDialog.Builder (MainActivity.this);
			
        myAlert.setMessage ("Down working").create().show ();
			
        return true;
			
    
		}
    return false;
		

	}


}