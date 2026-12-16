package com.example.ships;

import java.io.IOException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ShipPingServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String host = request.getParameter("host");
        Process ping = Runtime.getRuntime().exec(new String[] {"sh", "-c", "ping -c 1 " + host});
        response.setContentType("text/plain");
        ping.getInputStream().transferTo(response.getOutputStream());
    }
}
