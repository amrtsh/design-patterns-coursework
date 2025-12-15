// Ініціалізація бази даних HRM
db = db.getSiblingDB('hrm_db');

// Створення користувача для додатку
db.createUser({
    user: 'hrm_user',
    pwd: 'hrm_password',
    roles: [
        {
            role: 'readWrite',
            db: 'hrm_db'
        }
    ]
});

print('Database initialized successfully!');
