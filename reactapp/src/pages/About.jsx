import React from "react";
import "../styles/About.css"; // optional css file for styling

const About = () => {
  return (
    <div className="about-container">
      <h1 className="about-title">About Plant Care Scheduler</h1>
      <p className="about-intro">
        Plant Care Scheduler is your smart assistant for keeping your plants
        healthy and thriving. 🌿 Whether you’re a beginner or a seasoned plant
        parent, this app helps you track watering schedules, monitor plant care,
        and stay reminded of important tasks.
      </p>

      <div className="about-features">
        <h2>With our simple interface and intuitive design, you can:</h2>
        <ul>
          <li>🌱 Add, update, and manage your plants with ease.</li>
          <li>💧 Get reminders for watering and plant care.</li>
          <li>📖 Explore plant care tips and recommendations.</li>
          <li>🖼️ Maintain a gallery of your green companions.</li>
        </ul>
      </div>

      <div className="about-mission">
        <h2>Our Mission</h2>
        <p>
          Our mission is to make plant care stress-free and enjoyable 🌸. By
          using Plant Care Scheduler, you’ll never forget to water your plants
          again, and you’ll always know how to take better care of them.
        </p>
      </div>

      <div className="about-why">
        <h2>Why Choose Us?</h2>
        <ul>
          <li>✔️ Easy-to-use design</li>
          <li>✔️ Customizable watering frequency</li>
          <li>✔️ Smart notifications & reminders</li>
          <li>✔️ Plant gallery for your collection</li>
          <li>✔️ Works across devices</li>
        </ul>
      </div>

      <blockquote className="about-quote">
        "Plants give us oxygen for the lungs and for the soul. Let’s give them
        love in return." 🌍💚
      </blockquote>
    </div>
  );
};

export default About;
