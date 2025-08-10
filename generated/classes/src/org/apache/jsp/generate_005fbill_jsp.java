package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class generate_005fbill_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("        <title>Generate Bill | Pahana Edu</title>\n");
      out.write("        <style>\n");
      out.write("            * { box-sizing: border-box; }\n");
      out.write("            body {\n");
      out.write("                margin: 0;\n");
      out.write("                padding: 0;\n");
      out.write("                font-family: 'Segoe UI', sans-serif;\n");
      out.write("                background: url(\"images/bg2.jpg\") no-repeat center center fixed;\n");
      out.write("                background-size: cover;\n");
      out.write("            }\n");
      out.write("            .container {\n");
      out.write("                display: flex;\n");
      out.write("                padding: 20px;\n");
      out.write("                gap: 20px;\n");
      out.write("            }\n");
      out.write("            .left-panel, .right-panel {\n");
      out.write("                background: rgba(255, 255, 255, 0.1);\n");
      out.write("                backdrop-filter: blur(12px);\n");
      out.write("                padding: 20px;\n");
      out.write("                border-radius: 20px;\n");
      out.write("                box-shadow: 0 0 20px rgba(0,0,0,0.2);\n");
      out.write("                overflow-y: auto;\n");
      out.write("                max-height: 90vh;\n");
      out.write("            }\n");
      out.write("            .left-panel { flex: 1.3; }\n");
      out.write("            .right-panel { flex: 2; }\n");
      out.write("\n");
      out.write("            .category-title {\n");
      out.write("                font-size: 18px;\n");
      out.write("                font-weight: bold;\n");
      out.write("                margin: 20px 0 10px;\n");
      out.write("                color: #000;\n");
      out.write("                border-bottom: 1px solid #ccc;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .item-bar {\n");
      out.write("                background: #fff;\n");
      out.write("                margin-bottom: 10px;\n");
      out.write("                padding: 10px 15px;\n");
      out.write("                display: flex;\n");
      out.write("                justify-content: space-between;\n");
      out.write("                border-radius: 10px;\n");
      out.write("                cursor: pointer;\n");
      out.write("                box-shadow: 0 0 5px rgba(0,0,0,0.1);\n");
      out.write("                transition: 0.3s;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .item-bar:hover {\n");
      out.write("                background-color: #fceba1;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .cart-item {\n");
      out.write("                background: #fff;\n");
      out.write("                padding: 12px 15px;\n");
      out.write("                border-radius: 8px;\n");
      out.write("                margin-bottom: 12px;\n");
      out.write("                display: flex;\n");
      out.write("                align-items: center;\n");
      out.write("                justify-content: space-between;\n");
      out.write("                gap: 15px;\n");
      out.write("                box-shadow: 0 0 5px rgba(0,0,0,0.1);\n");
      out.write("            }\n");
      out.write("\n");
      out.write("\n");
      out.write("            .cart-item input[type=number] {\n");
      out.write("                width: 60px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            input, select, button {\n");
      out.write("                padding: 10px;\n");
      out.write("                width: 100%;\n");
      out.write("                margin-bottom: 15px;\n");
      out.write("                border-radius: 8px;\n");
      out.write("                border: none;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .total-section {\n");
      out.write("                font-size: 18px;\n");
      out.write("                font-weight: bold;\n");
      out.write("                margin: 15px 0;\n");
      out.write("                color: #000;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            button {\n");
      out.write("                background: #ffaa00;\n");
      out.write("                color: #000;\n");
      out.write("                font-weight: bold;\n");
      out.write("                cursor: pointer;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            button:hover {\n");
      out.write("                background-color: #e69500;\n");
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
      out.write("            <!-- LEFT PANEL -->\n");
      out.write("            <div class=\"left-panel\">\n");
      out.write("                <h2>Available Items</h2>\n");
      out.write("                ");

                    try {
                        Class.forName("com.mysql.cj.jdbc.Driver");
                        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/pahana_billing", "root", "");

                        String[] categories = {"School Books", "Stationery", "Charts"};

                        for (String category : categories) {
                
      out.write("\n");
      out.write("                <div class=\"category-title\">");
      out.print( category);
      out.write("</div>\n");
      out.write("                ");

                    PreparedStatement ps = conn.prepareStatement("SELECT * FROM items WHERE category=?");
                    ps.setString(1, category);
                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                        String itemName = rs.getString("name");
                        double price = rs.getDouble("price");
                
      out.write("\n");
      out.write("                <div class=\"item-bar\" onclick=\"addToCart('");
      out.print( itemName);
      out.write("', ");
      out.print( price);
      out.write(")\">\n");
      out.write("                    <span>");
      out.print( itemName);
      out.write("</span>\n");
      out.write("                    <span>LKR ");
      out.print( price);
      out.write("</span>\n");
      out.write("                </div>\n");
      out.write("                ");

                            }
                            rs.close();
                            ps.close();
                        }
                        conn.close();
                    } catch (Exception e) {
                        out.println("<p style='color:red;'>Database Error: " + e.getMessage() + "</p>");
                    }
                
      out.write("\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <!-- RIGHT PANEL -->\n");
      out.write("            <div class=\"right-panel\">\n");
      out.write("                <h2>Selected Items</h2>\n");
      out.write("                <div id=\"cart\"></div>\n");
      out.write("                <div class=\"total-section\">Total: LKR <span id=\"total\">0.00</span></div>\n");
      out.write("\n");
      out.write("                <h3>Customer Info</h3>\n");
      out.write("                <input type=\"text\" id=\"customerName\" placeholder=\"Customer Name\" />\n");
      out.write("                <input type=\"text\" id=\"customerContact\" placeholder=\"Contact Number\" />\n");
      out.write("\n");
      out.write("                <h3>Payment</h3>\n");
      out.write("                <select id=\"paymentMethod\">\n");
      out.write("                    <option>Cash</option>\n");
      out.write("                    <option>Card</option>\n");
      out.write("                </select>\n");
      out.write("                <input type=\"number\" id=\"payingAmount\" placeholder=\"Paying Amount\" oninput=\"onPayingInputChange(this)\" />\n");
      out.write("                <div class=\"total-section\">Balance: LKR <span id=\"balance\">0.00</span></div>\n");
      out.write("\n");
      out.write("                <button onclick=\"generateInvoice()\">Generate Invoice</button>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <script>\n");
      out.write("            let cart = [];\n");
      out.write("\n");
      out.write("            function addToCart(name, price) {\n");
      out.write("                const existing = cart.find(item => item.name === name);\n");
      out.write("                if (existing) {\n");
      out.write("                    existing.qty++;\n");
      out.write("                } else {\n");
      out.write("                    cart.push({name, price, qty: 1});\n");
      out.write("                }\n");
      out.write("                renderCart();\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            function renderCart() {\n");
      out.write("                const cartDiv = document.getElementById(\"cart\");\n");
      out.write("                cartDiv.innerHTML = \"\";\n");
      out.write("                let total = 0;\n");
      out.write("\n");
      out.write("                cart.forEach((item, index) => {\n");
      out.write("                    const itemTotal = item.qty * item.price;\n");
      out.write("                    total += itemTotal;\n");
      out.write("\n");
      out.write("                    const row = document.createElement(\"div\");\n");
      out.write("                    row.style.display = \"flex\";\n");
      out.write("                    row.style.alignItems = \"center\";\n");
      out.write("                    row.style.justifyContent = \"space-between\";\n");
      out.write("                    row.style.padding = \"6px 0\";\n");
      out.write("                    row.style.borderBottom = \"1px solid #ccc\";\n");
      out.write("                    row.style.fontSize = \"15px\";\n");
      out.write("\n");
      out.write("                    // Name\n");
      out.write("                    const name = document.createElement(\"div\");\n");
      out.write("                    name.textContent = item.name;\n");
      out.write("                    name.style.flex = \"2\";\n");
      out.write("\n");
      out.write("                    // Quantity Controls\n");
      out.write("                    const qtyBox = document.createElement(\"div\");\n");
      out.write("                    qtyBox.style.display = \"flex\";\n");
      out.write("                    qtyBox.style.alignItems = \"center\";\n");
      out.write("                    qtyBox.style.gap = \"5px\";\n");
      out.write("\n");
      out.write("                    const minusBtn = document.createElement(\"button\");\n");
      out.write("                    minusBtn.textContent = \"−\";\n");
      out.write("                    minusBtn.style.width = \"30px\";\n");
      out.write("                    minusBtn.style.padding = \"2px 0\";\n");
      out.write("                    minusBtn.onclick = () => {\n");
      out.write("                        if (item.qty > 1) {\n");
      out.write("                            item.qty--;\n");
      out.write("                            renderCart();\n");
      out.write("                        }\n");
      out.write("                    };\n");
      out.write("\n");
      out.write("                    const qtyInput = document.createElement(\"input\");\n");
      out.write("                    qtyInput.type = \"number\";\n");
      out.write("                    qtyInput.min = \"1\";\n");
      out.write("                    qtyInput.value = item.qty;\n");
      out.write("                    qtyInput.style.width = \"40px\";\n");
      out.write("                    qtyInput.style.textAlign = \"center\";\n");
      out.write("                    qtyInput.onchange = () => updateQty(index, qtyInput.value);\n");
      out.write("\n");
      out.write("                    const plusBtn = document.createElement(\"button\");\n");
      out.write("                    plusBtn.textContent = \"+\";\n");
      out.write("                    plusBtn.style.width = \"30px\";\n");
      out.write("                    plusBtn.style.padding = \"2px 0\";\n");
      out.write("                    plusBtn.onclick = () => {\n");
      out.write("                        item.qty++;\n");
      out.write("                        renderCart();\n");
      out.write("                    };\n");
      out.write("\n");
      out.write("                    qtyBox.appendChild(minusBtn);\n");
      out.write("                    qtyBox.appendChild(qtyInput);\n");
      out.write("                    qtyBox.appendChild(plusBtn);\n");
      out.write("\n");
      out.write("                    // Total Price\n");
      out.write("                    const price = document.createElement(\"div\");\n");
      out.write("                    price.textContent = `");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${itemTotal.toFixed(2)}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("`;\n");
      out.write("                    price.style.flex = \"1\";\n");
      out.write("                    price.style.textAlign = \"right\";\n");
      out.write("                    price.style.marginRight = \"10px\";\n");
      out.write("\n");
      out.write("                    // Delete Icon\n");
      out.write("                    const del = document.createElement(\"span\");\n");
      out.write("                    del.innerHTML = \"🗑\";\n");
      out.write("                    del.style.cursor = \"pointer\";\n");
      out.write("                    del.style.color = \"red\";\n");
      out.write("                    del.onclick = () => {\n");
      out.write("                        cart.splice(index, 1);\n");
      out.write("                        renderCart();\n");
      out.write("                    };\n");
      out.write("\n");
      out.write("                    row.appendChild(name);\n");
      out.write("                    row.appendChild(qtyBox);\n");
      out.write("                    row.appendChild(price);\n");
      out.write("                    row.appendChild(del);\n");
      out.write("\n");
      out.write("                    cartDiv.appendChild(row);\n");
      out.write("                });\n");
      out.write("\n");
      out.write("                document.getElementById(\"total\").innerText = total.toFixed(2);\n");
      out.write("                calculateBalance(document.getElementById(\"payingAmount\").value);\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            function calculateBalance(paying) {\n");
      out.write("                const total = parseFloat(document.getElementById(\"total\").innerText);\n");
      out.write("                const balance = parseFloat(paying || 0) - total;\n");
      out.write("                document.getElementById(\"balance\").innerText = balance.toFixed(2);\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            function onPayingInputChange(input) {\n");
      out.write("                calculateBalance(input.value);\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            function generateInvoice() {\n");
      out.write("                const customerName = document.getElementById(\"customerName\").value.trim();\n");
      out.write("                const customerContact = document.getElementById(\"customerContact\").value.trim();\n");
      out.write("                const paymentMethod = document.getElementById(\"paymentMethod\").value;\n");
      out.write("                const paid = parseFloat(document.getElementById(\"payingAmount\").value);\n");
      out.write("                const total = parseFloat(document.getElementById(\"total\").innerText);\n");
      out.write("\n");
      out.write("                if (!customerName || !customerContact || isNaN(paid)) {\n");
      out.write("                    alert(\"Please fill all required fields.\");\n");
      out.write("                    return;\n");
      out.write("                }\n");
      out.write("\n");
      out.write("                const data = {\n");
      out.write("                    customerName,\n");
      out.write("                    customerContact,\n");
      out.write("                    paymentMethod,\n");
      out.write("                    paidAmount: paid,\n");
      out.write("                    balance: paid - total,\n");
      out.write("                    totalAmount: total,\n");
      out.write("                    cartItems: cart\n");
      out.write("                };\n");
      out.write("\n");
      out.write("                fetch('save_bill.jsp', {\n");
      out.write("                    method: \"POST\",\n");
      out.write("                    headers: {\n");
      out.write("                        \"Content-Type\": \"application/json\"\n");
      out.write("                    },\n");
      out.write("                    body: JSON.stringify(data)\n");
      out.write("                }).then(res => res.text())\n");
      out.write("                        .then(response => {\n");
      out.write("                            alert(response);\n");
      out.write("                            // clear cart and fields\n");
      out.write("                            cart = [];\n");
      out.write("                            renderCart();\n");
      out.write("                            document.getElementById(\"customerName\").value = \"\";\n");
      out.write("                            document.getElementById(\"customerContact\").value = \"\";\n");
      out.write("                            document.getElementById(\"payingAmount\").value = \"\";\n");
      out.write("                            document.getElementById(\"balance\").innerText = \"0.00\";\n");
      out.write("                        });\n");
      out.write("            }\n");
      out.write("\n");
      out.write("        </script>\n");
      out.write("\n");
      out.write("    </body>\n");
      out.write("</html>");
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
