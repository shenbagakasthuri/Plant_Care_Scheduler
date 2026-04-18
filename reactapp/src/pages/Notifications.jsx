import React from "react";

const Notifications = ({ plants = [] }) => {
  // simple notifications: list plants with lastWateredDate missing or old
  return (
    <div>
      <h1>Notifications</h1>
      {plants.length === 0 ? (
        <p>No notifications</p>
      ) : (
        <ul>
          {plants.map((p) => (
            <li key={p.id}>{p.name} — last watered: {p.lastWateredDate || "unknown"}</li>
          ))}
        </ul>
      )}
    </div>
  );
};

export default Notifications;
