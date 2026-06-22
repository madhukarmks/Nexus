import type {
  AdminDashboard,
  AttendanceAnalytics,
  AttritionResponse,
  EmployeeDashboard,
  EmployeeRow,
  EngagementResponse,
  ManagerDashboard,
  PayrollRow,
  SkillGapResponse,
} from "./types";

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL ?? "http://localhost:8080/api/v1";

type ApiEnvelope<T> = {
  success: boolean;
  data: T;
  message: string;
  timestamp: string;
};

async function request<T>(path: string): Promise<T> {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    headers: {
      "Content-Type": "application/json",
      Authorization: `Bearer ${localStorage.getItem("nexushr.accessToken") ?? ""}`,
    },
  });

  if (!response.ok) {
    throw new Error(`Request failed with status ${response.status}`);
  }

  const body = (await response.json()) as ApiEnvelope<T>;
  return body.data;
}

export const api = {
  adminDashboard: () => request<AdminDashboard>("/dashboard/admin"),
  managerDashboard: (employeeId: number) => request<ManagerDashboard>(`/dashboard/manager?employeeId=${employeeId}`),
  employeeDashboard: (employeeId: number) => request<EmployeeDashboard>(`/dashboard/employee?employeeId=${employeeId}`),
  employees: () => request<EmployeeRow[]>("/employees"),
  attendanceAnalytics: () => request<AttendanceAnalytics>("/attendance/analytics"),
  payroll: (employeeId: number) => request<PayrollRow[]>(`/payroll?employeeId=${employeeId}`),
  goals: (employeeId: number) => request<Array<{ id: number; title: string; status: string }>>(`/goals?employeeId=${employeeId}`),
  reviews: (employeeId: number) => request<Array<{ id: number; summary: string; rating: number }>>(`/reviews?employeeId=${employeeId}`),
  attrition: (employeeId: number) => request<AttritionResponse>(`/ai/attrition-risk/${employeeId}`),
  engagement: (employeeId: number) => request<EngagementResponse>(`/ai/engagement-score/${employeeId}`),
  skillGap: (employeeId: number) => request<SkillGapResponse>(`/ai/skill-gap/${employeeId}`),
};

export const demo = {
  metrics: [
    { label: "Employees", value: "1,248", trend: "+6.4%" },
    { label: "Attendance", value: "96.1%", trend: "+1.2%" },
    { label: "Payroll Accuracy", value: "99.8%", trend: "stable" },
  ],
};
