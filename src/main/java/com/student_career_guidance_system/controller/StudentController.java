package com.student_career_guidance_system.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class StudentController {

    // =========================
    // 🔥 TEST API (CHECK BACKEND)
    // =========================
    @GetMapping("/test")
    public String test(){
        return "Backend Working OK";
    }

    // =========================
    // 🎯 CAREER SUGGEST API
    // =========================
    @PostMapping("/suggest")
    public String getCareer(@RequestBody Map<String, String> data) {

        String educationType = data.get("educationType");
        String stream = data.get("stream");
        String course = data.get("course");

        // =========================
        // 🎯 CLASS 12th LOGIC
        // =========================
        if ("class".equals(educationType)) {

            if (stream == null || stream.isEmpty()) {
                return "Please 12th stream select kare (Maths/Bio/Commerce/Arts).";
            }

            switch (stream) {
                case "maths":
                    return "12th Maths: Aap B.Tech, BCA, NDA ya Data Science choose kar sakte ho.";

                case "bio":
                    return "12th Bio: Aap MBBS, BDS, Pharmacy, Nursing ya Physiotherapy choose kar sakte ho.";

                case "commerce":
                    return "12th Commerce: Aap B.Com, BBA, CA, Banking ya Economics choose kar sakte ho.";

                case "arts":
                    return "12th Arts: Aap UPSC, BA, Teaching, Journalism ya Law choose kar sakte ho.";

                default:
                    return "Invalid stream select kiya hai.";
            }
        }

        // =========================
        // 🎓 GRADUATE LOGIC
        // =========================
        else if ("graduate".equals(educationType)) {

            if (course == null || course.isEmpty()) {
                return "Please graduate course select kare (B.Tech/BCA/B.Sc/BBA/B.Com/BA).";
            }

            switch (course) {
                case "btech":
                    return "B.Tech: Aap Software Developer, AI Engineer ya Data Scientist ban sakte ho.";

                case "bca":
                    return "BCA: Aap Java Developer, Web Developer ya Software Engineer ban sakte ho.";

                case "bsc":
                    return "B.Sc: Aap Research, Teaching ya M.Sc kar sakte ho.";

                case "bba":
                    return "BBA: Aap MBA, Marketing, HR ya Business Analyst ban sakte ho.";

                case "bcom":
                    return "B.Com: Aap CA, Banking, Finance ya Accountant ban sakte ho.";

                case "ba":
                    return "BA: Aap UPSC, Teaching, Journalism ya Social Work kar sakte ho.";

                default:
                    return "Invalid course select kiya hai.";
            }
        }

        return "Please education type select kare (Class ya Graduate).";
    }
}
