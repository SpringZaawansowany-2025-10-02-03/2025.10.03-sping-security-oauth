package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return "<h1>Spring Boot Books API</h1>" +
               "<p>Aplikacja z OAuth2 GitHub</p>" +
               "<p><a href='/oauth2/authorization/github'>Zaloguj się przez GitHub</a></p>" +
               "<p><a href='/api/books'>API Books (wymaga autoryzacji)</a></p>" +
               "<p><a href='/h2-console'>H2 Database Console</a></p>";
    }

    @GetMapping("/error")
    @ResponseBody
    public String error() {
        return "<h1>Błąd logowanie</h1>";
    }
}
