package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class view_005fitems_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("        <title>View Items | Pahana Edu</title>\n");
      out.write("        <style>\n");
      out.write("            body {\n");
      out.write("                margin: 0;\n");
      out.write("                font-family: 'Segoe UI', sans-serif;\n");
      out.write("                background: url(\"images/bg2.jpg\") no-repeat center center fixed;\n");
      out.write("                background-size: cover;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .container {\n");
      out.write("                padding: 40px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            h2 {\n");
      out.write("                text-align: center;\n");
      out.write("                color: #333;\n");
      out.write("                margin-bottom: 30px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .message {\n");
      out.write("                text-align: center;\n");
      out.write("                font-weight: bold;\n");
      out.write("                margin-bottom: 20px;\n");
      out.write("                padding: 10px;\n");
      out.write("                border-radius: 10px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .message.success {\n");
      out.write("                background-color: rgba(144,238,144,0.2);\n");
      out.write("                color: green;\n");
      out.write("                border-left: 4px solid green;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .message.error {\n");
      out.write("                background-color: rgba(255,182,193,0.2);\n");
      out.write("                color: #fa8072;\n");
      out.write("                border-left: 4px solid #fa8072;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            table {\n");
      out.write("                width: 100%;\n");
      out.write("                border-collapse: collapse;\n");
      out.write("                background-color: rgba(255,255,255,0.95);\n");
      out.write("                box-shadow: 0 0 10px rgba(0,0,0,0.1);\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            th, td {\n");
      out.write("                padding: 14px;\n");
      out.write("                text-align: left;\n");
      out.write("                border-bottom: 1px solid #ddd;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            th {\n");
      out.write("                background-color: #ffaa00;\n");
      out.write("                color: #000;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            tr:hover {\n");
      out.write("                background-color: #f1f1f1;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .action-btn {\n");
      out.write("                padding: 8px 14px;\n");
      out.write("                border: none;\n");
      out.write("                border-radius: 5px;\n");
      out.write("                cursor: pointer;\n");
      out.write("                font-weight: bold;\n");
      out.write("                color: white;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .edit-btn {\n");
      out.write("                background-color: #00b894;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .delete-btn {\n");
      out.write("                background-color: #d63031;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .edit-form {\n");
      out.write("                background-color: #fffde7;\n");
      out.write("                padding: 15px;\n");
      out.write("                margin-top: 10px;\n");
      out.write("                border: 1px solid #ffaa00;\n");
      out.write("                border-radius: 10px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .edit-form input {\n");
      out.write("                padding: 10px;\n");
      out.write("                margin: 8px;\n");
      out.write("                width: 180px;\n");
      out.write("                border-radius: 5px;\n");
      out.write("                border: 1px solid #ccc;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .edit-form button {\n");
      out.write("                background-color: #ffaa00;\n");
      out.write("                border: none;\n");
      out.write("                padding: 10px 20px;\n");
      out.write("                border-radius: 8px;\n");
      out.write("                cursor: pointer;\n");
      out.write("                color: #000;\n");
      out.write("                font-weight: bold;\n");
      out.write("            }\n");
      out.write("        </style>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "navbar.jsp", out, false);
      out.write("\n");
      out.write("\n");
      out.write("        <div class=\"container\">\n");
      out.write("            <h2>Manage Items</h2>\n");
      out.write("\n");
      out.write("            ");

                String success = request.getParameter("success");
                String error = request.getParameter("error");
                if (success != null) {
            
      out.write("\n");
      out.write("            <div class=\"message success\">");
      out.print( success);
      out.write("</div>\n");
      out.write("            ");
 } else if (error != null) {
      out.write("\n");
      out.write("            <div class=\"message error\">");
      out.print( error);
      out.write("</div>\n");
      out.write("            ");
 } 
      out.write("\n");
      out.write("\n");
      out.write("            <table>\n");
      out.write("                <tr>\n");
      out.write("                    <th>ID</th>\n");
      out.write("                    <th>Name</th>\n");
      out.write("                    <th>Category</th>\n");
      out.write("                    <th>Price (LKR)</th>\n");
      out.write("                    <th>Stock</th>\n");
      out.write("                    <th>Actions</th>\n");
      out.write("                </tr>\n");
      out.write("\n");
      out.write("                ");

                    try {
                        Class.forName("com.mysql.cj.jdbc.Driver");
                        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/pahana_billing", "root", "");
                        Statement stmt = conn.createStatement();
                        ResultSet rs = stmt.executeQuery("SELECT * FROM items");

                        while (rs.next()) {
                            int id = rs.getInt("id");
                            String name = rs.getString("name");
                            String category = rs.getString("category");
                            double price = rs.getDouble("price");
                            int stock = rs.getInt("stock");
                
      out.write("\n");
      out.write("                <tr>\n");
      out.write("                    <td>");
      out.print( id);
      out.write("</td>\n");
      out.write("                    <td>");
      out.print( name);
      out.write("</td>\n");
      out.write("                    <td>");
      out.print( category);
      out.write("</td>\n");
      out.write("                    <td>");
      out.print( price);
      out.write("</td>\n");
      out.write("                    <td>");
      out.print( stock);
      out.write("</td>\n");
      out.write("                    <td>\n");
      out.write("                        <form action=\"DeleteItemServlet\" method=\"post\" style=\"display:inline;\">\n");
      out.write("                            <input type=\"hidden\" name=\"id\" value=\"");
      out.print( id);
      out.write("\" />\n");
      out.write("                            <button type=\"submit\" class=\"action-btn delete-btn\">Delete</button>\n");
      out.write("                        </form>\n");
      out.write("\n");
      out.write("                        <button onclick=\"toggleEditForm(");
      out.print( id);
      out.write(")\" class=\"action-btn edit-btn\">Edit</button>\n");
      out.write("                    </td>\n");
      out.write("                </tr>\n");
      out.write("                <tr id=\"edit-form-");
      out.print( id);
      out.write("\" style=\"display:none;\">\n");
      out.write("                    <td colspan=\"6\">\n");
      out.write("                        <form class=\"edit-form\" action=\"UpdateItemServlet\" method=\"post\">\n");
      out.write("                            <input type=\"hidden\" name=\"id\" value=\"");
      out.print( id);
      out.write("\">\n");
      out.write("                            <input type=\"text\" name=\"name\" value=\"");
      out.print( name);
      out.write("\" required>\n");
      out.write("                            <input type=\"text\" name=\"category\" value=\"");
      out.print( category);
      out.write("\" required>\n");
      out.write("                            <input type=\"number\" name=\"price\" value=\"");
      out.print( price);
      out.write("\" step=\"0.01\" required>\n");
      out.write("                            <input type=\"number\" name=\"stock\" value=\"");
      out.print( stock);
      out.write("\" required>\n");
      out.write("                            <button type=\"submit\">Update</button>\n");
      out.write("                        </form>\n");
      out.write("                    </td>\n");
      out.write("                </tr>\n");
      out.write("                ");

                        }
                        rs.close();
                        stmt.close();
                        conn.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                
      out.write("\n");
      out.write("            </table>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <script>\n");
      out.write("            function toggleEditForm(id) {\n");
      out.write("                const formRow = document.getElementById(\"edit-form-\" + id);\n");
      out.write("                formRow.style.display = formRow.style.display === \"none\" ? \"table-row\" : \"none\";\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            // Hide messages after 5 seconds\n");
      out.write("            setTimeout(() => {\n");
      out.write("                document.querySelectorAll(\".message\").forEach(div => div.style.display = 'none');\n");
      out.write("            }, 5000);\n");
      out.write("        </script>\n");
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
