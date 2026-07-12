public class GPTCloneBench  {

public void onRequestPermissionsResult (int requestCode, String [] permissions, int [] grantResults) 
 {
	
    switch(requestCode)
     {
		
        case REQUEST_CODE_CAMERA:
            if(grantResults[0] == PackageManager.PERMISSION_GRANTED)
             {
			
                
            
			} else 
             {
			
                
            
			} 
        break;
			
        default:
            super.onRequestPermissionsResult(requestCode, permissions, grantResults);
			
    
		}
	}


}