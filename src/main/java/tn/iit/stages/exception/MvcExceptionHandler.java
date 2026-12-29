package tn.iit.stages.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice(basePackages = "tn.iit.stages.controller.mvc")
public class MvcExceptionHandler {

    @ExceptionHandler({ResourceNotFoundException.class, BusinessException.class})
    public String handle(RuntimeException ex, Model model) {
        model.addAttribute("message", ex.getMessage());
        return "erreur";
    }
}
