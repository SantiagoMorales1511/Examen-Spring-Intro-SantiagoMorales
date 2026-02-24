package com.iot.servlet;

import com.iot.service.AddResult;
import com.iot.service.DeviceMeasurementService;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AddMeasurementServlet extends HttpServlet {
    private DeviceMeasurementService service;

    @Override
    public void init() throws ServletException {
        WebApplicationContext ctx = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        service = ctx.getBean(DeviceMeasurementService.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        resp.getWriter().println("<html><body>");
        resp.getWriter().println("<h2>Agregar medición</h2>");
        resp.getWriter().println("<form method='post' action='addMeasurement'>");
        resp.getWriter().println("ID dispositivo: <input type='number' name='deviceId'><br>");
        resp.getWriter().println("Timestamp (ms): <input type='number' name='timestamp'><br>");
        resp.getWriter().println("Valor: <input type='text' name='valor'><br>");
        resp.getWriter().println("<input type='submit' value='Enviar'>");
        resp.getWriter().println("</form>");
        resp.getWriter().println("<a href='listMeasurements'>Ver mediciones</a>");
        resp.getWriter().println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String deviceIdStr = req.getParameter("deviceId");
        String timestampStr = req.getParameter("timestamp");
        String valorStr = req.getParameter("valor");
        if (deviceIdStr == null || timestampStr == null || valorStr == null) {
            resp.sendRedirect("alert?type=range");
            return;
        }
        try {
            Integer deviceId = Integer.parseInt(deviceIdStr);
            long timestamp = Long.parseLong(timestampStr);
            double valor = Double.parseDouble(valorStr);
            AddResult result = service.addMeasurement(deviceId, timestamp, valor);
            if (result == AddResult.OK) {
                resp.sendRedirect("listMeasurements");
            } else if (result == AddResult.RANGE) {
                resp.sendRedirect("alert?type=range");
            } else if (result == AddResult.DUPLICATE_TIMESTAMP) {
                resp.sendRedirect("alert?type=timestamp");
            } else {
                resp.sendRedirect("alert?type=time");
            }
        } catch (NumberFormatException e) {
            resp.sendRedirect("alert?type=range");
        }
    }
}
