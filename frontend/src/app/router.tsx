import { createBrowserRouter } from "react-router-dom";
import { AppShell } from "../components/layout/app-shell";
import { AdminDashboardPage } from "../pages/dashboard/admin-page";
import { ManagerDashboardPage } from "../pages/dashboard/manager-page";
import { EmployeeDashboardPage } from "../pages/dashboard/employee-page";
import { EmployeesPage } from "../pages/employees-page";
import { AttendancePage } from "../pages/attendance-page";
import { PayrollPage } from "../pages/payroll-page";
import { PerformancePage } from "../pages/performance-page";
import { AiInsightsPage } from "../pages/ai-insights-page";
import { LoginPage } from "../pages/login-page";

export const router = createBrowserRouter([
  { path: "/login", element: <LoginPage /> },
  {
    path: "/",
    element: <AppShell />,
    children: [
      { index: true, element: <AdminDashboardPage /> },
      { path: "manager", element: <ManagerDashboardPage /> },
      { path: "employee", element: <EmployeeDashboardPage /> },
      { path: "employees", element: <EmployeesPage /> },
      { path: "attendance", element: <AttendancePage /> },
      { path: "payroll", element: <PayrollPage /> },
      { path: "performance", element: <PerformancePage /> },
      { path: "ai-insights", element: <AiInsightsPage /> },
    ],
  },
]);
