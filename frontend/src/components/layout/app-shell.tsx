import { Bell, BrainCircuit, CalendarClock, LayoutDashboard, Landmark, Sparkles, Users } from "lucide-react";
import { Link, NavLink, Outlet } from "react-router-dom";
import { Badge } from "../ui/badge";
import { cn } from "../../lib/utils";

const navigation = [
  { to: "/", label: "Admin", icon: LayoutDashboard },
  { to: "/manager", label: "Manager", icon: Users },
  { to: "/employee", label: "Employee", icon: Sparkles },
  { to: "/employees", label: "People", icon: Users },
  { to: "/attendance", label: "Attendance", icon: CalendarClock },
  { to: "/payroll", label: "Payroll", icon: Landmark },
  { to: "/performance", label: "Performance", icon: Bell },
  { to: "/ai-insights", label: "AI Lab", icon: BrainCircuit },
];

export function AppShell() {
  return (
    <div className="min-h-screen px-4 py-6 md:px-6">
      <div className="mx-auto grid max-w-7xl gap-6 lg:grid-cols-[280px,1fr]">
        <aside className="glass-panel flex flex-col gap-6 p-6">
          <div>
            <Link to="/" className="flex items-center gap-3">
              <div className="rounded-2xl bg-ink px-3 py-2 font-display text-lg font-bold text-white">NH</div>
              <div>
                <p className="font-display text-2xl font-bold text-ink">NexusHR</p>
                <p className="text-sm text-steel">Workforce Intelligence</p>
              </div>
            </Link>
          </div>
          <div className="rounded-3xl bg-ink px-5 py-4 text-white">
            <Badge className="bg-white/10 text-white">Live</Badge>
            <p className="mt-4 font-display text-xl">Command center for the entire employee journey.</p>
          </div>
          <nav className="space-y-2">
            {navigation.map((item) => {
              const Icon = item.icon;
              return (
                <NavLink
                  key={item.to}
                  to={item.to}
                  className={({ isActive }) =>
                    cn(
                      "flex items-center gap-3 rounded-2xl px-4 py-3 text-sm font-semibold transition",
                      isActive ? "bg-teal text-white shadow-panel" : "text-ink hover:bg-white/70",
                    )
                  }
                >
                  <Icon className="h-4 w-4" />
                  {item.label}
                </NavLink>
              );
            })}
          </nav>
        </aside>

        <main className="space-y-6">
          <header className="glass-panel flex flex-col gap-4 p-6 md:flex-row md:items-center md:justify-between">
            <div>
              <p className="text-sm uppercase tracking-[0.2em] text-steel">Enterprise HR Platform</p>
              <h1 className="mt-2 text-3xl font-bold text-ink">NexusHR Operations Hub</h1>
            </div>
            <div className="rounded-2xl bg-sand px-4 py-3 text-sm font-semibold text-ink">
              SLA 99.95% • Auto-scaling • AI assisted
            </div>
          </header>
          <Outlet />
        </main>
      </div>
    </div>
  );
}

