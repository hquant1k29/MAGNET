public class GPTCloneBench  {

protected void onActivityResult (int requestCode, int resultCode, Intent data)  {
	
    super.onActivityResult (requestCode, resultCode, data);
		
    if (requestCode == 0)  {
		
        try  {
			
            Bitmap cameraBitmap;
				
            cameraBitmap = BitmapFactory.decodeFile (myFilesDir + "/temp.jpg");
				
            Bitmap circleBitmap = Bitmap.createBitmap (cameraBitmap.getWidth (), cameraBitmap.getHeight (), Bitmap.Config.ARGB_8888);
				
            Paint paint = new Paint ();
				
            Canvas c = new Canvas (circleBitmap);
				
            c.drawCircle (cameraBitmap.getWidth ()/2, cameraBitmap.getHeight ()/2, cameraBitmap.getWidth ()/2, paint);
				
            paint.setXfermode (new PorterDuffXfermode (PorterDuff.Mode.SRC_IN));
				
            c.drawBitmap (cameraBitmap, 0, 0, paint);
				
            ivPhoto.setImageBitmap (circleBitmap);
				
        
			} catch (Exception e)  {
			
            e.printStackTrace ();
				
        
			}
    
		}

	}


}