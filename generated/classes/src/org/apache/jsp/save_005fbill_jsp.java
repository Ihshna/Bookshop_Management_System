package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import org.json.JSONObject;
import org.json.JSONArray;

public final class save_005fbill_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/html");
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
      out.write("\n");

    try {
        BufferedReader reader = new BufferedReader(new InputStreamReader(request.getInputStream()));
        StringBuilder jsonBuffer = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            jsonBuffer.append(line);
        }

        JSONObject data = new JSONObject(jsonBuffer.toString());

        String customerName = data.getString("customerName");
        String customerContact = data.getString("customerContact");
        String paymentMethod = data.getString("paymentMethod");
        double paidAmount = data.getDouble("paidAmount");
        double balance = data.getDouble("balance");
        double totalAmount = data.getDouble("totalAmount");
        JSONArray cartItems = data.getJSONArray("cartItems");

        // Connect to DB
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/pahana_billing", "root", "");

        // Insert into bills table
        PreparedStatement ps = conn.prepareStatement("INSERT INTO bills (customer_name, customer_contact, payment_method, paid_amount, balance, total_amount) VALUES (?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, customerName);
        ps.setString(2, customerContact);
        ps.setString(3, paymentMethod);
        ps.setDouble(4, paidAmount);
        ps.setDouble(5, balance);
        ps.setDouble(6, totalAmount);
        ps.executeUpdate();

        ResultSet generatedKeys = ps.getGeneratedKeys();
        int billId = 0;
        if (generatedKeys.next()) {
            billId = generatedKeys.getInt(1);
        }

        // Insert each item
        PreparedStatement itemStmt = conn.prepareStatement("INSERT INTO bill_items (bill_id, item_name, price, quantity) VALUES (?, ?, ?, ?)");
        for (int i = 0; i < cartItems.length(); i++) {
            JSONObject item = cartItems.getJSONObject(i);
            itemStmt.setInt(1, billId);
            itemStmt.setString(2, item.getString("name"));
            itemStmt.setDouble(3, item.getDouble("price"));
            itemStmt.setInt(4, item.getInt("qty"));
            itemStmt.executeUpdate();
        }

        out.print("Bill saved successfully!");
        conn.close();
    } catch (Exception e) {
        out.print("Error: " + e.getMessage());
    }

      out.write('\n');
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
