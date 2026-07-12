public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults)  {
	
    super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		
    if (requestCode == READ_PHONE_STATE_REQUEST)  {
		
        if (grantResults[0] == PackageManager.PERMISSION_DENIED)  {
			
            Toast.makeText(this, "Sorry!!!, you can't use this app without granting permission", Toast.LENGTH_LONG).show();
				
            finish();
				
        
			} else  {
			
            callSomeMethod();
				
        
			}
    
		}

	}


}