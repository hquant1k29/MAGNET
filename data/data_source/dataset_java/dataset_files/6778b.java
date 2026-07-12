public class GPTCloneBench  {

public static void setUpCursorColor(EditText userView,@ColorInt int color)  {
	
    try  {
		
        Field imgCursor = TextView.class.getDeclaredField("mCursorDrawableRes");
			
        imgCursor.setAccessible(true);
			
        int drawableId = imgCursor.getInt(userView);
			
        Drawable drawablePackage = ContextCompat.getDrawable(userView.getContext(), drawableId);
			
        drawablePackage.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
			
        Field imgEditor = TextView.class.getDeclaredField("mEditor");
			
        imgEditor.setAccessible(true);
			
        Object GetEditor = imgEditor.get(userView);
			
        Field CursorDrawable = GetEditor.getClass().getDeclaredField("mCursorDrawable");
			
        CursorDrawable.setAccessible(true);
			
        CursorDrawable.set(GetEditor, new Drawable[] {
			drawablePackage, drawablePackage
			});
			
    
		} catch (Exception e)  {
		
		}

	}


}