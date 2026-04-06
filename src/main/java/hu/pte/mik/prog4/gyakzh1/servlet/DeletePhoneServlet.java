package hu.pte.mik.prog4.gyakzh1.servlet;

import hu.pte.mik.prog4.gyakzh1.service.PhoneService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class DeletePhoneServlet extends HttpServlet {
    private final PhoneService phoneService = new PhoneService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long phoneId = Long.parseLong(req.getParameter("deleteid"));
        try{
            this.phoneService.deleteById(phoneId);
        }
        catch(Exception e){
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }

        resp.sendRedirect(req.getContextPath() + "/list");
    }
}
