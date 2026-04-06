package hu.pte.mik.prog4.gyakzh1.servlet;

import hu.pte.mik.prog4.gyakzh1.model.Phone;
import hu.pte.mik.prog4.gyakzh1.repository.PhoneRepository;
import hu.pte.mik.prog4.gyakzh1.service.PhoneService;
import hu.pte.mik.prog4.gyakzh1.util.IdProvider;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class ListPhoneServlet extends HttpServlet {
    private final PhoneService phoneService = new PhoneService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Phone> phoneList = phoneService.findAll();

        req.setAttribute("phoneList", phoneList);
        req.getRequestDispatcher("/list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String favouriteId = req.getParameter("favouriteid");
        if(favouriteId != null){
            Cookie cookie = new Cookie("favouriteid", URLEncoder.encode(favouriteId, StandardCharsets.UTF_8));
            resp.addCookie(cookie);
        }
        resp.sendRedirect(req.getContextPath() + "/list");
    }
}
