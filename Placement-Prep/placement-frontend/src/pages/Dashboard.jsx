import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function Dashboard() {
  const [data, setData] = useState(null);
  const navigate = useNavigate();

  useEffect(() => {
    const fetchDashboard = async () => {
      try {
        const userId = localStorage.getItem("userId");

        const res = await API.get(`/attempts/dashboard/${userId}`);
        setData(res.data);

      } catch (err) {
        console.error(err);
      }
    };

    fetchDashboard();
  }, []);

  const handleLogout = () => {
    localStorage.removeItem("token");
    localStorage.removeItem("userId");
    navigate("/");
  };

  if (!data) 
    return <h3>Loading...</h3>;

  return (
    <div style={{ padding: "50px" }}>
      <h2>Dashboard</h2>

      <p>Total Attempts: {data.totalAttempts}</p>
      <p>Accuracy: {data.accuracy}%</p>
      <p>Weakest Topic: {data.weakestTopic}</p>
      <button onClick={() => navigate("/attempt")}>
        Go to Attempt
      </button>
      <button onClick={handleLogout}>Logout</button>
      <button onClick={() => navigate("/mocktest")}>
        Start Mock Test
      </button>
    </div>
  );
}

export default Dashboard;