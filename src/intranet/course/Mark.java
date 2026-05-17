package intranet.course;

import java.io.Serializable;

public class Mark implements Serializable {
    private static final long serialVersionUID = 1L;

    private final double firstAttestation;
    private final double secondAttestation;
    private final double finalExam;

    public Mark(double firstAttestation, double secondAttestation, double finalExam) {
        this.firstAttestation = firstAttestation;
        this.secondAttestation = secondAttestation;
        this.finalExam = finalExam;
    }

    public double getFirstAttestation() {
        return firstAttestation;
    }

    public double getSecondAttestation() {
        return secondAttestation;
    }

    public double getFinalExam() {
        return finalExam;
    }

    public double overallGrade() {
        return firstAttestation + secondAttestation + finalExam;
    }

    public String getGrade() {
        double sum = overallGrade();
        if (sum >= 95) {
            return "A";
        }
        if (sum >= 90) {
            return "A-";
        }
        if (sum >= 85) {
            return "B+";
        }
        if (sum >= 80) {
            return "B";
        }
        if (sum >= 75) {
            return "B-";
        }
        if (sum >= 70) {
            return "C+";
        }
        if (sum >= 65) {
            return "C";
        }
        if (sum >= 60) {
            return "C-";
        }
        if (sum >= 55) {
            return "D+";
        }
        if (sum >= 50) {
            return "D";
        }
        return "F";
    }

    @Override
    public String toString() {
        return "Mark{att1=%.1f, att2=%.1f, final=%.1f, total=%.1f, grade='%s'}"
                .formatted(firstAttestation, secondAttestation, finalExam, overallGrade(), getGrade());
    }
}
