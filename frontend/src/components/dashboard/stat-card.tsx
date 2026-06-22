import { ArrowUpRight } from "lucide-react";
import { Card } from "../ui/card";

type StatCardProps = {
  label: string;
  value: string;
  trend: string;
};

export function StatCard({ label, value, trend }: StatCardProps) {
  return (
    <Card className="relative overflow-hidden">
      <div className="absolute right-0 top-0 h-24 w-24 rounded-full bg-coral/10 blur-2xl" />
      <p className="text-sm font-semibold uppercase tracking-[0.18em] text-steel">{label}</p>
      <div className="mt-3 flex items-end justify-between gap-4">
        <h3 className="text-3xl font-bold text-ink">{value}</h3>
        <span className="inline-flex items-center gap-1 rounded-full bg-moss/10 px-3 py-1 text-xs font-semibold text-moss">
          <ArrowUpRight className="h-3.5 w-3.5" />
          {trend}
        </span>
      </div>
    </Card>
  );
}

