
package fr.cernoverdict.senatus.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.cernoverdict.senatus.entity.MotionEvent;
import fr.cernoverdict.senatus.service.MotionEventSyncService;

@RestController
@RequestMapping("/events")
public class MotionEventController {

    private final MotionEventSyncService motionEventSyncService;

    public MotionEventController(
        MotionEventSyncService motionEventSyncService
    ) {
        this.motionEventSyncService = motionEventSyncService;
    }

    @GetMapping
    public List<MotionEvent> getEvents() {
        return motionEventSyncService.synchronizeEvents();
    }
}
