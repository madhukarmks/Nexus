import { useQuery } from "@tanstack/react-query";
import { api, demo } from "../../lib/api";
import { StatCard } from "../../components/dashboard/stat-card";
import { TableCard } from "../../components/dashboard/table-card";

export function AdminDashboardPage() {
  const { data } = useQuery({
    queryKey: ["admin-dashboard"],
    queryFn: api.adminDashboard,
  });

  const metrics = data?.metrics ?? demo.metrics;

  return (
    <div className="space-y-6">
      <section className="grid gap-4 md:grid-cols-3">
        {metrics.map((metric) => (
          <StatCard key={metric.label} label={metric.label} value={metric.value} trend={metric.trend} />
        ))}
      </section>

      <section className="grid gap-6 xl:grid-cols-[1.3fr,0.9fr]">
        <TableCard title="Executive Snapshot" subtitle="Realtime view across people, pay, and performance">
          <div className="grid gap-4 md:grid-cols-2">
            <div className="rounded-2xl bg-coral/10 p-4">
              <p className="text-sm font-semibold uppercase tracking-[0.18em] text-coral">Payroll Spend</p>
              <p className="mt-3 text-3xl font-bold text-ink">${data?.payrollThisMonth ?? "245,000"}</p>
            </div>
            <div className="rounded-2xl bg-teal/10 p-4">
              <p className="text-sm font-semibold uppercase tracking-[0.18em] text-teal">Pending Approvals</p>
              <p className="mt-3 text-3xl font-bold text-ink">{data?.pendingApprovals ?? 18}</p>
            </div>
          </div>
        </TableCard>

        <TableCard title="Platform Readiness" subtitle="Operational maturity indicators">
          <ul className="space-y-3 text-sm text-ink">
            <li>JWT authentication, refresh tokens, and role policies are enabled.</li>
            <li>Attendance, payroll, and AI services are exposed through dedicated APIs.</li>
            <li>Kubernetes, Helm, Prometheus, Grafana, and Sentry assets are bundled.</li>
          </ul>
        </TableCard>
      </section>
    </div>
  );
}

