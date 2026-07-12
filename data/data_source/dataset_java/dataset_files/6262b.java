public class GPTCloneBench  {

public void doFilter (ServletRequest arg0, ServletResponse response, FilterChain chain) throws IOException, ServletException  {
	
    logger.log(Level.INFO, "Checking Client ID");
		
    HttpServletRequest request = (HttpServletRequest) arg0;
		
    String clientId = request.getHeader ("ClientId");
		
    if (clientId != null && !clientId.equals(""))  {
		
        chain.doFilter (request, response);
			
    
		} else  {
		
        logger.log(Level.SEVERE, "Client ID missing");
			
    
		}

	}


}