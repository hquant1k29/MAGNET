public class GPTCloneBench  {

public void doFilter (ServletRequest arg0, ServletResponse response, FilterChain chain) throws IOException, ServletException  {
	
    log.debug ("checking client id in filter");
		
    HttpServletRequest request = (HttpServletRequest) arg0;
		
    String clientId = request.getHeader ("clientId");
		
    if (StringUtils.notEmpty (clientId))  {
		
        chain.doFilter (request, response);
			
    
		} else  {
		
        log.warning ("client id missing.");
			
    
		}

	}


}