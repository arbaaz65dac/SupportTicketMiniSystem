import { useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../api/axios";

const CreateTicket = () => {
  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");
  const [priority, setPriority] = useState("LOW");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");
    setLoading(true);

    try {
      await api.post("/tickets", {
        title,
        description,
        priority,
      });

      
      navigate("/tickets");
    } catch (err) {
      if (err.response && err.response.data) {
        setError(err.response.data);
      } else {
        setError("Failed to create ticket");
      }
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ maxWidth: "500px", margin: "40px auto" }}>
      <h2>Create Ticket</h2>

      {error && <p style={{ color: "red" }}>{error}</p>}

      <form onSubmit={handleSubmit}>
        <div>
          <label>Title</label>
          <br />
          <input
            type="text"
            value={title}
            required
            minLength={3}
            onChange={(e) => setTitle(e.target.value)}
          />
        </div>

        <div style={{ marginTop: "10px" }}>
          <label>Description</label>
          <br />
          <textarea
            value={description}
            required
            minLength={5}
            rows="4"
            onChange={(e) => setDescription(e.target.value)}
          />
        </div>

        <div style={{ marginTop: "10px" }}>
          <label>Priority</label>
          <br />
          <select
            value={priority}
            onChange={(e) => setPriority(e.target.value)}
          >
            <option value="LOW">LOW</option>
            <option value="MEDIUM">MEDIUM</option>
            <option value="HIGH">HIGH</option>
          </select>
        </div>

        <button type="submit" disabled={loading} style={{ marginTop: "15px" }}>
          {loading ? "Creating..." : "Create Ticket"}
        </button>

        <button
          type="button"
          onClick={() => navigate("/tickets")}
          style={{ marginLeft: "10px" }}
        >
          Cancel
        </button>
      </form>
    </div>
  );
};

export default CreateTicket;
