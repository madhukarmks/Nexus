import { useQuery } from "@tanstack/react-query";
import { api } from "../../lib/api";
import { StatCard } from "../../components/dashboard/stat-card";
import { TableCard } from "../../components/dashboard/table-card";

export function ManagerDashboardPage() {
  const { data } = useQuery({
    queryKey: ["manager-dashboard"],
    queryFn: () => api.managerDashboard(1),
  });

  return (
    <div className="space-y-6">
      <section className="grid gap-4 md:grid-cols-3">
        {(data?.metrics ?? []).map((metric) => (
          <StatCard key={metric.label} label={metric.label} value={metric.value} trend={metric.trend} />
        ))}
      </section>
      <TableCard title="Manager Focus" subtitle="Direct reports, approvals, and intervention signals">
        <div className="grid gap-4 md:grid-cols-2">
          <div className="rounded-2xl bg-white/80 p-4">
            <p className="text-sm font-semibold text-steel">Direct Reports</p>
            <p className="mt-2 text-3xl font-bold">{data?.directReports ?? 12}</p>
          </div>
          <div className="rounded-2xl bg-white/80 p-4">
            <p className="text-sm font-semibold text-steel">Pending Reviews</p>
            <p className="mt-2 text-3xl font-bold">{data?.pendingReviews ?? 3}</p>
          </div>
        </div>
      </TableCard>
    </div>
  );
}

