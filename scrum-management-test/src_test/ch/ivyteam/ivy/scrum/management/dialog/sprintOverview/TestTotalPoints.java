package ch.ivyteam.ivy.scrum.management.dialog.sprintOverview;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
    first.setCapacity(100);
    SprintUser second = new SprintUser();
    second.setWorkingDays(1.0);
    second.setCapacity(100);
    SprintUser third = new SprintUser();
    third.setWorkingDays(1.0);
    third.setCapacity(100);

    sprint.getMembers().add(first);
    sprint.getMembers().add(second);
    sprint.getMembers().add(third);

    double result = TotalPoints.calculate(sprint);

    assertEquals(15, result);

  };

  @Test
  public void calculate_negativePointsPerDay_returnsNegativeTotal() {

    Sprint sprint = new Sprint();
    sprint.setMembers(List.create(SprintUser.class));
    sprint.setSprintPointsPerDay(-5.0);

    SprintUser first = new SprintUser();
    first.setWorkingDays(1.0);
    first.setCapacity(100);
    SprintUser second = new SprintUser();
    second.setWorkingDays(1.0);
    second.setCapacity(100);
    SprintUser third = new SprintUser();
    third.setWorkingDays(1.0);
    third.setCapacity(100);

    sprint.getMembers().add(first);
    sprint.getMembers().add(second);
    sprint.getMembers().add(third);

    double result = TotalPoints.calculate(sprint);

    assertEquals(-15, result);

  };

  @Test
  public void calculate_allMembersHaveNegativeWorkingDays_returnsZero() {

    Sprint sprint = new Sprint();
    sprint.setMembers(List.create(SprintUser.class));
    sprint.setSprintPointsPerDay(5.0);

    SprintUser first = new SprintUser();
    first.setWorkingDays(-1.0);
    first.setCapacity(100);
    SprintUser second = new SprintUser();
    second.setWorkingDays(-1.0);
    second.setCapacity(100);
    SprintUser third = new SprintUser();
    third.setWorkingDays(-1.0);
    third.setCapacity(100);

    sprint.getMembers().add(first);
    sprint.getMembers().add(second);
    sprint.getMembers().add(third);

    double result = TotalPoints.calculate(sprint);

    assertEquals(0.0, result);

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
    third.setWorkingDays(-1.0);
    third.setCapacity(100);

    sprint.getMembers().add(first);
    sprint.getMembers().add(second);
    sprint.getMembers().add(third);

    double result = TotalPoints.calculate(sprint);

    assertEquals(6, result);

  };

  @Test
  public void calculate_differentCapacities_scalesPoints() {

    Sprint sprint = new Sprint();
    sprint.setMembers(List.create(SprintUser.class));
    sprint.setSprintPointsPerDay(0.5);

    SprintUser first = new SprintUser();
    first.setWorkingDays(12.0);
    first.setCapacity(25);
    SprintUser second = new SprintUser();
    second.setWorkingDays(12.0);
    second.setCapacity(25);
    SprintUser third = new SprintUser();
    third.setWorkingDays(12.0);
    third.setCapacity(50);

    sprint.getMembers().add(first);
    sprint.getMembers().add(second);
    sprint.getMembers().add(third);

    double result = TotalPoints.calculate(sprint);

    assertEquals(6, result);

  };

  @Test
  public void calculate_zeroCapacity_returnsZero() {

    Sprint sprint = new Sprint();
    sprint.setMembers(List.create(SprintUser.class));
    sprint.setSprintPointsPerDay(0.5);

    SprintUser first = new SprintUser();
    first.setWorkingDays(12.0);
    first.setCapacity(0);
    SprintUser second = new SprintUser();
    second.setWorkingDays(12.0);
    second.setCapacity(0);
    SprintUser third = new SprintUser();
    third.setWorkingDays(12.0);
    third.setCapacity(0);

    sprint.getMembers().add(first);
    sprint.getMembers().add(second);
    sprint.getMembers().add(third);

    double result = TotalPoints.calculate(sprint);

    assertEquals(0, result);

  };

  @Test
  public void calculate_membersWithNullWorkingDays_ignoresThoseMembers() {

    Sprint sprint = new Sprint();
    sprint.setMembers(List.create(SprintUser.class));
    sprint.setSprintPointsPerDay(0.5);

    SprintUser first = new SprintUser();
    first.setWorkingDays(null);
    first.setCapacity(0);
    SprintUser second = new SprintUser();
    second.setWorkingDays(null);
    second.setCapacity(0);
    SprintUser third = new SprintUser();
    third.setWorkingDays(12.0);
    third.setCapacity(100);

    sprint.getMembers().add(first);
    sprint.getMembers().add(second);
    sprint.getMembers().add(third);

    double result = TotalPoints.calculate(sprint);

    assertEquals(6, result);

  };

  @Test
  public void calculate_membersWithMissingData_ignoresThoseMembers() {

    Sprint sprint = new Sprint();
    sprint.setMembers(List.create(SprintUser.class));
    sprint.setSprintPointsPerDay(1.0);

    SprintUser first = new SprintUser();
    first.setWorkingDays(12.0);
    first.setCapacity(null);
    SprintUser second = new SprintUser();
    second.setWorkingDays(null);
    second.setCapacity(100);
    SprintUser third = new SprintUser();
    third.setWorkingDays(12.0);
    third.setCapacity(100);

    sprint.getMembers().add(first);
    sprint.getMembers().add(second);
    sprint.getMembers().add(third);

    double result = TotalPoints.calculate(sprint);

    assertEquals(12, result);

  };

  @Test
  public void calculate_nullPointsPerDay_returnsZero() {

    Sprint sprint = new Sprint();
    sprint.setMembers(List.create(SprintUser.class));
    sprint.setSprintPointsPerDay(null);

    SprintUser first = new SprintUser();
    first.setWorkingDays(12.0);
    first.setCapacity(100);
    SprintUser second = new SprintUser();
    second.setWorkingDays(12.0);
    second.setCapacity(100);
    SprintUser third = new SprintUser();
    third.setWorkingDays(12.0);
    third.setCapacity(100);

    sprint.getMembers().add(first);
    sprint.getMembers().add(second);
    sprint.getMembers().add(third);

    double result = TotalPoints.calculate(sprint);

    assertEquals(0.0, result);

  };

  @Test
  public void calculate_unsetMembers_returnsZero() {

    Sprint sprint = new Sprint();
    sprint.setSprintPointsPerDay(0.5);

    double result = TotalPoints.calculate(sprint);

    assertEquals(0.0, result);

  };
}
