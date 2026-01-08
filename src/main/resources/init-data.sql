-- Initialize Currency table with common currencies
INSERT INTO currency (code, name, symbol) VALUES 
('PEN', 'Peruvian Soles', 'S/.') ON CONFLICT (code) DO NOTHING;

INSERT INTO currency (code, name, symbol) VALUES 
('USD', 'United States Dollar', '$') ON CONFLICT (code) DO NOTHING;

INSERT INTO currency (code, name, symbol) VALUES 
('EUR', 'Euro', '€') ON CONFLICT (code) DO NOTHING;

INSERT INTO currency (code, name, symbol) VALUES 
('GBP', 'British Pound', '£') ON CONFLICT (code) DO NOTHING;

INSERT INTO currency (code, name, symbol) VALUES 
('JPY', 'Japanese Yen', '¥') ON CONFLICT (code) DO NOTHING;

-- Initialize AccountType table with common account types
INSERT INTO account_type (name, description) VALUES 
('Savings', 'Standard savings account for storing funds') ON CONFLICT (name) DO NOTHING;

INSERT INTO account_type (name, description) VALUES 
('Current', 'Checking account for daily transactions') ON CONFLICT (name) DO NOTHING;

INSERT INTO account_type (name, description) VALUES 
('CTS', 'Severance compensation fund account (Compensación de Tiempo de Servicio)') ON CONFLICT (name) DO NOTHING;

INSERT INTO account_type (name, description) VALUES 
('Investment', 'Account designed for investment purposes') ON CONFLICT (name) DO NOTHING;

INSERT INTO account_type (name, description) VALUES 
('Credit', 'Credit account for borrowing') ON CONFLICT (name) DO NOTHING;
