import { useQuery } from "@tanstack/react-query";
import { api } from "../lib/api";
import { TableCard } from "../components/dashboard/table-card";
import type { EmployeeRow } from "../lib/types";

const fallbackRows: EmployeeRow[] = [
  { id: 1, employeeCode: "EMP-1001", fullName: "Ava Thompson", email: "ava@nexushr.com", department: "Engineering", role: "MANAGER", status: "ACTIVE" },
  { id: 2, employeeCode: "EMP-1002", fullName: "Leo Carter", email: "leo@nexushr.com", department: "People Operations", role: "EMPLOYEE", status: "ONBOARDING" },
];

export function EmployeesPage() {
  const { data } = useQuery({
    queryKey: ["employees"],
    queryFn: api.employees,
  });

  const rows = (data as EmployeeRow[] | undefined) ?? fallbackRows;

  return (
    <TableCard title="Employee Directory" subtitle="Onboarding, role assignment, and lifecycle readiness">
      <div className="overflow-x-auto">
        <table className="min-w-full text-left text-sm">
          <thead className="text-steel">
            <tr>
              <th className="pb-3">Code</th>
              <th className="pb-3">Name</th>
              <th className="pb-3">Department</th>
              <th className="pb-3">Role</th>
              <th className="pb-3">Status</th>
            </tr>
          </thead>
          <tbody className="divide-y divide-black/5">
            {rows.map((row) => (
              <tr key={row.id}>
                <td className="py-3">{row.employeeCode}</td>
                <td className="py-3">
                  <div className="font-semibold">{row.fullName}</div>
                  <div className="text-steel">{row.email}</div>
                </td>
                <td className="py-3">{row.department}</td>
                <td className="py-3">{row.role}</td>
                <td className="py-3">{row.status}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </TableCard>
  );
}

