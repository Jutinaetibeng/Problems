import java.util.ArrayList;
import java.util.List;

public class Person {
    private String name;
    private List<Problem> problems = new ArrayList<>();

    public Person(String name) {
        this.name = name;
    }

    public ArrayList<Problem> getUnsolvedProblems() {
        ArrayList<Problem> unsolvedProblems = new ArrayList<>();

        for (Problem problem : problems) {
            if (!problem.getIsSolved()) {
                unsolvedProblems.add(problem);
            }
        }

        return unsolvedProblems;
    }

    public int getProblems() {
        return problems.size();
    }

    public void addProblem(Problem problem) {
        problems.add(problem);
    }

    public void solveProblem(String problemName) {
        for (Problem problem : problems) {
            if (problem.getProblemName().equals(problemName)) {
                problems.remove(problem);
                break;
            }
        }
    }
}
