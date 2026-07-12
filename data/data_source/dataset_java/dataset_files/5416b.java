public class GPTCloneBench  {

public void doFilter (ServletRequest arg0, ServletResponse response, FilterChain chain) throws IOException, ServletException  {
	
    console.log ("checking client id in filter");
		
    HttpServletRequest request = (HttpServletRequest) arg0;
		
    String clientId = request.getHeader ("clientId");
		
    if (clientId != null && !clientId.isEmpty ())  {
		
        chain.doFilter (request, response);
			
    
		} else  {
		
        console.error ("client id missing.");
			
    
		}

	}


}