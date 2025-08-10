package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class add_005fcustomer_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>Add Customer | Pahana Edu</title>\n");
      out.write("        <style>\n");
      out.write("            body {\n");
      out.write("                margin: 0;\n");
      out.write("                padding: 0;\n");
      out.write("                font-family: 'Segoe UI', sans-serif;\n");
      out.write("                background: url(\"images/bg2.jpg\") no-repeat center center fixed;\n");
      out.write("                background-size: cover;\n");
      out.write("                min-height: 100vh;\n");
      out.write("                display: flex;\n");
      out.write("                flex-direction: column;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .page-content {\n");
      out.write("                flex: 1;\n");
      out.write("                display: flex;\n");
      out.write("                justify-content: center;\n");
      out.write("                align-items: center;\n");
      out.write("                padding: 40px 20px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .form-container {\n");
      out.write("                width: 400px;\n");
      out.write("                padding: 40px;\n");
      out.write("                background: rgba(255, 255, 255, 0.1);\n");
      out.write("                backdrop-filter: blur(12px);\n");
      out.write("                border-radius: 20px;\n");
      out.write("                box-shadow: 0 0 20px rgba(0,0,0,0.3);\n");
      out.write("                color: #000;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .form-container h2 {\n");
      out.write("                text-align: center;\n");
      out.write("                margin-bottom: 30px;\n");
      out.write("                color: #000;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .form-group {\n");
      out.write("                position: relative;\n");
      out.write("                margin-bottom: 30px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .form-group input {\n");
      out.write("                width: 100%;\n");
      out.write("                padding: 12px 10px;\n");
      out.write("                font-size: 16px;\n");
      out.write("                border: none;\n");
      out.write("                border-radius: 10px;\n");
      out.write("                background: rgba(255, 255, 255, 0.85);\n");
      out.write("                outline: none;\n");
      out.write("                color: #333;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .form-group label {\n");
      out.write("                position: absolute;\n");
      out.write("                top: 12px;\n");
      out.write("                left: 15px;\n");
      out.write("                font-size: 14px;\n");
      out.write("                color: #888;\n");
      out.write("                pointer-events: none;\n");
      out.write("                transition: 0.3s ease;\n");
      out.write("                background-color: transparent;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .form-group input:focus + label,\n");
      out.write("            .form-group input:not(:placeholder-shown) + label {\n");
      out.write("                top: -10px;\n");
      out.write("                left: 10px;\n");
      out.write("                background-color: #fff;\n");
      out.write("                padding: 0 5px;\n");
      out.write("                font-size: 12px;\n");
      out.write("                color: #ffaa00;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .form-container button {\n");
      out.write("                width: 100%;\n");
      out.write("                padding: 12px;\n");
      out.write("                border: none;\n");
      out.write("                border-radius: 10px;\n");
      out.write("                background-color: #ffaa00;\n");
      out.write("                font-size: 16px;\n");
      out.write("                color: #000;\n");
      out.write("                font-weight: bold;\n");
      out.write("                cursor: pointer;\n");
      out.write("                transition: background 0.3s;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .form-container button:hover {\n");
      out.write("                background-color: #e69500;\n");
      out.write("            }\n");
      out.write("        </style>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "navbar.jsp", out, false);
      out.write("\n");
      out.write("\n");
      out.write("        <div class=\"page-content\">\n");
      out.write("            ");

                String success = request.getParameter("success");
                String error = request.getParameter("error");
            
      out.write("\n");
      out.write("            ");
 if (success != null) {
      out.write("\n");
      out.write("            <div style=\"background-color: rgba(144,238,144,0.2); border-left: 4px solid green; color: green; padding: 10px 20px; margin: 15px auto; width: 90%; border-radius: 10px; font-weight: bold;\">\n");
      out.write("                ");
      out.print( success);
      out.write("\n");
      out.write("            </div>\n");
      out.write("            ");
 } else if (error != null) {
      out.write("\n");
      out.write("            <div style=\"background-color: rgba(255,182,193,0.2); border-left: 4px solid red; color: red; padding: 10px 20px; margin: 15px auto; width: 90%; border-radius: 10px; font-weight: bold;\">\n");
      out.write("                ");
      out.print( error);
      out.write("\n");
      out.write("            </div>\n");
      out.write("            ");
 }
      out.write("\n");
      out.write("\n");
      out.write("            <form class=\"form-container\" action=\"AddCustomerServlet\" method=\"post\">\n");
      out.write("                <h2>Add New Customer</h2>\n");
      out.write("\n");
      out.write("                <div class=\"form-group\">\n");
      out.write("                    <input type=\"text\" name=\"name\" required placeholder=\" \" />\n");
      out.write("                    <label>Full Name</label>\n");
      out.write("                </div>\n");
      out.write("\n");
      out.write("                <div class=\"form-group\">\n");
      out.write("                    <input type=\"text\" name=\"contact\" required placeholder=\" \" />\n");
      out.write("                    <label>Contact Number</label>\n");
      out.write("                </div>\n");
      out.write("\n");
      out.write("                <div class=\"form-group\">\n");
      out.write("                    <input type=\"email\" name=\"email\" required placeholder=\" \" />\n");
      out.write("                    <label>Email Address</label>\n");
      out.write("                </div>\n");
      out.write("\n");
      out.write("                <div class=\"form-group\">\n");
      out.write("                    <input type=\"text\" name=\"address\" required placeholder=\" \" />\n");
      out.write("                    <label>Address</label>\n");
      out.write("                </div>\n");
      out.write("\n");
      out.write("                <button type=\"submit\">Save Customer</button>\n");
      out.write("            </form>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("    </body>\n");
      out.write("\n");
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
