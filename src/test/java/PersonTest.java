
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PersonTest {

    @Test
    public void testCanAddProblem() {

        Person person = new Person("Hope");

        Problem problem = new Problem(
                ProblemType.SPIRITUAL, "VillagePeople", "Money");

        person.addProblem(problem);

        assertEquals(1, person.getProblems());
    }

    @Test
    public void testCanGetProblems() {

        Person person = new Person("Hope");

        Problem problem1 = new Problem(
                ProblemType.SPIRITUAL, "Prayer", "Progress"
        );

        Problem problem2 = new Problem(
                ProblemType.EDUCATION, "Task", "Class"
        );

        Problem problem3 = new Problem(
                ProblemType.TECHNICAL, "AI", "Open AI"
        );

        person.addProblem(problem2);
        person.addProblem(problem3);

        assertEquals(2, person.getProblems());
    }

    @Test
    public void testCanGetUnsolvedProblems() {

        Person person = new Person("Hope");

        Problem problem1 = new Problem(
                ProblemType.SPIRITUAL, "Prayer", "Progress"
        );

        Problem problem2 = new Problem(
                ProblemType.EDUCATION, "Task", "Class"
        );

        person.addProblem(problem1);
        person.addProblem(problem2);

        assertEquals(2, person.getUnsolvedProblems().size());
    }

    @Test
    public void testCanSolveProblem() {

        Person person = new Person("Hope");

        Problem laptop = new Problem(
                ProblemType.TECHNICAL, "Laptop", "Water spillage"
        );

        Problem loan = new Problem(
                ProblemType.BUSINESS, "Loan", "Business loan"
        );

        person.addProblem(laptop);
        person.addProblem(loan);

        person.solveProblem("Laptop");

        assertEquals(1, person.getProblems());
    }
}

