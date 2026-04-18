import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { login } from "../../api";
import "../pages/Auth/Auth.css";

const Login = ({ onAuthSuccess }) => {
  const [creds, setCreds] = useState({ username: "", password: "" });
  const navigate = useNavigate();

  const handleChange = (e) => setCreds((p) => ({ ...p, [e.target.name]: e.target.value }));

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await login(creds);
      if (onAuthSuccess) onAuthSuccess();
      navigate("/dashboard");
    } catch (err) {
      console.error("Login failed", err);
    }
  };

  return (
    <div>
      <h1>Login</h1>
      <form className="auth-form" onSubmit={handleSubmit}>
        <input name="username" placeholder="Username" value={creds.username} onChange={handleChange} />
        <input name="password" placeholder="Password" type="password" value={creds.password} onChange={handleChange} />
        <button className="btn primary">Login</button>
      </form>
    </div>
  );
};

export default Login;
