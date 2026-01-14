import { Routes, Route, Navigate } from "react-router-dom";

import Login from "./pages/Login";
import Register from "./pages/Register";
import TicketList from "./pages/TicketList";
import CreateTicket from "./pages/CreateTicket";
import TicketDetail from "./pages/Ticketdetail";

import ProtectedRoute from "./routes/ProtectedRoute";
import Navbar from "./components/Navbar";

function App() {
  return (
    <Routes>
      {/* Default route */}
      <Route path="/" element={<Navigate to="/login" />} />

      {/* Public Routes */}
      <Route path="/login" element={<Login />} />
      <Route path="/register" element={<Register />} />

      {/* Protected Routes */}
      <Route
        path="/tickets"
        element={
          <ProtectedRoute>
            <Navbar />
            <TicketList />
          </ProtectedRoute>
        }
      />

      <Route
        path="/tickets/:id"
        element={
          <ProtectedRoute>
            <Navbar />
            <TicketDetail />
          </ProtectedRoute>
        }
      />

      <Route
        path="/create-ticket"
        element={
          <ProtectedRoute>
            <Navbar />
            <CreateTicket />
          </ProtectedRoute>
        }
      />
    </Routes>
  );
}

export default App;
