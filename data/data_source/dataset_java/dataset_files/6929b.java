public class GPTCloneBench  {

public static void setTextColorInCursor(EditText textView,@ColorInt int color)  {
	
    try  {
		
        Field mCursorDrawableResource = TextView.class.getDeclaredField("mCursorDrawableRes");
			
        mCursorDrawableResource.setAccessible(true);
			
        int drawableResource = mCursorDrawableResource.getInt(textView);
			
        Drawable cursorColor = ContextCompat.getDrawable(textView.getContext(), drawableResource);
			
        cursorColor.setColorFilter(color, PorterDuff.Mode.SRC_IN);
			
        Field mEditorField = TextView.class.getDeclaredField("mEditor");
			
        mEditorField.setAccessible(true);
			
        Object mEditorInstance = mEditorField.get(textView);
			
        Drawable [] drawables =  {
			cursorColor, cursorColor
			};
        Field mCursorDrawableField = mEditorInstance.getClass().getDeclaredField("mCursorDrawable");
			
        mCursorDrawableField.setAccessible(true);
			
        mCursorDrawableField.set(mEditorInstance, drawables);
			
    
		} catch (Exception e)  {
		
		}

	}


}