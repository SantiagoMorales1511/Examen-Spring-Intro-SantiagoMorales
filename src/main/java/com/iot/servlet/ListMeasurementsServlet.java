package com.iot.servlet;

import com.iot.model.Measurement;
import com.iot.service.DeviceMeasurementService;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class ListMeasurementsServlet extends HttpServlet {
    private DeviceMeasurementService service;

    @Override
    public void init() throws ServletException {
        WebApplicationContext ctx = WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        service = ctx.getBean(DeviceMeasurementService.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Measurement> list = service.findAllMeasurements();
        resp.setContentType("text/html;charset=UTF-8");
        resp.getWriter().println("<html><body>");
        resp.getWriter().println("<h2>Listado de mediciones</h2>");
        resp.getWriter().println("<table border='1'><tr><th>ID</th><th>deviceId</th><th>timestamp</th><th>valor</th></tr>");
        for (Measurement m : list) {
            resp.getWriter().println("<tr><td>" + m.getId() + "</td><td>" + m.getDeviceId() + "</td><td>" + m.getTimestamp() + "</td><td>" + m.getValor() + "</td></tr>");
        }
        resp.getWriter().println("</table>");
        resp.getWriter().println("<a href='addMeasurement'>Agregar medición</a>");
        resp.getWriter().println("</body></html>");
    }
}
