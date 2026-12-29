CREATE TABLE IF NOT EXISTS scored_events (
  id SERIAL PRIMARY KEY,
  amount NUMERIC(12,2),
  merchant VARCHAR(64),
  device_id VARCHAR(64),
  ip VARCHAR(64),
  lat DOUBLE PRECISION,
  lon DOUBLE PRECISION,
  ts BIGINT,
  score DOUBLE PRECISION,
  label VARCHAR(16) DEFAULT 'unknown',
  created_at TIMESTAMP DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_scored_ts ON scored_events(ts);
