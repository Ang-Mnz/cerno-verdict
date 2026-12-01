
package fr.cernoverdict.senatus.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.cernoverdict.senatus.client.PraetoriumClient;
import fr.cernoverdict.senatus.dto.PraetoriumEventResponse;
import fr.cernoverdict.senatus.dto.PraetoriumEventsResponse;
import fr.cernoverdict.senatus.entity.MotionEvent;
import fr.cernoverdict.senatus.repository.MotionEventRepository;

@Service
public class MotionEventSyncService {

    private final PraetoriumClient praetoriumClient;
    private final MotionEventRepository motionEventRepository;

    public MotionEventSyncService(
        PraetoriumClient praetoriumClient,
        MotionEventRepository motionEventRepository
    ) {
        this.praetoriumClient = praetoriumClient;
        this.motionEventRepository = motionEventRepository;
    }

    public List<MotionEvent> synchronizeEvents() {
        PraetoriumEventsResponse response = praetoriumClient.getEvents();

        if (response == null || response.events() == null) {
            return motionEventRepository.findAll();
        }

        for (PraetoriumEventResponse event : response.events()) {
            if (!motionEventRepository.existsById(event.id())) {
                MotionEvent motionEvent = new MotionEvent(
                    event.id(),
                    event.image()
                );

                motionEventRepository.save(motionEvent);
            }
        }
		return motionEventRepository.findAll();
    }
}
