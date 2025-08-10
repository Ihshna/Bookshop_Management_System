package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class login_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>Login | Pahana Edu Billing System</title>\n");
      out.write("        <style>\n");
      out.write("            body {\n");
      out.write("                margin: 0;\n");
      out.write("                padding: 0;\n");
      out.write("                background: url(\"images/bg.jpg\") no-repeat center center fixed;\n");
      out.write("                background-size: cover;\n");
      out.write("                font-family: 'Segoe UI', sans-serif;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .login-box {\n");
      out.write("                width: 380px;\n");
      out.write("                padding: 40px;\n");
      out.write("                background: rgba(255, 255, 255, 0.15);\n");
      out.write("                backdrop-filter: blur(10px);\n");
      out.write("                color: #fff;\n");
      out.write("                border-radius: 20px;\n");
      out.write("                box-shadow: 0 0 20px rgba(0,0,0,0.3);\n");
      out.write("                position: absolute;\n");
      out.write("                top: 50%;\n");
      out.write("                left: 50%;\n");
      out.write("                transform: translate(-50%, -50%);\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .login-box h2 {\n");
      out.write("                text-align: center;\n");
      out.write("                margin-bottom: 30px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .login-box label {\n");
      out.write("                display: block;\n");
      out.write("                margin: 10px 0 5px;\n");
      out.write("                color: black;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .login-box input[type=\"text\"],\n");
      out.write("            .login-box input[type=\"password\"] {\n");
      out.write("                width: 100%;\n");
      out.write("                padding: 10px;\n");
      out.write("                border: none;\n");
      out.write("                border-radius: 8px;\n");
      out.write("                margin-bottom: 20px;\n");
      out.write("                background-color: rgba(255,255,255,0.85);\n");
      out.write("                color: #000;\n");
      out.write("                font-size: 14px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .login-box input[type=\"submit\"] {\n");
      out.write("                width:105%;\n");
      out.write("                padding: 12px;\n");
      out.write("                background-color: #00aaff;\n");
      out.write("                border: none;\n");
      out.write("                border-radius: 10px;\n");
      out.write("                font-size: 16px;\n");
      out.write("                color: white;\n");
      out.write("                cursor: pointer;\n");
      out.write("                transition: 0.3s;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .login-box input[type=\"submit\"]:hover {\n");
      out.write("                background-color: #0077cc;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .error-msg {\n");
      out.write("                text-align: center;\n");
      out.write("                color: red;\n");
      out.write("                margin-top: 10px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .alert-box {\n");
      out.write("                background-color: rgba(255, 100, 100, 0.15);\n");
      out.write("                border: 1px solid #ff6666;\n");
      out.write("                color: #fff;\n");
      out.write("                padding: 12px;\n");
      out.write("                border-radius: 10px;\n");
      out.write("                margin-top: 20px;\n");
      out.write("                font-weight: 500;\n");
      out.write("                text-align: center;\n");
      out.write("                backdrop-filter: blur(3px);\n");
      out.write("                box-shadow: 0 0 10px rgba(255, 0, 0, 0.2);\n");
      out.write("            }\n");
      out.write("\n");
      out.write("        </style>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        ");

            String logout = request.getParameter("logout");
            if ("success".equals(logout)) {
        
      out.write("\n");
      out.write("        <div style=\"background-color: #d4edda; color: #155724; padding: 10px; border-left: 5px solid green; margin: 20px; border-radius: 8px;\">\n");
      out.write("            You have been logged out successfully.\n");
      out.write("        </div>\n");
      out.write("        ");

            }
        
      out.write("\n");
      out.write("\n");
      out.write("        <div class=\"login-box\">\n");
      out.write("            <h2>Login</h2>\n");
      out.write("            ");

                String error = null;
                if (session != null) {
                    error = (String) session.getAttribute("error");
                    session.removeAttribute("error"); // removes it after showing once
                }
                if (error != null) {
            
      out.write("\n");
      out.write("            <div class=\"alert-box\">\n");
      out.write("                ⚠ ");
      out.print( error);
      out.write("\n");
      out.write("            </div>\n");
      out.write("            ");

                }
            
      out.write("\n");
      out.write("\n");
      out.write("            <form action=\"LoginServlet\" method=\"post\">\n");
      out.write("                <label>Username:</label>\n");
      out.write("                <input type=\"text\" name=\"username\" required>\n");
      out.write("\n");
      out.write("                <label>Password:</label>\n");
      out.write("                <input type=\"password\" name=\"password\" required>\n");
      out.write("\n");
      out.write("                <input type=\"submit\" value=\"Login\">\n");
      out.write("            </form>\n");
      out.write("\n");
      out.write("\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("    </body>\n");
      out.write("</html>\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
