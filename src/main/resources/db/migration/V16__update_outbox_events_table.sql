-- V16__create_outbox_events_table.sql

ALTER TABLE outbox_events ADD COLUMN correlation_id VARCHAR(64);

