import { useEffect, useState } from "react";
import axios from "axios";

import {
  BarChart,
  Bar,
  XAxis,
  YAxis,
  Tooltip,
  ResponsiveContainer,
} from "recharts";

function Dashboard() {

  const [stats, setStats] = useState({
    total: 0,
    errors: 0,
    warnings: 0,
    infos: 0,
    unstableServices: [],
    slowServices: [],
    healthyServices: [],
    aiInsights: [],
  });

  const [logs, setLogs] = useState([]);

  useEffect(() => {

    fetchDashboardData();

    const interval = setInterval(() => {

      fetchDashboardData();

    }, 5000);

    return () => clearInterval(interval);

  }, []);

  const fetchDashboardData = async () => {

    try {

      const statsResponse = await axios.get(
        "http://localhost:8080/api/dashboard/stats"
      );

      setStats(statsResponse.data);

      const logsResponse = await axios.get(
        "http://localhost:8080/api/dashboard/logs"
      );

      setLogs(logsResponse.data);

    } catch (error) {

      console.log(error);

    }
  };

  const chartData = [
    {
      name: "Errors",
      value: stats.errors,
    },
    {
      name: "Warnings",
      value: stats.warnings,
    },
    {
      name: "Infos",
      value: stats.infos,
    },
  ];

  const getLogColor = (level) => {

    if (level === "ERROR") {
      return "bg-red-800";
    }

    if (level === "WARN") {
      return "bg-yellow-700";
    }

    return "bg-slate-700";
  };

  return (

    <div className="min-h-screen bg-slate-900 text-white p-8">

      <h1 className="text-4xl font-bold mb-10">
        Log Intelligence Dashboard 🚀
      </h1>

      {/* AI INSIGHTS */}

      {stats.aiInsights && stats.aiInsights.length > 0 && (

        <div className="bg-purple-900 p-5 rounded-2xl mb-6">

          <h2 className="text-2xl font-bold">
            🧠 AI Insights
          </h2>

          {stats.aiInsights.map((insight, index) => (

            <p key={index} className="mt-2">
              🚀 {insight}
            </p>

          ))}

        </div>
      )}

      {/* UNSTABLE */}

      {stats.unstableServices &&
        stats.unstableServices.length > 0 && (

        <div className="bg-red-900 p-5 rounded-2xl mb-6">

          <h2 className="text-2xl font-bold">
            🚨 Unstable Services
          </h2>

          {stats.unstableServices.map((service) => (

            <p key={service} className="mt-2">
              ⚠ {service}
            </p>

          ))}

        </div>
      )}

      {/* SLOW */}

      {stats.slowServices &&
        stats.slowServices.length > 0 && (

        <div className="bg-yellow-700 p-5 rounded-2xl mb-6">

          <h2 className="text-2xl font-bold">
            ⚠ Slow Services
          </h2>

          {stats.slowServices.map((service) => (

            <p key={service} className="mt-2">
              ⚠ {service}
            </p>

          ))}

        </div>
      )}

      {/* HEALTHY */}

      {stats.healthyServices &&
        stats.healthyServices.length > 0 && (

        <div className="bg-green-700 p-5 rounded-2xl mb-6">

          <h2 className="text-2xl font-bold">
            ✅ Healthy Services
          </h2>

          {stats.healthyServices.map((service) => (

            <p key={service} className="mt-2">
              ✅ {service}
            </p>

          ))}

        </div>
      )}

      {/* STATS */}

      <div className="grid grid-cols-4 gap-6 mb-10">

        <div className="bg-slate-800 p-6 rounded-2xl">

          <h2>Total Logs</h2>

          <p className="text-4xl mt-4">
            {stats.total}
          </p>

        </div>

        <div className="bg-red-800 p-6 rounded-2xl">

          <h2>Errors</h2>

          <p className="text-4xl mt-4">
            {stats.errors}
          </p>

        </div>

        <div className="bg-yellow-700 p-6 rounded-2xl">

          <h2>Warnings</h2>

          <p className="text-4xl mt-4">
            {stats.warnings}
          </p>

        </div>

        <div className="bg-green-700 p-6 rounded-2xl">

          <h2>Infos</h2>

          <p className="text-4xl mt-4">
            {stats.infos}
          </p>

        </div>

      </div>

      {/* CHART */}

      <div className="bg-slate-800 p-6 rounded-2xl mb-10">

        <h2 className="text-2xl mb-6">
          📈 Log Analytics
        </h2>

        <ResponsiveContainer width="100%" height={300}>

          <BarChart data={chartData}>

            <XAxis dataKey="name" />

            <YAxis />

            <Tooltip />

            <Bar
              dataKey="value"
              fill="#3b82f6"
            />

          </BarChart>

        </ResponsiveContainer>

      </div>

      {/* LIVE LOGS */}

      <div className="bg-slate-800 p-6 rounded-2xl">

        <h2 className="text-2xl mb-6">
          Live Logs
        </h2>

        <div className="space-y-4">

          {logs.map((log) => (

            <div
              key={log.id}
              className={`${getLogColor(log.level)} p-4 rounded-xl`}
            >

              <div className="flex justify-between">

                <p className="font-bold text-lg">
                  [{log.level}]
                </p>

                <p className="text-sm text-gray-300">
                  {log.timestamp}
                </p>

              </div>

              <p className="mt-3 text-lg">
                {log.message}
              </p>

              <p className="mt-2 text-sm text-gray-200">
                Service: {log.serviceName}
              </p>

            </div>

          ))}

        </div>

      </div>

    </div>
  );
}

export default Dashboard;