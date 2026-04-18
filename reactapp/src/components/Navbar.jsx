import React, { useState } from "react";
import { Link } from "react-router-dom";
import "../styles/Navbar.css";

const Navbar = () => {
  const [open, setOpen] = useState(false);
  return (
    <header className="nav">
      <div className="nav-left">
        <button className="nav-menu" onClick={() => setOpen(!open)} aria-label="menu">☰</button>
        <Link to="/dashboard" className="nav-brand">🌱 Plant Care Scheduler</Link>
      </div>

      <nav className={`nav-links ${open ? "open" : ""}`}>
        <Link to="/dashboard">Dashboard</Link>
        <Link to="/plants">Plants</Link>
        <Link to="/notifications">Notifications</Link>
        <Link to="/about">About</Link>
        <Link to="/contact">Contact</Link>
        <Link to="/login" className="btn small">Login</Link>
      </nav>
    </header>
  );
};

export default Navbar;
