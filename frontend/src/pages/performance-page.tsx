import { useQuery } from "@tanstack/react-query";
import { api } from "../lib/api";
import { TableCard } from "../components/dashboard/table-card";

export function PerformancePage() {
  const goals = useQuery({
    queryKey: ["goals"],
    queryFn: () => api.goals(1),
  });

  const reviews = useQuery({
    queryKey: ["reviews"],
    queryFn: () => api.reviews(1),
  });

  return (
    <div className="grid gap-6 xl:grid-cols-2">
      <TableCard title="Goals" subtitle="Quarterly objectives and delivery tracking">
        <ul className="space-y-3 text-sm">
          {(goals.data ?? [
            { id: 1, title: "Lift payroll automation coverage", status: "IN_PROGRESS" },
            { id: 2, title: "Increase engagement score by 5 points", status: "NOT_STARTED" },
          ]).map((goal: any) => (
            <li key={goal.id} className="rounded-2xl bg-white/70 p-4">
              <div className="font-semibold">{goal.title}</div>
              <div className="text-steel">{goal.status}</div>
            </li>
          ))}
        </ul>
      </TableCard>

      <TableCard title="Reviews" subtitle="360 feedback and performance calibration">
        <ul className="space-y-3 text-sm">
          {(reviews.data ?? [
            { id: 1, summary: "Strong leadership and delivery", rating: 5 },
            { id: 2, summary: "Needs coaching on prioritization", rating: 3 },
          ]).map((review: any) => (
            <li key={review.id} className="rounded-2xl bg-white/70 p-4">
              <div className="font-semibold">{review.summary}</div>
              <div className="text-steel">Rating: {review.rating}/5</div>
            </li>
          ))}
        </ul>
      </TableCard>
    </div>
  );
}

