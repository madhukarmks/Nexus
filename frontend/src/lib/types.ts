export type Metric = {
  label: string;
  value: string;
  trend: string;
};

export type AdminDashboard = {
  metrics: Metric[];
  payrollThisMonth: string;
  pendingApprovals: number;
  totalEmployees: number;
};

export type ManagerDashboard = {
  metrics: Metric[];
  directReports: number;
  pendingReviews: number;
};

export type EmployeeDashboard = {
  metrics: Metric[];
  remainingLeaveDays: number;
  engagementScore: number;
};

export type EmployeeRow = {
  id: number;
  employeeCode: string;
  fullName: string;
  email: string;
  department: string;
  role: string;
  status: string;
};

export type PayrollRow = {
  id: number;
  employeeId: number;
  payrollMonth: string;
  grossPay: number;
  taxDeduction: number;
  netPay: number;
  status: string;
};

export type AttendanceAnalytics = {
  presentCount: number;
  absentCount: number;
  lateCount: number;
  onTimePercentage: number;
};

export type AttritionResponse = {
  employeeId: number;
  riskScore: number;
  drivers: string[];
};

export type EngagementResponse = {
  employeeId: number;
  score: number;
  signals: string;
};

export type SkillGapResponse = {
  employeeId: number;
  matchScore: number;
  gaps: string;
  recommendation: string;
};
