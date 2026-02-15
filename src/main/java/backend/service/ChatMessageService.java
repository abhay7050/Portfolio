package backend.service;

import backend.entity.ChatMessage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ChatMessageService {

    ChatMessage create(ChatMessage message);

    Page<ChatMessage> getAll(Pageable pageable);

    void delete(Long id);
}
