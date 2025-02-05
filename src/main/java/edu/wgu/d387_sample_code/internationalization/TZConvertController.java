package edu.wgu.d387_sample_code.internationalization;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Created this entire file for B3B

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class TZConvertController {

    @GetMapping("/presentation")
    public ResponseEntity announcePresentation() {
        String announcement = "ATTENTION ALL CUSTOMERS: There is an important presentation beginning at: " + TZConvert.getTime();
        return new ResponseEntity (announcement, HttpStatus.OK);
    }
}

// Created this entire file for B3B