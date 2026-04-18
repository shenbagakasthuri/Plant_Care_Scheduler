// src/pages/PlantDetails.jsx
import React from "react";
import "../styles/PlantDetails.css";

const PlantDetails = ({ plant }) => {
  if (!plant) return <p>No plant selected.</p>;

  return (
    <div className="plant-details">
      <h2>{plant.name}</h2>
      <p><strong>Watering Frequency:</strong> {plant.wateringFrequency}</p>
      <p><strong>Last Watered:</strong> {plant.lastWateredDate}</p>
      <p><strong>Notes:</strong> {plant.notes || "No notes available."}</p>
    </div>
  );
};

export default PlantDetails;
