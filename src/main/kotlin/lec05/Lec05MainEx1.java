package lec05;

public class Lec05MainEx1 {

    public static void main(String[] args) {
        validateScoreIsNotNegative(-1);
    }

    private static void validateScoreIsNotNegative(int score) {
        if (score < 0) {
            throw new IllegalArgumentException(String.format("%s는 0보다 작을 수 없습니다.", score));
        }
    }

    private String getPassOrFail(int score) {
        if (score >= 50) {
            return "P";
        } else {
            return "F";
        }
    }

    private String getGrade(int score) {
        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else {
            return "D";
        }
    }

    private void validateScore(int score) {
        if (0 <= score && score <= 100) {
            System.out.println();
        }
    }

    private void validateScoreNotNegative(int score) {
        if (!(0 <= score && score <= 100)) {
            throw new IllegalArgumentException("score의 범위는 0부터 100입니다");
        }
    }

    private String getGradeWithSwitch(int score) {
        switch (score / 10) {
            case 9:
                return "A";
            case 8:
                return "B";
            case 7:
                return "C";
            default:
                return "D";
        }
    }
}
