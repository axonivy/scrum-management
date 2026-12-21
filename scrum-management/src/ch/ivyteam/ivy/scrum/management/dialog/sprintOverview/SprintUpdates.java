package ch.ivyteam.ivy.scrum.management.dialog.sprintOverview;

import java.util.Objects;

import ch.ivyteam.ivy.environment.Ivy;
import ch.ivyteam.ivy.scrum.management.Sprint;
import ch.ivyteam.ivy.scrum.management.SprintUser;

public class SprintUpdates {
  public static int check(Sprint sprint) {
    var sprintId = Ivy.repo().getId(sprint);
    var currentSprint = Ivy.repo().find(sprintId, Sprint.class);
    int changeCount = 0;
    if (currentSprint != null) {
      if (!sprint.equals(currentSprint)) {
        changeCount++;
      }
      for (SprintUser user : sprint.getMembers()) {
        for (SprintUser currentUser : currentSprint.getMembers()) {
          if (user.getUserId().equals(currentUser.getUserId())) {

            if (!Objects.equals(user.getWorkingDays(), currentUser.getWorkingDays()) || !Objects.equals(user.getCapacity(), currentUser.getCapacity()) || !Objects.equals(user.getDayStates(), currentUser.getDayStates())) {
              changeCount++;
            }
          }
        }
      }
    }
    return changeCount;
  }
}
