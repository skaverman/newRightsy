package com;

public class QuestionsList {
    private String question, Option1, Option2, Option3, Option4, answer;
    private String userSelectedAnswer;

    public QuestionsList(String question, String option1, String option2, String option3, String option4, String answer, String userSelectedAnswer) {
        this.question = question;
        this.Option1 = option1;
        this.Option2 = option2;
        this.Option3 = option3;
        this.Option4 = option4;
        this.answer = answer;
        this.userSelectedAnswer = userSelectedAnswer;
    }

    public String getQuestion() {
        return question;
    }

    public String getOption1() {
        return Option1;
    }

    public String getOption2() {
        return Option2;
    }

    public String getOption3() {
        return Option3;
    }

    public String getOption4() {
        return Option4;
    }

    public String getAnswer() {
        return answer;
    }

    public void setUserSelectedAnswer(String selectedOptionByUser) {
        this.userSelectedAnswer = selectedOptionByUser;
    }

    public String getUserSelectedAnswer() {
        return userSelectedAnswer;
    }
}
