create table users(
                      id serial PRIMARY KEY,
                      login varchar(100) NOT NULL UNIQUE,
                      password varchar(255) NOT NULL
);

create table roles(
                      id serial PRIMARY KEY,
                      name varchar(15) NOT NULL
);

create table user_roles(
                           id serial PRIMARY KEY,
                           user_id integer NOT NULL references users(id) on delete cascade,
                           role_id integer Not Null references roles(id) on delete cascade,
                           UNIQUE (user_id, role_id)
);

create table players(
                        id serial Primary Key,
                        user_id integer NOT NULL references users(id)  on delete cascade,
                        name varchar(100) NOT NULL,
                        age integer check ( age>0 ),
                        gender varchar(10) CHECK (gender IN ('MALE','FEMALE')),
                        height numeric(5,2),
                        weight numeric(5,2),
                        info varchar(200),
                        accepted boolean default false
);

create table teams(
                      id serial PRIMARY KEY,
                      name varchar(100) NOT NULL UNIQUE,
                      score integer default 0,
                      place integer
);

create table schedule(
                         id serial PRIMARY KEY,
                         first_team integer references teams(id) on delete cascade,
                         second_team integer references teams(id) on delete cascade,
                         match_date timestamp,
                         CHECK (first_team <> second_team),
                         CHECK (first_team < second_team),
                         UNIQUE (first_team, second_team)
);

create table team_players(
                             id serial PRIMARY KEY,
                             team_id integer NOT NULL references teams(id) on delete cascade,
                             player_id integer NOT NULL  references players(id) on delete cascade,
                             UNIQUE (team_id, player_id)
);

alter table schedule add column winner_id integer references teams(id);

ALTER TABLE schedule ADD COLUMN finished BOOLEAN NOT NULL DEFAULT FALSE;

ALTER TABLE teams ALTER COLUMN score SET DEFAULT 0;

ALTER TABLE teams ALTER COLUMN score SET NOT NULL;

ALTER TABLE teams DROP COLUMN place;

ALTER TABLE teams ALTER COLUMN score SET DEFAULT 0;