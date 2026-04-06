package hu.pte.mik.prog4.gyakzh1.servlet;

import hu.pte.mik.prog4.gyakzh1.model.Phone;
import hu.pte.mik.prog4.gyakzh1.service.PhoneService;
import hu.pte.mik.prog4.gyakzh1.util.IdProvider;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class AddPhoneServlet extends HttpServlet {
    private final PhoneService phoneService = new PhoneService();
    private final IdProvider idProvider = IdProvider.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String phoneId = req.getParameter("updateid");
        Phone phone = null;

        if(phoneId != null && !phoneId.isEmpty()){
            try{
                Long id = Long.parseLong(phoneId);
                phone = this.phoneService.findById(id);
            }
            catch(Exception e){
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }
            req.setAttribute("phone", phone);
            req.getRequestDispatcher("/newPhone.jsp").forward(req, resp);
        }

        req.getRequestDispatcher("/newPhone.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String manufacturer = req.getParameter("manufacturer");
        String type = req.getParameter("type");
        String imei = req.getParameter("imei");

        try{
            if(req.getParameter("updateid") == null || req.getParameter("updateid").isEmpty()){
                this.phoneService.save(null, manufacturer, type, imei);
            }
            else{
                Long id = Long.parseLong(req.getParameter("updateid"));
                this.phoneService.save(id, manufacturer, type, imei);
            }
        }
        catch(Exception e){
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }

        resp.sendRedirect(req.getContextPath() + "/list");
    }
}
