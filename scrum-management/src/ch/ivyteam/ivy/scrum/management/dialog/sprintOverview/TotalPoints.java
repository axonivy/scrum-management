package ch.ivyteam.ivy.scrum.management.dialog.sprintOverview;

import ch.ivyteam.ivy.scrum.management.Sprint;
import ch.ivyteam.ivy.scrum.management.SprintUser;

public class TotalPoints {
   public static Double calculate(Sprint sprint) {
      double totalpoints = 0;
      if (sprint != null && sprint.getSprintPointsPerDay() != null && sprint.getMembers() != null) {
         for (SprintUser member : sprint.getMembers()) {

            if (member.getWorkingDays() != null && member.getWorkingDays() >= 0 && member.getCapacity() != null) {
               totalpoints = totalpoints + member.getWorkingDays() * (member.getCapacity() / 100.0) * sprint.getSprintPointsPerDay();
            }

         }
      }
      return totalpoints;
   }
}
