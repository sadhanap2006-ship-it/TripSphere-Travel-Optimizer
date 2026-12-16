-- Create an admin by promoting an existing registered account.
-- Replace the username with the account you registered through TripSphere.
UPDATE users SET role='ADMIN' WHERE username='REPLACE_WITH_YOUR_USERNAME';
