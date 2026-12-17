package ch.ivyteam.ivy.scrum.management.dialog.sprintTask;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import ch.ivyteam.ivy.environment.IvyTest;
import ch.ivyteam.ivy.scripting.objects.List;
import ch.ivyteam.ivy.scrum.management.Sprint;
import ch.ivyteam.ivy.scrum.management.SprintUser;

@IvyTest
public class TestSprintData {

  @Test
  public void getSprintUser_matchingUserId_returnsMatchingMember() {
    Sprint sprint = new Sprint();
    List<SprintUser> members = List.create(SprintUser.class);

    SprintUser expected = new SprintUser();
    expected.setUserId("user-1");
    members.add(expected);
    sprint.setMembers(members);

    SprintUser actual = SprintData.getSprintUser(sprint, "user-1");
    assertThat(actual).isSameAs(expected);
  };

  @Test
  public void getSprintUser_userIdNotFound_throwsIllegalStateException() {
    Sprint sprint = new Sprint();
    List<SprintUser> members = List.create(SprintUser.class);

    SprintUser expected = new SprintUser();
    expected.setUserId("user-2");
    members.add(expected);
    sprint.setMembers(members);

    assertThrows(IllegalStateException.class, () -> SprintData.getSprintUser(sprint, "user-1"));
  };

  @Test
  public void getSprintUser_emptyMembers_throwsIllegalStateException() {
    Sprint sprint = new Sprint();
    List<SprintUser> members = List.create(SprintUser.class);
    sprint.setMembers(members);

    assertThrows(IllegalStateException.class, () -> SprintData.getSprintUser(sprint, "user-1"));
  };

  @Test
  public void getSprintUser_membersUnset_throwsIllegalStateException() {
    Sprint sprint = new Sprint();

    assertThrows(IllegalStateException.class, () -> SprintData.getSprintUser(sprint, "user-1"));
  };

  @Test
  public void getSprintUser_memberUserIdUnset_throwsIllegalStateException() {
    Sprint sprint = new Sprint();
    List<SprintUser> members = List.create(SprintUser.class);
    sprint.setMembers(members);
    SprintUser expected = new SprintUser();
    members.add(expected);

    assertThrows(IllegalStateException.class, () -> SprintData.getSprintUser(sprint, "user-1"));
  };

  @Test
  public void getSprintUser_matchingUserIdAmongMembers_returnsMatchingMember() {
    Sprint sprint = new Sprint();
    List<SprintUser> members = List.create(SprintUser.class);
    sprint.setMembers(members);
    SprintUser expected = new SprintUser();
    members.add(expected);
    SprintUser expected2 = new SprintUser();
    expected2.setUserId("user-1");
    members.add(expected2);

    SprintUser actual = SprintData.getSprintUser(sprint, "user-1");
    assertThat(actual).isSameAs(expected2);
  };
};
