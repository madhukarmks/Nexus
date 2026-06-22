import { useQuery } from "@tanstack/react-query";
import { api } from "../../lib/api";
import { StatCard } from "../../components/dashboard/stat-card";
import { TableCard } from "../../components/dashboard/table-card";

export function EmployeeDashboardPage() {
  const { data } = useQuery({
    queryKey: ["employee-dashboard"],
    queryFn: () => api.employeeDashboard(1),
  });

  return (
    <div className="space-y-6">
      <section className="grid gap-4 md:grid-cols-3">
        {(data?.metrics ?? []).map((metric) => (
          <StatCard key={metric.label} label={metric.label} value={metric.value} trend={metric.trend} />
        ))}
      </section>
      <TableCard title="Personal Workspace" subtitle="Everything an employee needs, in one place">
        <div className="grid gap-4 md:grid-cols-2">
          <div className="rounded-2xl bg-sand p-4">
            <p className="text-sm font-semibold text-steel">Remaining Leave</p>
            <p className="mt-2 text-3xl font-bold text-ink">{data?.remainingLeaveDays ?? 21} days</p>
          </div>
          <div className="rounded-2xl bg-teal/10 p-4">
            <p className="text-sm font-semibold text-steel">Engagement Score</p>
            <p className="mt-2 text-3xl font-bold text-ink">{Math.round(data?.engagementScore ?? 82)}</p>
          </div>
        </div>
      </TableCard>
    </div>
  );
}

