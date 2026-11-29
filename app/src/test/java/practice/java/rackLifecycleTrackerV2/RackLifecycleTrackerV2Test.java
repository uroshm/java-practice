package practice.java.rackLifecycleTrackerV2;

import org.junit.jupiter.api.Test;

public class RackLifecycleTrackerV2Test {

    @Test
    void testTransitions() {
        RackLifecycleTrackerV2 tracker = new RackLifecycleTrackerV2();
        tracker.registerRack("RACK-001");

        tracker.transitionRack("RACK-001", Status.ON_HOLD);
        tracker.transitionRack("RACK-001", Status.MATERIAL_ORDERED);
        tracker.transitionRack("RACK-001", Status.PLANNED);
    }

    @Test
    void testHistory() {
        RackLifecycleTrackerV2 tracker = new RackLifecycleTrackerV2();
        tracker.registerRack("RACK-001");

        tracker.transitionRack("RACK-001", Status.MATERIAL_ORDERED);
        tracker.transitionRack("RACK-001", Status.ON_HOLD);
        tracker.transitionRack("RACK-001", Status.BUILT);
        tracker.transitionRack("RACK-001", Status.MATERIAL_ORDERED);
        tracker.transitionRack("RACK-001", Status.BUILT);
    }
}

/*
 *
 * PLANNED → MATERIAL_ORDERED → BUILT → SHIPPED → LANDED → LIVE
 *
 * The tracker should support registering racks, retrieving their current state,
 * and transitioning racks between states.
 *
 * Only valid state transitions are allowed. Invalid transitions should be
 * rejected.
 *
 *
 */
