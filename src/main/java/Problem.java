public class Problem {
    private ProblemType problemType;
    private boolean isSolved;
    private String problemName;
    private String problemDescription;

    public Problem(ProblemType problemType, String problemName, String problemDescription) {
        this.problemType = problemType;
        this.problemName = problemName;
        this.problemDescription = problemDescription;
        this.isSolved = false;
    }

    public boolean getIsSolved() {
        return isSolved;
    }

    public String getProblemName() {
        return problemName;
    }

    public String getProblemDescription() {
        return problemDescription;
    }

    public ProblemType getProblemType() {
        return problemType;
    }
}
