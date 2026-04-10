-- UniFAST Scholarship System - Database Setup
-- Run this if the Requirements column is missing from scholarships table

-- Add Requirements column if it doesn't exist (SQLite)
-- Note: SQLite doesn't support IF NOT EXISTS for columns easily.
-- If you get "duplicate column" error, the column already exists.
ALTER TABLE scholarships ADD COLUMN Requirements TEXT;
