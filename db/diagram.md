# DB Diagram

```bash
Table roles {
  id int [pk]
  name varchar
  description text
}

Table permissions {
  id int [pk]
  name varchar
  description text
}

Table role_permissions {
  id int [pk]
  role_id int
  permission_id int
}

Table users {
  id int [pk]
  username varchar
  email varchar
  password_hash varchar
  bio text
  created_at datetime
  role_id int
}

Table games {
  id int [pk]
  name varchar
  description text
  min_players int
  max_players int
  category varchar
  created_by int
}

Table comments {
  id int [pk]
  user_id int
  game_id int
  content text
  created_at datetime
}

Table sessions {
  id int [pk]
  game_id int
  host_id int
  location varchar
  date_time datetime
  status varchar
 notes text
}

Table participants {
  id int [pk]
  session_id int
  user_id int
  score int
  position int
  winner boolean
}

Ref: role_permissions.role_id > roles.id
Ref: role_permissions.permission_id > permissions.id

Ref: users.role_id > roles.id

Ref: games.created_by > users.id

Ref: comments.user_id > users.id
Ref: comments.game_id > games.id

Ref: sessions.game_id > games.id
Ref: sessions.host_id > users.id

Ref: participants.session_id > sessions.id
Ref: participants.user_id > users.id
```