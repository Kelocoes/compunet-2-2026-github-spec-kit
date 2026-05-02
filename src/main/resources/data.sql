-- Insert default roles
INSERT INTO roles (id, name, description) VALUES 
(1, 'user', 'Default user role with basic permissions'),
(2, 'admin', 'Administrator role with full permissions');

-- Insert permissions
INSERT INTO permissions (id, name, description) VALUES 
(1, 'READ_PROFILE', 'Permission to read user profile'),
(2, 'WRITE_PROFILE', 'Permission to edit user profile'),
(3, 'DELETE_PROFILE', 'Permission to delete user profile'),
(4, 'READ_USERS', 'Permission to view all users'),
(5, 'WRITE_USERS', 'Permission to create or edit users'),
(6, 'DELETE_USERS', 'Permission to delete users'),
(7, 'MANAGE_ROLES', 'Permission to manage roles and permissions');

-- Assign permissions to user role
INSERT INTO role_permissions (role_id, permission_id) VALUES 
(1, 1),  -- user can READ_PROFILE
(1, 2);  -- user can WRITE_PROFILE

-- Assign permissions to admin role
INSERT INTO role_permissions (role_id, permission_id) VALUES 
(2, 1),  -- admin can READ_PROFILE
(2, 2),  -- admin can WRITE_PROFILE
(2, 3),  -- admin can DELETE_PROFILE
(2, 4),  -- admin can READ_USERS
(2, 5),  -- admin can WRITE_USERS
(2, 6),  -- admin can DELETE_USERS
(2, 7);  -- admin can MANAGE_ROLES
