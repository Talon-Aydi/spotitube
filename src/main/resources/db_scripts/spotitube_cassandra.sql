
-- =========================================================
-- KEYSPACE
-- =========================================================
CREATE KEYSPACE IF NOT EXISTS store
WITH REPLICATION = {
    'class': 'SimpleStrategy',
    'replication_factor': 1
};

USE store;

-- =========================================================
-- USERS (query: get user by id / username lookup in app)
-- =========================================================
CREATE TABLE user_by_id (
  user_id int PRIMARY KEY,
  username text,
  password text,
  full_name text
);

CREATE TABLE user_by_login (
    username text PRIMARY KEY,
    user_id int,
    password text,
    full_name text
);

-- =========================================================
-- TOKENS (query: get token by user)
-- =========================================================
CREATE TABLE token_by_user (
  user_id int PRIMARY KEY,
  auth_token text,
  full_name text
);

-- =========================================================
-- PLAYLISTS (query: get playlist by id)
-- =========================================================
CREATE TABLE playlist_by_id (
                                playlist_id int PRIMARY KEY,
                                name text,
                                owner_id int
);

-- =========================================================
-- TRACKS (global catalog)
-- query: get track details by id
-- =========================================================
CREATE TABLE track_by_id (
                             track_id int PRIMARY KEY,
                             title text,
                             performer text,
                             duration int,
                             album text,
                             playcount int,
                             publication_date timestamp,
                             description text,
                             offline_available boolean
);

-- =========================================================
-- TRACKS BY PLAYLIST (main denormalized table)
-- query: get all tracks in a playlist
-- =========================================================
CREATE TABLE tracks_by_playlist (
                                    playlist_id int,
                                    track_id int,
                                    title text,
                                    performer text,
                                    duration int,
                                    album text,
                                    playcount int,
                                    publication_date timestamp,
                                    description text,
                                    offline_available boolean,
                                    PRIMARY KEY (playlist_id, track_id)
);