import { useEffect, useState } from "react";
import API from "../services/api";

function MockTest() {
  const [questions, setQuestions] = useState([]);
  const [answers, setAnswers] = useState({});
  const [score, setScore] = useState(null);

  useEffect(() => {
    const fetchQuestions = async () => {
      const res = await API.get("/questions");
      setQuestions(res.data);
    };

    fetchQuestions();
  }, []);

  const handleAnswer = (qId, value) => {
    setAnswers({ ...answers, [qId]: value });
  };

  const handleSubmit = async () => {
    const userId = localStorage.getItem("userId");

    const res = await API.post("/mock-test/submit", {
      userId,
      answers,
    });

    setScore(res.data.score);
  };

  return (
    <div style={{ padding: "50px" }}>
      <h2>Mock Test</h2>

      {questions.map((q, index) => (
        <div key={q.id}>
          <p><b>Question {index + 1}:</b> {q.title}</p>

          <button
            disabled={answers[q.id] !== undefined}
            onClick={() => handleAnswer(q.id, true)}
          >
            Correct
          </button>

          <button
            disabled={answers[q.id] !== undefined}
            onClick={() => handleAnswer(q.id, false)}
          >
            Wrong
          </button>

          <hr />
        </div>
      ))}

      <button onClick={handleSubmit}>Submit Test</button>

      {score !== null && <h3>Your Score: {score}</h3>}
    </div>
  );
}

export default MockTest;