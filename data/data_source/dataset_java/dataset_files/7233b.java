public class GPTCloneBench  {

@Override
protected void onActivityResult(int requestCode, int resultCode, Intent data)  {
	
    super.onActivityResult(requestCode, resultCode, data);
		
    if (requestCode == IMAGE_CAPTURE_REQUEST)  {
		
        if (resultCode == RESULT_OK)  {
			
            try  {
				
                Bitmap capturedImage = BitmapFactory.decodeFile(photoFile.getAbsolutePath());
					
                ivCapturedImage.setImageBitmap(capturedImage);
					
            
				} catch (Exception e)  {
				
                e.printStackTrace();
					
            
				}
        
			}
    
		}

	}


}