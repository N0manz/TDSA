package mirea.tdsa1.Controllers;


import jakarta.validation.Valid;
import mirea.tdsa1.DTO.FeedBackResponse;
import mirea.tdsa1.Models.FeedBack;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RequestMapping("/api")
@RestController
public class FeedbackController {


    private final List<FeedBack> feedbacks = new ArrayList<>();

    private final List<String> bannedWords = List.of(
            "кринж", "рофл", "вайб"
    );

    @PostMapping("/feedback")
    public Object addFeedback(@Valid @RequestBody FeedBack feedBack) {

        String lowerMessage = feedBack.getMessage().toLowerCase();

        for (String word : bannedWords) {
            if (lowerMessage.contains(word)) {
                throw new IllegalArgumentException("Использование недопустимых слов");
            }
        }

        feedbacks.add(feedBack);

        return new Object() {
            public final String message =
                    "Спасибо, " + feedBack.getName() + "! Ваш отзыв сохранён.";
        };
    }
}



