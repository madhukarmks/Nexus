import { useQuery } from "@tanstack/react-query";
import { api } from "../lib/api";
import { TableCard } from "../components/dashboard/table-card";
import type { PayrollRow } from "../lib/types";

const fallbackRows: PayrollRow[] = [
  { id: 1, employeeId: 1, payrollMonth: "2026-06", grossPay: 12000, taxDeduction: 2160, netPay: 9840, status: "PROCESSED" },
  { id: 2, employeeId: 2, payrollMonth: "2026-06", grossPay: 8900, taxDeduction: 1602, netPay: 7298, status: "PROCESSED" },
];

export function PayrollPage() {
  const { data } = useQuery({
    queryKey: ["payroll"],
    queryFn: () => api.payroll(1),
  });

  const rows = (data as PayrollRow[] | undefined) ?? fallbackRows;

  return (
    <TableCard title="Payroll Command Center" subtitle="Automated salaries, deductions, and exports">
      <div className="overflow-x-auto">
        <table className="min-w-full text-left text-sm">
          <thead className="text-steel">
            <tr>
              <th className="pb-3">Month</th>
              <th className="pb-3">Gross</th>
              <th className="pb-3">Tax</th>
              <th className="pb-3">Net</th>
              <th className="pb-3">Status</th>
            </tr>
          </thead>
          <tbody className="divide-y divide-black/5">
            {rows.map((row) => (
              <tr key={row.id}>
                <td className="py-3">{row.payrollMonth}</td>
                <td className="py-3">${row.grossPay}</td>
                <td className="py-3">${row.taxDeduction}</td>
                <td className="py-3 font-semibold">${row.netPay}</td>
                <td className="py-3">{row.status}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </TableCard>
  );
}

