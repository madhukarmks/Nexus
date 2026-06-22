import { Button } from "../components/ui/button";
import { Card } from "../components/ui/card";

export function LoginPage() {
  return (
    <div className="flex min-h-screen items-center justify-center px-4">
      <Card className="w-full max-w-md">
        <p className="text-sm uppercase tracking-[0.2em] text-steel">Welcome back</p>
        <h1 className="mt-3 text-3xl font-bold text-ink">Sign in to NexusHR</h1>
        <div className="mt-6 space-y-4">
          <input className="w-full rounded-2xl border border-black/10 bg-white px-4 py-3" placeholder="Username" />
          <input className="w-full rounded-2xl border border-black/10 bg-white px-4 py-3" placeholder="Password" type="password" />
          <Button className="w-full">Access Platform</Button>
        </div>
      </Card>
    </div>
  );
}

