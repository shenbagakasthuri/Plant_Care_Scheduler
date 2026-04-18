// import React from "react";
// import PlantCard from "./PlantCard";
// import "../styles/PlantList.css";

// const PlantList = ({ plants, onEdit, onDelete }) => {
//   if (!plants || plants.length === 0) {
//     return <p>No plants available</p>;
//   }

//   return (
//     <div className="plant-list">
//       {plants.map((plant) => (
//         <PlantCard
//           key={plant.id}
//           plant={plant}
//           onEdit={onEdit}
//           onDelete={onDelete}
//         />
//       ))}
//     </div>
//   );
// };

// export default PlantList;



import React from "react";
import PlantCard from "./PlantCard";
import "../styles/PlantList.css";

const PlantList = ({ plants, onEdit, onDelete }) => {
  if (!plants || plants.length === 0) return <p>No plants added yet.</p>;

  return (
    <div className="plant-list">
      {plants.map((plant) => (
        <PlantCard key={plant.id} plant={plant} onEdit={onEdit} onDelete={onDelete} />
      ))}
    </div>
  );
};

export default PlantList;
