-- Poll Questions
INSERT INTO poll_questions (title, option_a, option_b, option_c, option_d)
VALUES ('What do you most love to do?', 'Watch TV', 'Play computer', 'Hanging out', 'Travel');

INSERT INTO poll_questions (title, option_a, option_b, option_c, option_d)
VALUES ('Where is your preferred place to travel?', 'USA', 'France', 'South America', 'Thailand');

INSERT INTO poll_answers (user_id, question_id, selected_option, answered_at)
VALUES (1, 1, 'a', '2025-12-20 17:00:00');

INSERT INTO poll_answers (user_id, question_id, selected_option, answered_at)
VALUES (2, 2, 'b', '2025-12-18 20:05:00');
