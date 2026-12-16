package ch.ivyteam.ivy.scrum.management.dialog.sprintTask;

import java.time.LocalDate;
import java.util.List;

import ch.ivyteam.ivy.environment.Ivy;
import ch.ivyteam.ivy.scrum.management.Sprint;
import ch.ivyteam.ivy.scrum.management.SprintUser;

public class SaveTask {
  public static void saveUserInputs(Sprint sprint, SprintUser member, List<LocalDate> absenceDays) {
    Ivy.repo().update(sprint, currentSprint -> {
      SprintUser currentMember = SprintData.getSprintUser(currentSprint, member.getUserId());
      currentMember.setWorkingDays(currentSprint.getMaxWorkingDays().doubleValue() - (absenceDays == null ? 0 : absenceDays.size()));
      currentMember.setCapacity(member.getCapacity());
    });
  }
}
