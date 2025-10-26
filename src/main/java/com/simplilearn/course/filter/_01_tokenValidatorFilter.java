package com.simplilearn.course.filter;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;

/**
 * Servlet Filter implementation class _01_tokenValidatorFilter
 */
@WebFilter(filterName = "tokenValidatorFilter", urlPatterns = "/tokenServlet")
public class _01_tokenValidatorFilter extends HttpFilter implements Filter {
       
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
     * @see HttpFilter#HttpFilter()
     */
    public _01_tokenValidatorFilter() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Filter#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
	}

	/**
	 * @see Filter#doFilter(ServletRequest, ServletResponse, FilterChain)
	 */
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		// TODO Auto-generated method stub
		// place your code here
		
		PrintWriter out = response.getWriter();
		
		System.out.println("Token Validator Filter is processing the request...");
		
		String token = request.getParameter("token");
		
		String method = ((HttpServletRequest) request).getMethod();
		
		System.out.println("Request Method: " + method);
		
		if ("POST".equalsIgnoreCase(method) && (token == null || token.trim().isEmpty())) {
			
			System.out.println("Invalid request: Token is missing or empty.");
			
			out.println("<html>");
			out.println("<body>");
			out.println("<h1>Invalid Request</h1>");
			out.println("<p>Token is missing or empty. Please provide a valid token.</p>");
			out.println("<a href='tokenServlet'>Go back to Token Servlet</a>");
			out.println("</body>");
			out.println("</html>");
			
			
			// If the request is a POST and the token is missing or empty, block the request
			
			
			
		}
		
		else {
			
			
			chain.doFilter(request, response);
		
		}
			out.close();
		// pass the request along the filter chain
		
	}

	/**
	 * @see Filter#init(FilterConfig)
	 */
	public void init(FilterConfig fConfig) throws ServletException {
		// TODO Auto-generated method stub
	}

}
