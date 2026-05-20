import { Link } from "react-router-dom";

function LandingPage() {

  return (

    <div className="min-h-screen bg-slate-950 text-white">

      {/* NAVBAR */}

      <nav className="flex justify-between items-center px-10 py-6 border-b border-slate-800">

        <h1 className="text-3xl font-bold text-cyan-400">
          Log Intelligence
        </h1>

        <div className="space-x-4">

          <Link
            to="/login"
            className="bg-cyan-500 px-5 py-2 rounded-xl"
          >
            Login
          </Link>

          <Link
            to="/register"
            className="bg-purple-600 px-5 py-2 rounded-xl"
          >
            Register
          </Link>

        </div>

      </nav>

      {/* HERO */}

      <section className="text-center py-24 px-8">

        <h1 className="text-6xl font-bold leading-tight">
          Enterprise Log Intelligence Platform 🚀
        </h1>

        <p className="mt-8 text-xl text-slate-300 max-w-4xl mx-auto">

          Real-time monitoring platform capable of detecting failures,
          unstable services, latency spikes, critical error patterns,
          and AI-powered operational insights.

        </p>

      </section>

      {/* FEATURES */}

      <section className="grid grid-cols-4 gap-6 px-12 pb-20">

        <div className="bg-slate-900 p-6 rounded-2xl border border-slate-800">

          <h2 className="text-2xl font-bold">
            AI Insights
          </h2>

          <p className="mt-4 text-slate-300">
            Detect operational anomalies automatically.
          </p>

        </div>

        <div className="bg-slate-900 p-6 rounded-2xl border border-slate-800">

          <h2 className="text-2xl font-bold">
            Live Monitoring
          </h2>

          <p className="mt-4 text-slate-300">
            Observe logs and metrics in real time.
          </p>

        </div>

        <div className="bg-slate-900 p-6 rounded-2xl border border-slate-800">

          <h2 className="text-2xl font-bold">
            Analytics
          </h2>

          <p className="mt-4 text-slate-300">
            Visualize failures using charts and trends.
          </p>

        </div>

        <div className="bg-slate-900 p-6 rounded-2xl border border-slate-800">

          <h2 className="text-2xl font-bold">
            Scalable
          </h2>

          <p className="mt-4 text-slate-300">
            Kafka + WebSocket ready architecture.
          </p>

        </div>

      </section>

    </div>

  );
}

export default LandingPage;