PRAGMA foreign_keys=OFF;
BEGIN TRANSACTION;
CREATE TABLE android_metadata (locale TEXT);
INSERT INTO android_metadata VALUES('en_US');
CREATE TABLE tickets (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT,
    phone TEXT,
    title TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);
INSERT INTO tickets VALUES(17,'Muhammad Habil Aswad','082165463735','Bruno Mars Live in Jakarta','2025-05-29 13:55:55');
INSERT INTO tickets VALUES(18,'Muhammad Nabil Maulana','08123456789','Lilo & Stitch','2025-05-29 13:56:11');
DELETE FROM sqlite_sequence;
INSERT INTO sqlite_sequence VALUES('tickets',18);
COMMIT;