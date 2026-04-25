import org.example.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TodosTest {
    @Test
    public void shouldAddThreeTasksOfDifferentType() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");

        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic, meeting};
        Task[] actual = todos.findAll();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldMatchSimpleTaskWhenFound() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");

        Assertions.assertTrue(simpleTask.matches("Позвонить"));
    }

    @Test
    public void shouldNotMatchSimpleTaskWhenNotFound() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");

        Assertions.assertFalse(simpleTask.matches("Написать"));
    }

    @Test
    public void shouldMatchEpicWhenSubtaskFound() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        Assertions.assertTrue(epic.matches("Яйца"));
    }

    @Test
    public void shouldNotMatchEpicWhenSubtaskNotFound() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        Assertions.assertFalse(epic.matches("Колбаса"));
    }

    @Test
    public void shouldMatchMeetingByTopic() {
        Meeting meeting = new Meeting(555, "Выкатка приложения", "Проект", "Завтра");

        Assertions.assertTrue(meeting.matches("Выкатка"));
    }

    @Test
    public void shouldMatchMeetingByProject() {
        Meeting meeting = new Meeting(555, "Выкатка приложения", "Проект НетоБанка", "Завтра");

        Assertions.assertTrue(meeting.matches("НетоБанк"));
    }

    @Test
    public void shouldNotMatchMeetingWhenNotFound() {
        Meeting meeting = new Meeting(555, "Выкатка приложения", "Проект", "Завтра");

        Assertions.assertFalse(meeting.matches("Вчера"));
    }
}