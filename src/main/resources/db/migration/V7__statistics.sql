-- Modul statistics: broj promena po statusu rezervacije, trajno u bazi.
CREATE TABLE reservation_statistics (
                                        status  VARCHAR(20) NOT NULL PRIMARY KEY,
                                        total   BIGINT      NOT NULL DEFAULT 0
);