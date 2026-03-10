DROP TABLE IF EXISTS workflow;
CREATE TABLE workflow (id integer, completion_status boolean not null, sequence_number integer not null, created_at timestamp, requirement_id bigint, user_story_id bigint, workspace_id bigint, agent_name varchar(255), input_file_path varchar(255), output_file_path varchar(255), state varchar(255), primary key (id));
