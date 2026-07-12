public class GPTCloneBench  {

 public void doFilter (ServletRequest arg0, ServletResponse response, FilterChain chain) throws IOException, ServletException  {
	
    logger.info ("checking client id in filter");
		
    Cookie[] cookies = arg0.getCookies();
		
    for (Cookie c: cookies)  {
		
        if (c.getName().equals("clientId"))  {
			
            String clientId = c.getValue();
				
        
			}
    
		}
    if (StringUtils.isNotEmpty (clientId))  {
		
        chain.doFilter (arg0, response);
			
    
		} else  {
		
        logger.error ("client id missing.");
			
    
		}

	}


}