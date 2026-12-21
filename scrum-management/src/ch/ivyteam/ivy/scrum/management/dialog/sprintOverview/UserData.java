package ch.ivyteam.ivy.scrum.management.dialog.sprintOverview;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;

import ch.ivyteam.ivy.environment.Ivy;
import ch.ivyteam.ivy.scrum.management.Sprint;
import ch.ivyteam.ivy.scrum.management.SprintUser;
import ch.ivyteam.ivy.scrum.management.dialog.sprintTask.WorkingDays;

public class UserData {
  public static void save(Sprint sprint, String userId) {
    List<SprintUser> users = sprint.getMembers();
    for (SprintUser user : users) {
      if (user.getUserId().equals(userId)) {
        double workingDays = 0.0;
        List<LocalDate> sprintDays = WorkingDays.calculate(sprint);
        for (int i = 0; i < sprintDays.size(); i++) {
          LocalDate date = sprintDays.get(i);
          boolean isCoolStuff = i < 2;
          boolean isReview = date.getDayOfWeek() == DayOfWeek.WEDNESDAY && i >= sprintDays.size() - 5;
          if (isCoolStuff || isReview) {
            continue;
          }
          String state = user.getDayStates().get(date.toString());
          if ("morning".equals(state) || "afternoon".equals(state)) {
            workingDays += 0.5;
          } else if (!"absent".equals(state)) {
            workingDays += 1.0;
          }

        }
        user.setWorkingDays(workingDays);

        Ivy.repo().update(sprint, currentSprint -> {
          for (SprintUser currentUser : currentSprint.getMembers()) {
            if (currentUser.getUserId().equals(userId)) {
              currentUser.setCapacity(user.getCapacity());
              currentUser.setWorkingDays(user.getWorkingDays());
              currentUser.setDayStates(new HashMap<>(user.getDayStates()));
              break;
            }
          }
        });
        break;
      }
    }
  }

}
