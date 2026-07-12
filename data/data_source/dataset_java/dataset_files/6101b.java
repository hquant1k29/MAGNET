public class GPTCloneBench  {

public boolean onKeyDown (int keyCode, KeyEvent event)  {
	
    super.onKeyDown (keyCode, event);
		
    if (keyCode == KeyEvent.KEYCODE_VOLUME_DOWN)  {
		
        TextView textView = (TextView) findViewById(R.id.textView);
			
        textView.setText("Down Working");
			
        return true;
			
    
		}
    return false;
		

	}


}