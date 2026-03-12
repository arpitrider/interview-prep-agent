package com.arpitrider.interviewprep.api;

import com.arpitrider.interviewprep.model.MockRequest;
import com.arpitrider.interviewprep.model.MockResult;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sessions")
public class MockInterviewController {

    @PostMapping(path = "/mock", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public MockResult runMock(@RequestBody MockRequest request) {
        String feedback = "Stub feedback for role=" + request.role() + ", level=" + request.level();
        int score = 7;
        String nextQuestion = "Explain a time you optimized a system for scale.";
        return new MockResult(feedback, score, nextQuestion);
    }
}
