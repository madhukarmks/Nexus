import { useQuery } from "@tanstack/react-query";
import { api } from "../lib/api";
import { StatCard } from "../components/dashboard/stat-card";

export function AttendancePage() {
  const { data } = useQuery({
    queryKey: ["attendance-analytics"],
    queryFn: api.attendanceAnalytics,
  });

  return (
    <section className="grid gap-4 md:grid-cols-4">
      <StatCard label="Present" value={String(data?.presentCount ?? 1180)} trend="+2%" />
      <StatCard label="Absent" value={String(data?.absentCount ?? 25)} trend="-4%" />
      <StatCard label="Late" value={String(data?.lateCount ?? 43)} trend="-1%" />
      <StatCard label="On-Time %" value={`${Math.round(data?.onTimePercentage ?? 96)}%`} trend="+1%" />
    </section>
  );
}

