// import React from "react";
// import "../styles/PlantCard.css";

// const PlantCard = ({ plant, onEdit, onDelete }) => {
//   return (
//     <article className="plant-card" role="article">
//       <div className="plant-card-left">
//         <h3>{plant.name}</h3>
//         <p className="muted">{plant.wateringFrequency}</p>
//         <p className="muted">Last watered: {plant.lastWateredDate || "—"}</p>
//       </div>
//       <div className="plant-card-actions">
//         <button onClick={() => onEdit(plant)} aria-label="Edit">Edit</button>
//         <button onClick={() => onDelete(plant.id)} aria-label="Delete" className="danger">Delete</button>
//       </div>
//     </article>
//   );
// };

// export default PlantCard;



import React from "react";
import "../styles/PlantCard.css";

const PlantCard = ({ plant, onEdit, onDelete }) => (
  <div className="plant-card">
    <h3>{plant.name}</h3>
    <p>Watering: {plant.wateringFrequency}</p>
    <p>Last Watered: {plant.lastWateredDate?.split("T")[0]}</p>
    <div className="plant-card-buttons">
      <button onClick={() => onEdit(plant)}>Edit</button>
      <button onClick={() => onDelete(plant.id)}>Delete</button>
    </div>
  </div>
);

export default PlantCard;
