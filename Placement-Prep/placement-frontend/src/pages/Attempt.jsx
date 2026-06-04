import { useEffect, useState } from "react";
import API from "../services/api";

function Attempt() {
  const [questions, setQuestions] = useState([]);

  useEffect(() => {
    const fetchQuestions = async () => {
      const res = await API.get("/questions");
      setQuestions(res.data);
    };

    fetchQuestions();
  }, []);

  const handleAttempt = async (questionId, isCorrect) => {
    const userId = localStorage.getItem("userId");

    await API.post("/attempts", {
      userId,
      questionId,
      isCorrect,
    });

    alert("Attempt recorded!");
  };

  return (
    <div style={{ padding: "50px" }}>
      <h2>Attempt Questions</h2>

      {questions.map((q) => (
        <div key={q.id}>
          <p>{q.title}</p>

          <button onClick={() => handleAttempt(q.id, true)}>
            Correct
          </button>

          <button onClick={() => handleAttempt(q.id, false)}>
            Wrong
          </button>

          <hr />
        </div>
      ))}
    </div>
  );
}

export default Attempt;