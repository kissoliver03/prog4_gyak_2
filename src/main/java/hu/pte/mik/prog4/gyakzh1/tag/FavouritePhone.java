package hu.pte.mik.prog4.gyakzh1.tag;

import hu.pte.mik.prog4.gyakzh1.model.Phone;
import hu.pte.mik.prog4.gyakzh1.service.PhoneService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.PageContext;
import jakarta.servlet.jsp.tagext.SimpleTagSupport;

import javax.naming.Context;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.stream.Stream;

public class FavouritePhone extends SimpleTagSupport {
    private final PhoneService phoneService = new PhoneService();


    @Override
    public void doTag() throws JspException, IOException {
        JspWriter out = getJspContext().getOut();
        var context = (PageContext) getJspContext();
        var request = (HttpServletRequest) context.getRequest();

        var favourite = Optional.ofNullable(request.getCookies())
                .map(Stream::of)
                .orElse(Stream.empty())
                .filter(cookie -> cookie.getName().equals("favouriteid"))
                .findFirst()
                .map(cookie -> URLDecoder.decode(cookie.getValue(), StandardCharsets.UTF_8))
                .orElse(null);

        if (favourite != null) {
            Long favouriteId = Long.parseLong(favourite);
            Phone favouritePhone = phoneService.findById(favouriteId);

            if(favouritePhone != null){
                out.println("Your favourite phone is " + "(" + favouritePhone.getType() + ")" );
            }
            else{
                out.println("Your favourite phone is not found!");
            }
        }
        else{
            out.println("You don't have a favourite phone yet!");
        }
    }
}
