INSERT INTO roles (name, description) VALUES
('ADMIN', 'Platform administrator'),
('MANAGER', 'Team manager'),
('EMPLOYEE', 'Employee user')
ON CONFLICT (name) DO NOTHING;

INSERT INTO departments (name, description) VALUES
('People Operations', 'HR strategy and operations'),
('Engineering', 'Product engineering and delivery'),
('Finance', 'Payroll and financial controls'),
('Sales', 'Revenue generation and account management')
ON CONFLICT (name) DO NOTHING;
