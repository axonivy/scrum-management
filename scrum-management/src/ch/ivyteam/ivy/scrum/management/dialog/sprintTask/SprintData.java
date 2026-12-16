package ch.ivyteam.ivy.scrum.management.dialog.sprintTask;

import ch.ivyteam.ivy.environment.Ivy;
import ch.ivyteam.ivy.scrum.management.Sprint;
import ch.ivyteam.ivy.scrum.management.SprintUser;

public class SprintData {
  public static SprintUser getSprintUser(Sprint sprint, String userId) {
    if (sprint.getMembers() == null) {
      throw new IllegalStateException("Members of Sprint '" + sprint.getVersionCode() + " " + sprint.getSprintNumber() + "' is 'null'.");
    } else {
      for (SprintUser sprintMember : sprint.getMembers()) {
        if (sprintMember != null && sprintMember.getUserId() != null && sprintMember.getUserId().equals(userId)) {
          return sprintMember;
        }

      }
    }
    throw new IllegalStateException("Member '" + userId + "' was not found in sprint " + sprint.getVersionCode() + " " + sprint.getSprintNumber() + ".");
  }

  public static Sprint getSprint(String sprintId) {
    Sprint sprint = Ivy.repo().find(sprintId, Sprint.class);
    return sprint;
  }
}
