package com.example.simplehome;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping({"/","/simplehome"})
    public String home() {
        return "<!doctype html>\n" +
                "<html lang=\"en\">\n" +
                "  <head>\n" +
                "    <meta charset=\"UTF-8\" />\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\" />\n" +
                "    <title>Welcome Home</title>\n" +
                "    <link rel=\"preconnect\" href=\"https://fonts.googleapis.com\" />\n" +
                "    <link rel=\"preconnect\" href=\"https://fonts.gstatic.com\" crossorigin />\n" +
                "    <link\n" +
                "      href=\"https://fonts.googleapis.com/css2?family=Outfit:wght@300;500;700&display=swap\"\n" +
                "      rel=\"stylesheet\"\n" +
                "    />\n" +
                "    <style>\n" +
                "      :root {\n" +
                "        --primary-gradient: linear-gradient(135deg, #667eea 0%, #764ba2 100%);\n" +
                "        --glass-bg: rgba(255, 255, 255, 0.1);\n" +
                "        --glass-border: rgba(255, 255, 255, 0.2);\n" +
                "        --text-color: #ffffff;\n" +
                "      }\n" +
                "\n" +
                "      body {\n" +
                "        margin: 0;\n" +
                "        padding: 0;\n" +
                "        font-family: \"Outfit\", sans-serif;\n" +
                "        background: #0f0c29;\n" +
                "        background: linear-gradient(to right, #24243e, #302b63, #0f0c29);\n" +
                "        color: var(--text-color);\n" +
                "        height: 100vh;\n" +
                "        display: flex;\n" +
                "        justify-content: center;\n" +
                "        align-items: center;\n" +
                "        overflow: hidden;\n" +
                "      }\n" +
                "\n" +
                "      .container {\n" +
                "        position: relative;\n" +
                "        z-index: 10;\n" +
                "      }\n" +
                "\n" +
                "      .card {\n" +
                "        background: var(--glass-bg);\n" +
                "        backdrop-filter: blur(16px);\n" +
                "        -webkit-backdrop-filter: blur(16px);\n" +
                "        border: 1px solid var(--glass-border);\n" +
                "        border-radius: 24px;\n" +
                "        padding: 4rem 3rem;\n" +
                "        text-align: center;\n" +
                "        box-shadow: 0 8px 32px 0 rgba(0, 0, 0, 0.37);\n" +
                "        max-width: 500px;\n" +
                "        width: 90%;\n" +
                "        transition: transform 0.3s ease;\n" +
                "      }\n" +
                "\n" +
                "      .card:hover {\n" +
                "        transform: translateY(-5px);\n" +
                "      }\n" +
                "\n" +
                "      h1 {\n" +
                "        font-size: 3.5rem;\n" +
                "        margin-bottom: 0.5rem;\n" +
                "        background: linear-gradient(to right, #fff, #b3cdd1);\n" +
                "        -webkit-background-clip: text;\n" +
                "        -webkit-text-fill-color: transparent;\n" +
                "        font-weight: 700;\n" +
                "        letter-spacing: -1px;\n" +
                "      }\n" +
                "\n" +
                "      p.subtitle {\n" +
                "        font-size: 1.2rem;\n" +
                "        color: rgba(255, 255, 255, 0.8);\n" +
                "        margin-bottom: 2.5rem;\n" +
                "        font-weight: 300;\n" +
                "      }\n" +
                "\n" +
                "      .btn {\n" +
                "        background: var(--primary-gradient);\n" +
                "        border: none;\n" +
                "        padding: 1rem 2.5rem;\n" +
                "        border-radius: 50px;\n" +
                "        color: white;\n" +
                "        font-size: 1rem;\n" +
                "        font-weight: 500;\n" +
                "        cursor: pointer;\n" +
                "        transition: all 0.3s ease;\n" +
                "        box-shadow: 0 4px 15px rgba(0, 0, 0, 0.2);\n" +
                "        text-decoration: none;\n" +
                "        display: inline-block;\n" +
                "      }\n" +
                "\n" +
                "      .btn:hover {\n" +
                "        transform: scale(1.05);\n" +
                "        box-shadow: 0 6px 20px rgba(118, 75, 162, 0.4);\n" +
                "      }\n" +
                "\n" +
                "      /* Decorative Background Orbs */\n" +
                "      .orb {\n" +
                "        position: absolute;\n" +
                "        border-radius: 50%;\n" +
                "        filter: blur(80px);\n" +
                "        z-index: 1;\n" +
                "        animation: float 10s infinite ease-in-out;\n" +
                "      }\n" +
                "\n" +
                "      .orb-1 {\n" +
                "        width: 300px;\n" +
                "        height: 300px;\n" +
                "        background: #764ba2;\n" +
                "        top: -100px;\n" +
                "        left: -100px;\n" +
                "        animation-delay: 0s;\n" +
                "      }\n" +
                "\n" +
                "      .orb-2 {\n" +
                "        width: 400px;\n" +
                "        height: 400px;\n" +
                "        background: #667eea;\n" +
                "        bottom: -150px;\n" +
                "        right: -100px;\n" +
                "        animation-delay: -5s;\n" +
                "      }\n" +
                "\n" +
                "      @keyframes float {\n" +
                "        0% {\n" +
                "          transform: translate(0, 0);\n" +
                "        }\n" +
                "        50% {\n" +
                "          transform: translate(30px, -30px);\n" +
                "        }\n" +
                "        100% {\n" +
                "          transform: translate(0, 0);\n" +
                "        }\n" +
                "      }\n" +
                "    </style>\n" +
                "  </head>\n" +
                "  <body>\n" +
                "    <div class=\"orb orb-1\"></div>\n" +
                "    <div class=\"orb orb-2\"></div>\n" +
                "\n" +
                "    <div class=\"container\">\n" +
                "      <main class=\"card\">\n" +
                "        <h1>Welcome.</h1>\n" +
                "        <p class=\"subtitle\">Experience the next generation of simplicity.</p>\n" +
                "        <a\n" +
                "          href=\"#\"\n" +
                "          class=\"btn\"\n" +
                "          onclick=\"\n" +
                "            alert('You clicked the button!');\n" +
                "            return false;\n" +
                "          \"\n" +
                "          >Get Started</a\n" +
                "        >\n" +
                "      </main>\n" +
                "    </div>\n" +
                "  </body>\n" +
                "</html>";
    }
}
