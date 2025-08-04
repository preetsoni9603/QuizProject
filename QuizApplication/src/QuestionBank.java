import java.util.*;

public class QuestionBank {
    public static List<Question> getQuestions() {
        List<Question> list = new ArrayList<>();

        list.add(new Question("What does a red traffic light mean?",
                new String[]{"Stop", "Go", "Slow down", "Yield"}, 0));
        list.add(new Question("What should you do at a yellow traffic light?",
                new String[]{"Speed up", "Stop if safe", "Turn right", "Ignore it"}, 1));
        // Add 18 more USA learner's permit questions here

        return list;
    }
}