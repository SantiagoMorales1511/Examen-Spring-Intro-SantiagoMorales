package com.iot.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AlertServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String type = req.getParameter("type");
        resp.setContentType("text/html;charset=UTF-8");
        resp.getWriter().println("<html><body>");
        if ("range".equals(type)) {
            resp.getWriter().println("<h2>Alerta: El valor está fuera del rango permitido del dispositivo.</h2>");
        } else if ("timestamp".equals(type)) {
            resp.getWriter().println("<h2>Alerta: Ya existe una medición con el mismo timestamp para este dispositivo.</h2>");
        } else if ("time".equals(type)) {
            resp.getWriter().println("<h2>Alerta: La medición no cumple el intervalo de tiempo permitido.</h2>");
        } else {
            resp.getWriter().println("<h2>Alerta desconocida.</h2>");
        }
        resp.getWriter().println("<a href='addMeasurement'>Volver</a>");
        resp.getWriter().println("</body></html>");
    }
}
