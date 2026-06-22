import type { HTMLAttributes } from "react";
import { cn } from "../../lib/utils";

export function Badge({ className, ...props }: HTMLAttributes<HTMLSpanElement>) {
  return (
    <span
      className={cn(
        "inline-flex rounded-full bg-teal/10 px-3 py-1 text-xs font-semibold uppercase tracking-[0.18em] text-teal",
        className,
      )}
      {...props}
    />
  );
}

