import { BrowserRouter, Routes, Route } from "react-router-dom";
import Login from "./pages/Login";
import Dashboard from "./pages/Dashboard";
import Attempt from "./pages/Attempt";
import MockTest from "./pages/MockTest";

function App() {
  const token = localStorage.getItem("token");
  <h1 className="text-5xl text-red-500">TEST</h1>
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Login />} />
        <Route path="/dashboard" element={<Dashboard />} />
        <Route path="/attempt" element={token ? <Attempt /> : <Login />} />
        <Route path="/mocktest" element={<MockTest />} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;