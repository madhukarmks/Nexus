import { useQuery } from "@tanstack/react-query";
import { api } from "../lib/api";
import { Card } from "../components/ui/card";

export function AiInsightsPage() {
  const attrition = useQuery({
    queryKey: ["attrition"],
    queryFn: () => api.attrition(1),
  });
  const engagement = useQuery({
    queryKey: ["engagement"],
    queryFn: () => api.engagement(1),
  });
  const skillGap = useQuery({
    queryKey: ["skill-gap"],
    queryFn: () => api.skillGap(1),
  });

  return (
    <div className="grid gap-6 xl:grid-cols-3">
      <Card>
        <p className="text-sm font-semibold uppercase tracking-[0.2em] text-coral">Attrition Prediction</p>
        <h2 className="mt-3 text-3xl font-bold">{Math.round((attrition.data?.riskScore ?? 0.22) * 100)}%</h2>
        <p className="mt-3 text-sm text-steel">{(attrition.data?.drivers ?? ["Stable performance and attendance signals"]).join(", ")}</p>
      </Card>
      <Card>
        <p className="text-sm font-semibold uppercase tracking-[0.2em] text-teal">Engagement Score</p>
        <h2 className="mt-3 text-3xl font-bold">{Math.round(engagement.data?.score ?? 82)}</h2>
        <p className="mt-3 text-sm text-steel">{engagement.data?.signals ?? "rating=4.2, presentDays=20"}</p>
      </Card>
      <Card>
        <p className="text-sm font-semibold uppercase tracking-[0.2em] text-moss">Skill Gap</p>
        <h2 className="mt-3 text-3xl font-bold">{Math.round(skillGap.data?.matchScore ?? 78)}%</h2>
        <p className="mt-3 text-sm text-steel">{skillGap.data?.recommendation ?? "Upskill plan: cloud architecture, workforce analytics"}</p>
      </Card>
    </div>
  );
}

