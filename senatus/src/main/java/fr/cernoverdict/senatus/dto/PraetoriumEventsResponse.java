package fr.cernoverdict.senatus.dto;

import java.util.List;

public record PraetoriumEventsResponse(
    List<PraetoriumEventResponse> events
) {
}
