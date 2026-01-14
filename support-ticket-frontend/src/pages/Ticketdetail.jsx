import { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import api from "../api/axios";

const TicketDetail = () => {
  const { id } = useParams();
  const navigate = useNavigate();

  const [ticket, setTicket] = useState(null);
  const [status, setStatus] = useState("");
  const [priority, setPriority] = useState("");
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    fetchTicket();
  }, []);

  const fetchTicket = async () => {
    try {
      const response = await api.get(`/tickets/${id}`);
      setTicket(response.data);
      setStatus(response.data.status);
      setPriority(response.data.priority);
    } catch (err) {
      if (err.response && err.response.data) {
        setError(err.response.data);
      } else {
        setError("Failed to load ticket");
      }
    } finally {
      setLoading(false);
    }
  };

  const handleUpdate = async () => {
    try {
      await api.patch(`/tickets/${id}`, {
        status,
        priority,
      });
      alert("Ticket updated successfully");
      fetchTicket();
    } catch (err) {
      alert(err.response?.data || "Update failed");
    }
  };

  const handleDelete = async () => {
    const confirmDelete = window.confirm(
      "Are you sure you want to delete this ticket?"
    );

    if (!confirmDelete) return;

    try {
      await api.delete(`/tickets/${id}`);
      alert("Ticket deleted successfully");
      navigate("/tickets");
    } catch (err) {
      alert(err.response?.data || "Delete failed");
    }
  };

  if (loading) {
    return <p style={{ textAlign: "center" }}>Loading ticket...</p>;
  }

  if (error) {
    return <p style={{ color: "red", textAlign: "center" }}>{error}</p>;
  }

  return (
    <div style={{ maxWidth: "600px", margin: "40px auto" }}>
      <h2>Ticket Detail</h2>

      <p><b>ID:</b> {ticket.id}</p>
      <p><b>Title:</b> {ticket.title}</p>
      <p><b>Description:</b> {ticket.description}</p>
      <p><b>Status:</b> {ticket.status}</p>
      <p><b>Priority:</b> {ticket.priority}</p>

      <hr />

      <h3>Update Ticket (Admin only)</h3>

      <div>
        <label>Status</label>
        <br />
        <select
          value={status}
          onChange={(e) => setStatus(e.target.value)}
        >
          <option value="OPEN">OPEN</option>
          <option value="IN_PROGRESS">IN_PROGRESS</option>
          <option value="CLOSED">CLOSED</option>
        </select>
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

      <button onClick={handleUpdate} style={{ marginTop: "15px" }}>
        Update Ticket
      </button>

      <hr />

      <button
        onClick={handleDelete}
        style={{ marginTop: "10px", color: "red" }}
      >
        Delete Ticket
      </button>

      <br />
      <br />

      <button onClick={() => navigate("/tickets")}>
        Back to Tickets
      </button>
    </div>
  );
};

export default TicketDetail;
