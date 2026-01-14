import { useContext } from "react";
import { useNavigate } from "react-router-dom";
import { AuthContext } from "../auth/AuthContext";

const Navbar = () => {
  const { logout } = useContext(AuthContext);
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate("/login");
  };

  return (
    <div
      style={{
        padding: "10px 20px",
        backgroundColor: "#f2f2f2",
        display: "flex",
        justifyContent: "space-between",
        alignItems: "center",
      }}
    >
      <h3 style={{ cursor: "pointer" }} onClick={() => navigate("/tickets")}>
        Support Ticket System
      </h3>

      <div>
        <button onClick={() => navigate("/tickets")}>Tickets</button>
        <button
          onClick={() => navigate("/create-ticket")}
          style={{ marginLeft: "10px" }}
        >
          Create Ticket
        </button>
        <button
          onClick={handleLogout}
          style={{ marginLeft: "10px" }}
        >
          Logout
        </button>
      </div>
    </div>
  );
};

export default Navbar;
