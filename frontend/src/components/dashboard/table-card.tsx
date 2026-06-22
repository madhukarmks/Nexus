import type { ReactNode } from "react";
import { Card } from "../ui/card";

type TableCardProps = {
  title: string;
  subtitle: string;
  children: ReactNode;
};

export function TableCard({ title, subtitle, children }: TableCardProps) {
  return (
    <Card>
      <div className="mb-4">
        <h2 className="text-xl font-bold text-ink">{title}</h2>
        <p className="text-sm text-steel">{subtitle}</p>
      </div>
      {children}
    </Card>
  );
}

