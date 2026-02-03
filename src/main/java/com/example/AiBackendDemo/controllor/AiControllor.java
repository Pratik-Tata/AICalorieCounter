package com.example.AiBackendDemo.controllor;

import com.example.AiBackendDemo.service.AiSummaryService;
import com.example.AiBackendDemo.service.CalorieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/ai")
public class AiControllor {

    CalorieService calorieService;

    @Autowired
    public AiControllor(CalorieService calorieService){
        this.calorieService = calorieService;
    }

    @PostMapping("/calorie")
    public String summarize(@RequestBody String text){
        return calorieService.countCalories(text);
    }
}
