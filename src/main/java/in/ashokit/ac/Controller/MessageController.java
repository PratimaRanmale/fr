package in.ashokit.ac.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MessageController {

    @GetMapping("/welcome")
    public String getwelcomeMsg() {
        int i = 10 / 0;   // ArithmeticException (DO NOT catch)
        return "welcome";
    }

    @GetMapping("/greet")
    public String getGreetMsg() {
        String s = null;
        s.length();      // NullPointerException
        return "greet";
    }

    @ExceptionHandler(ArithmeticException.class)
    public ModelAndView handlerAE(ArithmeticException ex) {
        ModelAndView mav = new ModelAndView("error");
        mav.addObject("msg", ex.getMessage());
        return mav;
    }
}
