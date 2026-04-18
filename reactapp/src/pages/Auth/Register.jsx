import React, { useState } from "react";
import { register } from "../services/api";
import "../pages/Auth/Auth.css";

const Register = () => {
  const [form, setForm] = useState({ username: "", password: "" });

  const handleChange = (e) => setForm((p) => ({ ...p, [e.target.name]: e.target.value }));

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await register(form);
      alert("Registered — please login");
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <div>
      <h1>Register</h1>
      <form className="auth-form" onSubmit={handleSubmit}>
        <input name="username" placeholder="Username" value={form.username} onChange={handleChange} />
        <input name="password" placeholder="Password" type="password" value={form.password} onChange={handleChange} />
        <button className="btn primary">Register</button>
      </form>
    </div>
  );
};

export default Register;
