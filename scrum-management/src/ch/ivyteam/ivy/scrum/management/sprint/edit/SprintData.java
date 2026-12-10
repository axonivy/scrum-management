package ch.ivyteam.ivy.scrum.management.sprint.edit;

import ch.ivyteam.ivy.environment.Ivy;
import ch.ivyteam.ivy.scrum.management.Sprint;

public class SprintData {

  public static Sprint update(Sprint sprint, String sprintId) {
    if (sprintId != null && !sprintId.isBlank()) {

      Sprint existingSprint = Ivy.repo().find(sprintId, Sprint.class);
      Sprint updatedSprint = Ivy.repo().update(existingSprint, currentSprint -> {
        currentSprint.setSprintNumber(sprint.getSprintNumber());
        currentSprint.setStartDate(sprint.getStartDate());
        currentSprint.setEndDate(sprint.getEndDate());
        currentSprint.setMaxWorkingDays(sprint.getMaxWorkingDays());
        currentSprint.setSprintPointsPerDay(sprint.getSprintPointsPerDay());
        currentSprint.setVersionCode(sprint.getVersionCode());
      });

      return updatedSprint;

    }
    throw new IllegalArgumentException("Sprint Id is empty");
  }

  public static Sprint find(String sprintId) {
    if (sprintId != null && !sprintId.isBlank()) {

      Sprint existingSprint = Ivy.repo().find(sprintId, Sprint.class);
      return existingSprint;
    }
    return null;

  }
}
