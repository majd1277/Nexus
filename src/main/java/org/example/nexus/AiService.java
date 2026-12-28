package org.example.nexus;

import org.example.nexus.Code.Model.TaskDraft;
import org.example.nexus.Code.Model.XpEstimate;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    private static final String XP_RULES = """
        You are the XP judge for Nexus, a desktop app where friends compete \
        by completing tasks such as homework and studying.

        Given a task, decide how many XP it is worth, based on how hard it is, \
        how long it takes and how important it is.

        Rules:
        - quick and easy tasks: 10-30 XP
        - normal tasks: 40-90 XP
        - hard or long tasks: 100-250 XP
        - very hard, multi-day or high-importance tasks: 300-500 XP

        Reply with JSON only, exactly in this shape:
        {"xp": <number>, "reason": "<one short sentence>"}
        """;

    private final ChatClient chatClient;

    public AiService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    /** Called when the user clicks "Add Task". */
    public XpEstimate estimateXp(TaskDraft draft) {
        StringBuilder sb = new StringBuilder();
        sb.append("Task title: ").append(draft.title()).append('\n');
        if (draft.subject() != null && !draft.subject().isBlank()) {
            sb.append("Subject: ").append(draft.subject()).append('\n');
        }
        if (draft.description() != null && !draft.description().isBlank()) {
            sb.append("Description: ").append(draft.description()).append('\n');
        }
        if (draft.deadline() != null) {
            sb.append("Deadline: ").append(draft.deadline()).append('\n');
        }

        XpEstimate estimate = chatClient.prompt()
                .system(XP_RULES)
                .user(sb.toString())
                .call()
                .entity(XpEstimate.class);

        return estimate != null
                ? estimate
                : new XpEstimate(50, "Could not judge this task, so it got the default 50 XP.");
    }

    /** Kept so the test window still works. */
    public XpEstimate estimateXp(String title, String description) {
        return estimateXp(new TaskDraft(title, "", description, null));
    }

    public String ask(String question) {
        return chatClient.prompt().user(question).call().content();
    }
}