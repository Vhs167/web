package lab4.controller;

import jakarta.servlet.http.HttpSession;
import lab4.model.CheckResult;
import lab4.service.AreaCheckService;
import lab4.service.InvalidPointException;
import lab4.service.PointValidator;
import lab4.storage.ResultStorage;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;

@Controller
@RequestMapping("/main")
public class MainController {

    private final ResultStorage resultStorage;
    private final AreaCheckService areaCheckService;
    private final PointValidator pointValidator;

    public MainController(ResultStorage resultStorage,
                          AreaCheckService areaCheckService,
                          PointValidator pointValidator) {
        this.resultStorage = resultStorage;
        this.areaCheckService = areaCheckService;
        this.pointValidator = pointValidator;
    }

    @GetMapping
    public String page(@RequestParam(required = false) String r, Model model, HttpSession session) {
        if (r == null) {
            r = (String) session.getAttribute("selectedR");
        }

        model.addAttribute("results", resultStorage.getAll());
        model.addAttribute("currentR", r);

        return "main";
    }


    @GetMapping("/check")
    public String check(@RequestParam(required = false) String x,
                        @RequestParam(required = false) String y,
                        @RequestParam(required = false) String r,
                        HttpSession session,
                        RedirectAttributes redirect) {
        long start = System.nanoTime();
        try {
            BigDecimal px = pointValidator.parseX(x);
            BigDecimal py = pointValidator.parseY(y);
            BigDecimal pr = pointValidator.parseR(r);

            session.setAttribute("selectedR", pr.stripTrailingZeros().toPlainString());

            boolean hit = areaCheckService.checkHit(px, py, pr);
            resultStorage.add(new CheckResult(px, py, pr, hit,
                    ZonedDateTime.now(), System.nanoTime() - start));


        } catch (InvalidPointException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/main";
    }

    @ModelAttribute("allowedX")
    public List<BigDecimal> allowedX() {
        return pointValidator.getAllowedX();
    }

    @ModelAttribute("allowedR")
    public List<String> allowedR() {
        return pointValidator.getAllowedR().stream()
                .map(BigDecimal::toPlainString)
                .toList();
    }
}
