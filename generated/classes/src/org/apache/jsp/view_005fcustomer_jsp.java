package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class view_005fcustomer_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>View Customers | Pahana Edu</title>\n");
      out.write("        <style>\n");
      out.write("            body {\n");
      out.write("                margin: 0;\n");
      out.write("                padding: 0;\n");
      out.write("                font-family: 'Segoe UI', sans-serif;\n");
      out.write("                background: #f9f9f9;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .container {\n");
      out.write("                padding: 40px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            h2 {\n");
      out.write("                text-align: center;\n");
      out.write("                margin-bottom: 30px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            table {\n");
      out.write("                width: 100%;\n");
      out.write("                border-collapse: collapse;\n");
      out.write("                background-color: #fff;\n");
      out.write("                box-shadow: 0 0 10px rgba(0,0,0,0.1);\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            th, td {\n");
      out.write("                padding: 14px 18px;\n");
      out.write("                text-align: left;\n");
      out.write("                border: 1px solid #ddd;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            th {\n");
      out.write("                background-color: #ffaa00;\n");
      out.write("                color: #000;\n");
      out.write("                font-weight: bold;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            tr:hover {\n");
      out.write("                background-color: #f1f1f1;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .action-icons {\n");
      out.write("                display: flex;\n");
      out.write("                gap: 10px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .action-icons a {\n");
      out.write("                text-decoration: none;\n");
      out.write("                font-size: 18px;\n");
      out.write("                color: #333;\n");
      out.write("                transition: 0.3s;\n");
      out.write("                cursor: pointer;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .action-icons a:hover {\n");
      out.write("                color: #ffaa00;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .edit-form td {\n");
      out.write("                background-color: #ffffe0;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .edit-form input[type=\"text\"],\n");
      out.write("            .edit-form input[type=\"email\"] {\n");
      out.write("                width: 95%;\n");
      out.write("                padding: 6px;\n");
      out.write("                border-radius: 5px;\n");
      out.write("                border: 1px solid #ccc;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .edit-form button {\n");
      out.write("                padding: 8px 12px;\n");
      out.write("                border: none;\n");
      out.write("                background-color: #ffaa00;\n");
      out.write("                color: black;\n");
      out.write("                border-radius: 5px;\n");
      out.write("                cursor: pointer;\n");
      out.write("            }\n");
      out.write("        </style>\n");
      out.write("        <script>\n");
      out.write("            function toggleEdit(id) {\n");
      out.write("                var formRow = document.getElementById(\"edit-row-\" + id);\n");
      out.write("                formRow.style.display = formRow.style.display === \"table-row\" ? \"none\" : \"table-row\";\n");
      out.write("            }\n");
      out.write("        </script>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "navbar.jsp", out, false);
      out.write("\n");
      out.write("        <div class=\"container\">\n");
      out.write("            <h2>Customer List</h2>\n");
      out.write("            <table>\n");
      out.write("                <thead>\n");
      out.write("                    <tr>\n");
      out.write("                        <th>#</th>\n");
      out.write("                        <th>Full Name</th>\n");
      out.write("                        <th>Contact</th>\n");
      out.write("                        <th>Email</th>\n");
      out.write("                        <th>Address</th>\n");
      out.write("                        <th>Actions</th>\n");
      out.write("                    </tr>\n");
      out.write("                </thead>\n");
      out.write("                <tbody>\n");
      out.write("                    ");

                        Connection conn = null;
                        Statement stmt = null;
                        ResultSet rs = null;
                        int count = 1;

                        try {
                            Class.forName("com.mysql.cj.jdbc.Driver");
                            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/pahana_billing", "root", "");
                            stmt = conn.createStatement();
                            String sql = "SELECT * FROM customers";
                            rs = stmt.executeQuery(sql);

                            while (rs.next()) {
                                int customerId = rs.getInt("id");
                                String name = rs.getString("name");
                                String contact = rs.getString("contact");
                                String email = rs.getString("email");
                                String address = rs.getString("address");
                    
      out.write("\n");
      out.write("                    <tr>\n");
      out.write("                        <td>");
      out.print( count++);
      out.write("</td>\n");
      out.write("                        <td>");
      out.print( name);
      out.write("</td>\n");
      out.write("                        <td>");
      out.print( contact);
      out.write("</td>\n");
      out.write("                        <td>");
      out.print( email);
      out.write("</td>\n");
      out.write("                        <td>");
      out.print( address);
      out.write("</td>\n");
      out.write("                        <td class=\"action-icons\">\n");
      out.write("                            <a onclick=\"toggleEdit(");
      out.print( customerId);
      out.write(")\">🖉</a>\n");
      out.write("                            <a href=\"DeleteCustomerServlet?id=");
      out.print( customerId);
      out.write("\" onclick=\"return confirm('Are you sure you want to delete this customer?');\">🗑</a>\n");
      out.write("                        </td>\n");
      out.write("                    </tr>\n");
      out.write("                    <tr id=\"edit-row-");
      out.print( customerId);
      out.write("\" class=\"edit-form\" style=\"display: none;\">\n");
      out.write("                <form action=\"UpdateCustomerServlet\" method=\"post\">\n");
      out.write("                    <input type=\"hidden\" name=\"id\" value=\"");
      out.print( customerId);
      out.write("\" />\n");
      out.write("                    <td colspan=\"6\">\n");
      out.write("                        <table style=\"width:100%; border:none;\">\n");
      out.write("                            <tr>\n");
      out.write("                                <td><input type=\"text\" name=\"name\" value=\"");
      out.print( name);
      out.write("\" required></td>\n");
      out.write("                                <td><input type=\"text\" name=\"contact\" value=\"");
      out.print( contact);
      out.write("\" required></td>\n");
      out.write("                                <td><input type=\"email\" name=\"email\" value=\"");
      out.print( email);
      out.write("\" required></td>\n");
      out.write("                                <td><input type=\"text\" name=\"address\" value=\"");
      out.print( address);
      out.write("\" required></td>\n");
      out.write("                                <td colspan=\"2\"><button type=\"submit\">Update</button></td>\n");
      out.write("                            </tr>\n");
      out.write("                        </table>\n");
      out.write("                    </td>\n");
      out.write("                </form>\n");
      out.write("                </tr>\n");
      out.write("                ");

                        }
                    } catch (Exception e) {
                        out.println("<tr><td colspan='6'>Error loading data: " + e.getMessage() + "</td></tr>");
                    } finally {
                        if (rs != null) {
                            rs.close();
                        }
                        if (stmt != null) {
                            stmt.close();
                        }
                        if (conn != null) {
                            conn.close();
                        }
                    }
                
      out.write("\n");
      out.write("                </tbody>\n");
      out.write("            </table>\n");
      out.write("        </div>\n");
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
