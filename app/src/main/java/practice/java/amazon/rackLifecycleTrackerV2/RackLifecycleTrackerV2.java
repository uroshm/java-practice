package practice.java.amazon.rackLifecycleTrackerV2;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import lombok.extern.slf4j.Slf4j;
import practice.java.amazon.rackLifecycleTrackerV2.Events.Listener;
import practice.java.amazon.rackLifecycleTrackerV2.Exceptions.ListenerFailedConsumptionException;
import practice.java.amazon.rackLifecycleTrackerV2.Exceptions.RackAlreadyExistsException;
import practice.java.amazon.rackLifecycleTrackerV2.Exceptions.RackNotFoundException;
import practice.java.amazon.rackLifecycleTrackerV2.Rules.Rule;
import practice.java.amazon.rackLifecycleTrackerV2.Rules.TransitionRule;

@Slf4j
public class RackLifecycleTrackerV2 {
    Map<String, Rack> rackById = new ConcurrentHashMap<>();
    Map<String, List<Transition>> historyByRack = new ConcurrentHashMap<>();

    List<Rule<Rack, Status>> rackRules = new ArrayList<>();

    private List<Listener<Transition>> listeners = new ArrayList<>();

    public void registerListener(Listener<Transition> listener) {
        Objects.requireNonNull(listener);
        listeners.add(listener);
    }

    public List<Transition> getTransitions(String rackId) {
        var rack = rackById.get(rackId);
        if (rack != null) {
            synchronized (rack) {
                var transitions = historyByRack.get(rackId);
                if (transitions == null || transitions.isEmpty())
                    return Collections.emptyList();
                else {
                    return List.copyOf(transitions);
                }
            }
        } else
            throw new RackNotFoundException("Could not find rack " + rackId);
    }

    public RackLifecycleTrackerV2() {
        rackRules.add(new TransitionRule());
    }

    public boolean registerRack(String id) {
        if (rackById.containsKey(id))
            throw new RackAlreadyExistsException(
                    "There is already a rack in our dataset with id " + id);
        else {
            rackById.put(id, new Rack(id));
            return true;
        }
    }

    public Status getStatusByRackId(String rackId) {
        var rack = rackById.get(rackId);
        if (rack == null)
            throw new RackNotFoundException("Could not find rack by id " + rackId);
        return rack.getCurrentStatus();
    }

    public boolean transitionRack(String rackId, Status endStatus) {
        var rack = rackById.get(rackId);
        if (rack == null)
            throw new RackNotFoundException("Could not find rack by id " + rackId);
        Transition transitionToNotify = null;
        boolean isTransitionSuccessful = false;
        synchronized (rack) {
            var isValid = rackRules.get(0).isValid(rack, endStatus);
            if (isValid) {
                Status previousStatus = rack.getCurrentStatus();
                if (rack.getCurrentStatus() == Status.ON_HOLD) {
                    rack.setCurrentStatus(rack.getPreHoldStatus());
                    rack.setPreHoldStatus(null);
                } else {
                    if (endStatus == Status.ON_HOLD) {
                        rack.setPreHoldStatus(previousStatus);
                    }

                    rack.setCurrentStatus(endStatus);
                }
                var newTransition = new Transition(
                        rack.getRackId(), previousStatus, endStatus, LocalDateTime.now());
                var transitions = historyByRack.get(rack.getRackId());
                if (transitions == null)
                    historyByRack.put(rack.getRackId(), new ArrayList<>(List.of(newTransition)));
                else
                    transitions.add(newTransition);

                transitionToNotify = newTransition;
                isTransitionSuccessful = true;
            } else {
                log.error("Invalid transition requested for rack " + rack.getRackId());
            }
        }
        if (transitionToNotify != null)
            notifyListeners(transitionToNotify);

        return isTransitionSuccessful;
    }

    private void notifyListeners(Transition newTransition) {
        for (Listener<Transition> listener : listeners) {
            try {
                var consumed = listener.consume(newTransition);
                if (consumed == false)
                    throw new ListenerFailedConsumptionException("Listener failed consumption!");
            } catch (Exception ex) {
                log.error(
                        "Listener "
                                + listener
                                + " did not capture transition and may be having issues, please investigate.");
            }
        }
    }
}
