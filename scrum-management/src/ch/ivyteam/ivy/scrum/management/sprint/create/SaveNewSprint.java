package ch.ivyteam.ivy.scrum.management.sprint.create;

import java.util.HashMap;
import java.util.List;

import ch.ivyteam.ivy.environment.Ivy;
import ch.ivyteam.ivy.scrum.management.Sprint;
import ch.ivyteam.ivy.scrum.management.SprintUser;
import ch.ivyteam.ivy.scrum.management.sprint.methods.SprintSearch;
import ch.ivyteam.ivy.security.IUser;

public class SaveNewSprint {
  public static Sprint save(Sprint sprint) {

    List<Sprint> sprints = SprintSearch.sprintFromBusinessdata();
    int nextSortIndex = 0;
    Sprint previousSprint = null;

    for (Sprint existingSprint : sprints) {
      if (existingSprint.getSortIndex() >= nextSortIndex) {
        nextSortIndex = existingSprint.getSortIndex() + 1;
        previousSprint = existingSprint;
      }
    }

    sprint.setSortIndex(nextSortIndex);

    // Inputs users from users.yaml
    sprint.setMembers(ch.ivyteam.ivy.scripting.objects.List.create(SprintUser.class));
    for (IUser user : Ivy.security().users().paged()) {

      SprintUser member = new SprintUser();

      member.setUserId(user.getSecurityMemberId());
      member.setUserName(user.getName());
      member.setName(user.getFullName());
      member.setWorkingDays(-1.0);
      member.setCapacity(0);
      member.setDayStates(new HashMap<>());
      if (previousSprint != null) {
        for (SprintUser old : previousSprint.getMembers()) {
          if (old.getUserId().equals(member.getUserId())) {
            member.setCapacity(old.getCapacity());
          }
        }
      }
      sprint.getMembers().add(member);
    }
    Ivy.repo().save(sprint);

    return sprint;

  }

}
