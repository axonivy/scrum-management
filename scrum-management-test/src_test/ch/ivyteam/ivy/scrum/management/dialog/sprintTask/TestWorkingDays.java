package ch.ivyteam.ivy.scrum.management.dialog.sprintTask;

import static org.assertj.core.api.Assertions.assertThat;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;

import ch.ivyteam.ivy.environment.IvyTest;
import ch.ivyteam.ivy.scrum.management.Sprint;

@IvyTest
public class TestWorkingDays {
  @Test
  public void calculate_standardSprint_excludesWeekendAndIncludesWednesday() {
    Sprint sprint = new Sprint();
    sprint.setStartDate(Date.valueOf("2026-01-05"));
    sprint.setEndDate(Date.valueOf("2026-01-16"));

    List<LocalDate> workingDates = WorkingDays.calculate(sprint);

    assertThat(workingDates).containsExactly(
        LocalDate.of(2026, 1, 5),
        LocalDate.of(2026, 1, 6),
        LocalDate.of(2026, 1, 7),
        LocalDate.of(2026, 1, 8),
        LocalDate.of(2026, 1, 9),
        LocalDate.of(2026, 1, 12),
        LocalDate.of(2026, 1, 13),
        LocalDate.of(2026, 1, 14),
        LocalDate.of(2026, 1, 15),
        LocalDate.of(2026, 1, 16));
  }

  @Test
  public void calculate_twoWorkingDays_returnsBothDates() {
    Sprint sprint = new Sprint();
    sprint.setStartDate(Date.valueOf("2026-01-08"));
    sprint.setEndDate(Date.valueOf("2026-01-09"));

    List<LocalDate> workingDates = WorkingDays.calculate(sprint);

    assertThat(workingDates).containsExactly(
        LocalDate.of(2026, 1, 8),
        LocalDate.of(2026, 1, 9));

  }

  @Test
  public void calculate_startAfterEnd_returnsEmptyList() {
    Sprint sprint = new Sprint();
    sprint.setStartDate(Date.valueOf("2020-01-20"));
    sprint.setEndDate(Date.valueOf("2020-01-09"));

    List<LocalDate> workingDates = WorkingDays.calculate(sprint);

    assertThat(workingDates).isEmpty();

  }

  @Test
  public void calculate_weekend_returnsEmptyList() {
    Sprint sprint = new Sprint();
    sprint.setStartDate(Date.valueOf("2026-01-10"));
    sprint.setEndDate(Date.valueOf("2026-01-11"));

    List<LocalDate> workingDates = WorkingDays.calculate(sprint);

    assertThat(workingDates).isEmpty();

  }

  @Test
  public void calculate_wednesdayAtStart_includesWednesday() {
    Sprint sprint = new Sprint();
    sprint.setStartDate(Date.valueOf("2026-01-14"));
    sprint.setEndDate(Date.valueOf("2026-01-15"));

    List<LocalDate> workingDates = WorkingDays.calculate(sprint);

    assertThat(workingDates).containsExactly(
        LocalDate.of(2026, 1, 14),
        LocalDate.of(2026, 1, 15));

  }

  @Test
  public void calculate_singleWednesday_returnsWednesday() {
    Sprint sprint = new Sprint();
    sprint.setStartDate(Date.valueOf("2026-01-14"));
    sprint.setEndDate(Date.valueOf("2026-01-14"));

    List<LocalDate> workingDates = WorkingDays.calculate(sprint);

    assertThat(workingDates).containsExactly(
        LocalDate.of(2026, 1, 14));

  }
}
