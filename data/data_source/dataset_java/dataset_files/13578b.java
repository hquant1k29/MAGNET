public class GPTCloneBench  {

@Override
public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults)  {
	
    switch (requestCode)  {
		
        case REQUEST_CAMERA:  {
			
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)  {
				
                openCamera();
					
            
				} else  {
				
                Toast.makeText(this, "Camera permission denied", Toast.LENGTH_SHORT).show();
					
            
				}
            break;
				
        
			}
    
		}

	}


}