package ch.ivyteam.ivy.scrum.management.sprint.methods;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

import ch.ivyteam.ivy.environment.IvyTest;
import ch.ivyteam.ivy.scrum.management.Sprint;

@IvyTest
public class TestSprintDataUtil {
  @Test
  public void sort_twoSprints_sortsAscending() {
    Sprint sprint1 = new Sprint();
    sprint1.setSortIndex(2);
    Sprint sprint2 = new Sprint();
    sprint2.setSortIndex(1);

    List<Sprint> sprints = new ArrayList<>(Arrays.asList(sprint1, sprint2));

    SprintDataUtil.sort(sprints);

    assertThat(sprints).containsExactly(sprint2, sprint1);
  }

  @Test
  public void sort_multipleSprints_sortsAscending() {
    Sprint sprint1 = new Sprint();
    sprint1.setSortIndex(2);
    Sprint sprint2 = new Sprint();
    sprint2.setSortIndex(1);
    Sprint sprint3 = new Sprint();
    sprint3.setSortIndex(0);
    Sprint sprint4 = new Sprint();
    sprint4.setSortIndex(3);
    Sprint sprint5 = new Sprint();
    sprint5.setSortIndex(8);

    List<Sprint> sprints = new ArrayList<>(Arrays.asList(sprint1, sprint2, sprint3, sprint4, sprint5));

    SprintDataUtil.sort(sprints);

    assertThat(sprints).containsExactly(sprint3, sprint2, sprint1, sprint4, sprint5);
  }

  @Test
  public void sort_emptyList_remainsEmpty() {
    List<Sprint> sprints = new ArrayList<>();

    SprintDataUtil.sort(sprints);

    assertThat(sprints).isEmpty();
  }

  @Test
  public void sort_negativeIndexes_sortsAscending() {
    Sprint sprint1 = new Sprint();
    sprint1.setSortIndex(-2);
    Sprint sprint2 = new Sprint();
    sprint2.setSortIndex(-1);
    Sprint sprint3 = new Sprint();
    sprint3.setSortIndex(0);
    Sprint sprint4 = new Sprint();
    sprint4.setSortIndex(-3);
    Sprint sprint5 = new Sprint();
    sprint5.setSortIndex(-8);

    List<Sprint> sprints = new ArrayList<>(Arrays.asList(sprint1, sprint2, sprint3, sprint4, sprint5));

    SprintDataUtil.sort(sprints);

    assertThat(sprints).containsExactly(sprint5, sprint4, sprint1, sprint2, sprint3);
  }
}
