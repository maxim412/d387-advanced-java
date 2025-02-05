
package edu.wgu.d387_sample_code.internationalization;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@CrossOrigin(origins = "http://localhost:4200") // front end
@RestController
public class WelcomeController {

    @GetMapping("/welcome")

    public ResponseEntity displayWelcome (@RequestParam("lang") String lang) { // html lang parameter
        Locale locale = Locale.forLanguageTag(lang); // locale object
        WelcomeMessage welcomeMessage = new WelcomeMessage(locale); // welcomeMessage
        return new ResponseEntity (welcomeMessage.getWelcomeMessage(), HttpStatus.OK); //
    }
}

// B1B

