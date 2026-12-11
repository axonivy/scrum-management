package ch.ivyteam.ivy.scrum.management.dialog.sprintOverview;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

import ch.ivyteam.ivy.environment.IvyTest;
import ch.ivyteam.ivy.scripting.objects.List;
import ch.ivyteam.ivy.scrum.management.Sprint;
import ch.ivyteam.ivy.scrum.management.SprintUser;

@IvyTest
public class TestTotalPoints {
  @Test
  public void calculate_nullSprint_returnsZero() {

    double result = TotalPoints.calculate(null);

    assertEquals(0.0, result);

  };

  @Test
  public void calculate_threeMembers_returnsTotalPoints() {

    Sprint sprint = new Sprint();
    sprint.setMembers(List.create(SprintUser.class));
    sprint.setSprintPointsPerDay(5.0);

    SprintUser first = new SprintUser();
    first.setWorkingDays(1.0);
    first.setCapacity(50);
    SprintUser second = new SprintUser();
    second.setWorkingDays(1.0);
    second.setCapacity(25);
    SprintUser third = new SprintUser();
    third.setWorkingDays(1.0);
    third.setCapacity(10);

    sprint.getMembers().addAll(Arrays.asList(first, second, third));

    double result = TotalPoints.calculate(sprint);

    assertThat(result).isEqualTo(4.25);

  };

  @Test
  public void calculate_allMembersHaveNegativeWorkingDays_returnsZero() {

    Sprint sprint = new Sprint();
    sprint.setMembers(List.create(SprintUser.class));
    sprint.setSprintPointsPerDay(5.0);

    SprintUser first = new SprintUser();
    first.setWorkingDays(-2.0);
    first.setCapacity(50);
    SprintUser second = new SprintUser();
    second.setWorkingDays(-1.0);
    second.setCapacity(100);
    SprintUser third = new SprintUser();
    third.setWorkingDays(-1.0);
    third.setCapacity(100);

    sprint.getMembers().addAll(Arrays.asList(first, second, third));

    double result = TotalPoints.calculate(sprint);

    assertThat(result).isEqualTo(0.0);

  };

  @Test
  public void calculate_membersWithNegativeWorkingDays_ignoresThoseMembers() {

    Sprint sprint = new Sprint();
    sprint.setMembers(List.create(SprintUser.class));
    sprint.setSprintPointsPerDay(0.5);

    SprintUser first = new SprintUser();
    first.setWorkingDays(12.0);
    first.setCapacity(100);
    SprintUser second = new SprintUser();
    second.setWorkingDays(-1.0);
    second.setCapacity(100);
    SprintUser third = new SprintUser();
    third.setWorkingDays(-2.0);
    third.setCapacity(50);

    sprint.getMembers().addAll(Arrays.asList(first, second, third));

    double result = TotalPoints.calculate(sprint);

    assertThat(result).isEqualTo(6);

  };

  @Test
  public void calculate_differentCapacities_scalesPoints() {

    Sprint sprint = new Sprint();
    sprint.setMembers(List.create(SprintUser.class));
    sprint.setSprintPointsPerDay(0.5);

    SprintUser first = new SprintUser();
    first.setWorkingDays(3.0);
    first.setCapacity(100);
    SprintUser second = new SprintUser();
    second.setWorkingDays(12.0);
    second.setCapacity(25);
    SprintUser third = new SprintUser();
    third.setWorkingDays(12.0);
    third.setCapacity(50);

    sprint.getMembers().addAll(Arrays.asList(first, second, third));

    double result = TotalPoints.calculate(sprint);

    assertThat(result).isEqualTo(6);

  };

  @Test
  public void calculate_zeroCapacity_returnsZero() {

    Sprint sprint = new Sprint();
    sprint.setMembers(List.create(SprintUser.class));
    sprint.setSprintPointsPerDay(0.5);

    SprintUser first = new SprintUser();
    first.setWorkingDays(6.0);
    first.setCapacity(0);
    SprintUser second = new SprintUser();
    second.setWorkingDays(9.0);
    second.setCapacity(0);
    SprintUser third = new SprintUser();
    third.setWorkingDays(1.5);
    third.setCapacity(0);

    sprint.getMembers().addAll(Arrays.asList(first, second, third));

    double result = TotalPoints.calculate(sprint);

    assertThat(result).isEqualTo(0);

  };

  @Test
  public void calculate_membersWithMissingData_ignoresThoseMembers() {

    Sprint sprint = new Sprint();
    sprint.setMembers(List.create(SprintUser.class));
    sprint.setSprintPointsPerDay(1.0);

    SprintUser first = new SprintUser();
    first.setWorkingDays(6.0);
    first.setCapacity(null);
    SprintUser second = new SprintUser();
    second.setWorkingDays(null);
    second.setCapacity(75);
    SprintUser third = new SprintUser();
    third.setWorkingDays(5.5);
    third.setCapacity(100);

    sprint.getMembers().addAll(Arrays.asList(first, second, third));

    double result = TotalPoints.calculate(sprint);

    assertThat(result).isEqualTo(5.5);

  };

  @Test
  public void calculate_unsetMembers_returnsZero() {

    Sprint sprint = new Sprint();
    sprint.setSprintPointsPerDay(0.5);

    double result = TotalPoints.calculate(sprint);

    assertThat(result).isEqualTo(0.0);

  };
}
