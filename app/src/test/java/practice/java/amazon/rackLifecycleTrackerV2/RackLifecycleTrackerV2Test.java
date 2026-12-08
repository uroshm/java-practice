package practice.java.amazon.rackLifecycleTrackerV2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import practice.java.amazon.rackLifecycleTrackerV2.Events.ListenerImpl;

@ExtendWith(MockitoExtension.class)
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

    @Test
    void testObserverFailure() {
        RackLifecycleTrackerV2 tracker = new RackLifecycleTrackerV2();
        tracker.registerRack("RACK-001");
        var listenerA = new ListenerImpl("A");
        var listenerB = mock(ListenerImpl.class);
        var listenerC = new ListenerImpl("C");

        tracker.registerListener(listenerA);
        tracker.registerListener(listenerB);
        tracker.registerListener(listenerC);

        when(listenerB.consume(any(Transition.class))).thenThrow(RuntimeException.class);

        var result = tracker.transitionRack("RACK-001", Status.MATERIAL_ORDERED);

        assertTrue(result);
        assertEquals(1, listenerA.getTransitions().size());
        assertEquals(0, listenerB.getTransitions().size());
        assertEquals(1, listenerC.getTransitions().size());
    }
}
