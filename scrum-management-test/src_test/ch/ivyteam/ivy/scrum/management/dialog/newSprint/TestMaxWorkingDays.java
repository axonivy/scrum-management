package ch.ivyteam.ivy.scrum.management.dialog.newSprint;

import static org.assertj.core.api.Assertions.assertThat;

import java.sql.Date;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import ch.ivyteam.ivy.environment.IvyTest;
import ch.ivyteam.ivy.scrum.management.Sprint;

@IvyTest
public class TestMaxWorkingDays {

  @Test
  public void calculate_validDateRange_returnsWorkingDayCount() {
    Sprint sprint = new Sprint();
    sprint.setStartDate(Date.valueOf(LocalDate.of(2026, 3, 5)));
    sprint.setEndDate(Date.valueOf(LocalDate.of(2026, 3, 23)));

    Float maxWorkingDays = 0F;
    maxWorkingDays = MaxWorkingDays.calculate(sprint);

    assertThat(maxWorkingDays).isEqualTo(12);
  }

  @Test
  public void calculate_weekendOnlyRange_returnsZero() {
    Sprint sprint = new Sprint();
    sprint.setStartDate(Date.valueOf(LocalDate.of(2026, 3, 7)));
    sprint.setEndDate(Date.valueOf(LocalDate.of(2026, 3, 8)));

    Float maxWorkingDays = 0F;
    maxWorkingDays = MaxWorkingDays.calculate(sprint);

    assertThat(maxWorkingDays).isEqualTo(0);
  }

  @Test
  public void calculate_endDateBeforeStartDate_returnsZero() {
    Sprint sprint = new Sprint();
    sprint.setStartDate(Date.valueOf(LocalDate.of(2026, 3, 23)));
    sprint.setEndDate(Date.valueOf(LocalDate.of(2026, 3, 5)));

    Float maxWorkingDays = 0F;
    maxWorkingDays = MaxWorkingDays.calculate(sprint);

    assertThat(maxWorkingDays).isEqualTo(0);
  }

  @Test
  public void calculate_missingStartDate_returnsZero() {
    Sprint sprint = new Sprint();

    sprint.setEndDate(Date.valueOf(LocalDate.of(2026, 3, 5)));

    Float maxWorkingDays = 0F;
    maxWorkingDays = MaxWorkingDays.calculate(sprint);

    assertThat(maxWorkingDays).isEqualTo(0);
  }

  @Test
  public void calculate_missingEndDate_returnsZero() {
    Sprint sprint = new Sprint();
    sprint.setStartDate(Date.valueOf(LocalDate.of(2026, 3, 23)));

    Float maxWorkingDays = 0F;
    maxWorkingDays = MaxWorkingDays.calculate(sprint);

    assertThat(maxWorkingDays).isEqualTo(0);
  }

  @Test
  public void calculate_saturdayStartWithMondayEnd_returnsZero() {
    Sprint sprint = new Sprint();

    sprint.setStartDate(Date.valueOf(LocalDate.of(2026, 3, 7)));
    sprint.setEndDate(Date.valueOf(LocalDate.of(2026, 3, 9)));

    Float maxWorkingDays = 0F;
    maxWorkingDays = MaxWorkingDays.calculate(sprint);

    assertThat(maxWorkingDays).isEqualTo(0);
  }

  @Test
  public void calculate_fridayStartWithSundayEnd_returnsZero() {
    Sprint sprint = new Sprint();
    sprint.setStartDate(Date.valueOf(LocalDate.of(2026, 3, 6)));
    sprint.setEndDate(Date.valueOf(LocalDate.of(2026, 3, 8)));
    Float maxWorkingDays = 0F;
    maxWorkingDays = MaxWorkingDays.calculate(sprint);

    assertThat(maxWorkingDays).isEqualTo(0);
  }
}
