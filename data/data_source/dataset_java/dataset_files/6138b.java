public class GPTCloneBench  {

public void onPageScrollStateChanged (int state)  {
	
    if (state == ViewPager.SCROLL_STATE_IDLE)  {
		
        PagerAdapter pagerAdapter = viewPager.getAdapter ();
			
        if (pagerAdapter != null)  {
			
            int itemCount = pagerAdapter.getCount ();
				
            if (itemCount < 2)  {
				
                return;
					
            
				}
            if (viewPager.getCurrentItem () == 0)  {
				
                viewPager.setCurrentItem (itemCount - 2, false);
					
            
				} else  {
				
                viewPager.setCurrentItem (1, false);
					
            
				}
        
			}
    
		}

	}


}