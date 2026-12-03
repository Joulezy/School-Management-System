public class Grades {

    private String subjectCode;
    private String subjectName;

    private Double prelim;
    private Double midterm;
    private Double semiFinal;
    private Double finalGrade;

    public Grades(String subjectCode, String subjectName) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
    }

    //Calculates the Midterm Average
    public Double getMidtermAverage() {

        if (prelim == null || midterm == null) {
            return null;
        }

        return (prelim + midterm) / 2;
    }

    //Calculates the Final Average
    public Double getFinalAverage() {

        if (semiFinal == null || finalGrade == null) {
            return null;
        }

        return (semiFinal + finalGrade) / 2;
    }

    //Calculates the Overall Grade
    public Double getOverallGrade() {

        Double midtermAverage = getMidtermAverage();
        Double finalAverage = getFinalAverage();

        if (midtermAverage == null || finalAverage == null) {
            return null;
        }

        return (midtermAverage + finalAverage) / 2;
    }

    //Getters (Everything in line!!!)
    public String getSubjectCode() {
        return subjectCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public Double getPrelim() {
        return prelim;
    }

    public Double getMidterm() {
        return midterm;
    }

    public Double getSemiFinal() {
        return semiFinal;
    }

    public Double getFinalGrade() {
        return finalGrade;
    }

    //Set student grades
    public void setPrelim(Double prelim) {
        if (prelim != null && (prelim < 0 || prelim > 100)) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }
        this.prelim = prelim;
    }

    public void setMidterm(Double midterm) {
        if (midterm != null && (midterm < 0 || midterm > 100)) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }
        this.midterm = midterm;
    }

    public void setSemiFinal(Double semiFinal) {
        if (semiFinal != null && (semiFinal < 0 || semiFinal > 100)) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }
        this.semiFinal = semiFinal;
    }

    public void setFinalGrade(Double finalGrade) {
        if (finalGrade != null && (finalGrade < 0 || finalGrade > 100)) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }
        this.finalGrade = finalGrade;
        //note to self: final is a keyword, remember always before typing the wrong shit sleep deprived.
    }
}