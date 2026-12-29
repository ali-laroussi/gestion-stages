package tn.iit.stages.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import tn.iit.stages.controller.mvc.AdminMvcController;
import tn.iit.stages.controller.mvc.EnseignantMvcController;
import tn.iit.stages.controller.mvc.EtudiantMvcController;
import tn.iit.stages.controller.mvc.LoginController;

@ControllerAdvice(assignableTypes = {
        AdminMvcController.class,
        EnseignantMvcController.class,
        EtudiantMvcController.class,
        LoginController.class
})
public class MvcExceptionHandler {

    @ExceptionHandler({ResourceNotFoundException.class, BusinessException.class})
    public String handle(RuntimeException ex, Model model) {
        model.addAttribute("message", ex.getMessage());
        return "erreur";
    }
}
