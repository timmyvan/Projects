package Model;

public enum Grade {
    A, B, C, D, F;

    public static Grade getGrade(double marks) {

        if (marks >= 80) {
            return A;
        } else if (marks >= 70) {
            return B;
        } else if (marks >= 60) {
            return C;
        } else if (marks >= 50) {
            return D;
        } else {
            return F;
        }
    }
}
