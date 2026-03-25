CREATE TABLE Playlist (
    playlist_id INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(100) NOT NULL,
    owner BIT NOT NULL
);

CREATE TABLE Track (
    track_id INT IDENTITY(1,1) PRIMARY KEY,
    title NVARCHAR(100) NOT NULL,
    performer NVARCHAR(100) NOT NULL,
    duration INTEGER NOT NULL,
    album NVARCHAR(100),
    playcount INTEGER,
    publication_date DATETIME,
    description NVARCHAR(100),
    offline_available BIT NOT NULL
);

CREATE TABLE [User] (
    user_id INT IDENTITY(1,1) PRIMARY KEY,
    username NVARCHAR(100) NOT NULL UNIQUE,
    password NVARCHAR(100) NOT NULL,
    full_name NVARCHAR(100)
);

CREATE TABLE Token (
    token_id INT IDENTITY(1,1) PRIMARY KEY,
    user_id INT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES [User](user_id) ON DELETE CASCADE
);

CREATE TABLE Track_In_Playlist (
    tip_id INT IDENTITY(1,1) PRIMARY KEY,
    offline_available BIT NOT NULL,
    track_id INT NOT NULL,
    playlist_id INT NOT NULL,
    FOREIGN KEY (track_id) REFERENCES Track(track_id) ON DELETE CASCADE,
    FOREIGN KEY (playlist_id) REFERENCES Playlist(playlist_id) ON DELETE CASCADE,
    UNIQUE(track_id, playlist_id)
);
