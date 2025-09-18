package bd.edu.seu.portfolio.contactController;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Random;

@Controller
public class ContactController {

    @GetMapping("/")
    public String contactForm(Model model) {
        // Generate CAPTCHA
        Random rand = new Random();
        int a = rand.nextInt(10);
        int b = rand.nextInt(10);
        model.addAttribute("captchaQuestion", a + " + " + b + " = ?");
        model.addAttribute("captchaExpected", String.valueOf(a + b));
        return "/index";
    }

    @PostMapping("/")
    public String submitContact(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String message,
            @RequestParam String captchaAnswer,
            @RequestParam String captchaExpected,
            Model model,
            RedirectAttributes redirectAttributes) {


        boolean hasErrors = false;

        if (name == null || name.trim().isEmpty()) {
            model.addAttribute("nameError", "Name is required");
            hasErrors = true;
        }

        if (message == null || message.trim().isEmpty()) {
            model.addAttribute("messageError", "Message is required");
            hasErrors = true;
        }

        if ((email == null || email.trim().isEmpty()) && (phone == null || phone.trim().isEmpty())) {
            model.addAttribute("emailError", "Email or Phone must be provided");
            model.addAttribute("phoneError", "Email or Phone must be provided");
            hasErrors = true;
        }

        if (!captchaAnswer.equals(captchaExpected)) {
            model.addAttribute("captchaError", "Incorrect CAPTCHA answer");
            hasErrors = true;
        }

        if (hasErrors) {
            // Regenerate CAPTCHA
            Random rand = new Random();
            int a = rand.nextInt(10);
            int b = rand.nextInt(10);
            model.addAttribute("captchaQuestion", a + " + " + b + " = ?");
            model.addAttribute("captchaExpected", String.valueOf(a + b));

            // Repopulate form fields
            model.addAttribute("name", name);
            model.addAttribute("email", email);
            model.addAttribute("phone", phone);
            model.addAttribute("message", message);

            return "/index";
        }


        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Message: " + message);


        redirectAttributes.addFlashAttribute("success", true);
        return "redirect:/";
    }
}
