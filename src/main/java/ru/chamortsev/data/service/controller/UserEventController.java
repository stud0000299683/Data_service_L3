package ru.chamortsev.data.service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ru.chamortsev.data.service.data.UserEvent;
import ru.chamortsev.data.service.data.UserEventRepository;
import ru.chamortsev.data.api.UserEventApi;
import ru.chamortsev.data.model.UserEventResponse;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class UserEventController implements UserEventApi {

    private final UserEventRepository userEventRepository;

    // Конструктор вместо @RequiredArgsConstructor почему-то перестал работать
    public UserEventController(UserEventRepository userEventRepository) {
        this.userEventRepository = userEventRepository;
    }

    @Override
    public ResponseEntity<List<UserEventResponse>> getUserEvents() {

        UserEvent event = new UserEvent();
        event.setEventType("EVENTS_READ");
        event.setEventTime(OffsetDateTime.now());
        userEventRepository.save(event);

        List<UserEvent> events = userEventRepository.findAllByOrderByEventTimeDesc();

        List<UserEventResponse> responses = events.stream()
                .map(this::mapToUserEventResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    private UserEventResponse mapToUserEventResponse(UserEvent userEvent) {
        UserEventResponse response = new UserEventResponse();
        response.setId(userEvent.getId());
        response.setEventType(userEvent.getEventType());
        response.setEventTime(userEvent.getEventTime());
        return response;
    }
}