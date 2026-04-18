
// import React, { useState, useEffect } from "react";
// import "../styles/PlantForm.css";

// const PlantForm = ({ onSubmit, selectedPlant }) => {
//   const [plant, setPlant] = useState({
//     name: "",
//     wateringFrequency: "",
//     lastWateredDate: "",
//   });

//   useEffect(() => {
//     if (selectedPlant) {
//       setPlant({
//         name: selectedPlant.name || "",
//         wateringFrequency: selectedPlant.wateringFrequency || "",
//         lastWateredDate: selectedPlant.lastWateredDate?.split("T")[0] || "",
//         id: selectedPlant.id || null,
//       });
//     } else {
//       setPlant({ name: "", wateringFrequency: "", lastWateredDate: "" });
//     }
//   }, [selectedPlant]);

//   const handleChange = (e) => {
//     setPlant({ ...plant, [e.target.name]: e.target.value });
//   };

//   const handleSubmit = (e) => {
//     e.preventDefault();
//     onSubmit(plant); // ✅ only call once
//     setPlant({ name: "", wateringFrequency: "", lastWateredDate: "" });
//   };

//   return (
//     <form className="plant-form" onSubmit={handleSubmit}>
//       <input
//         type="text"
//         name="name"
//         placeholder="Plant Name"
//         value={plant.name}
//         onChange={handleChange}
//         required
//       />
//       <input
//         type="text"
//         name="wateringFrequency"
//         placeholder="Watering Frequency"
//         value={plant.wateringFrequency}
//         onChange={handleChange}
//         required
//       />
//       <input
//         type="date"
//         name="lastWateredDate"
//         value={plant.lastWateredDate}
//         onChange={handleChange}
//         required
//       />
//       <button type="submit">{selectedPlant ? "Update Plant" : "Add Plant"}</button>
//     </form>
//   );
// };

// export default PlantForm;




import React, { useState, useEffect } from "react";
import "../styles/PlantForm.css";

const PlantForm = ({ onSubmit, selectedPlant }) => {
  const [plant, setPlant] = useState({
    name: "",
    wateringFrequency: "",
    lastWateredDate: "",
  });

  // Prefill form when selectedPlant is passed
  useEffect(() => {
    if (selectedPlant) {
      setPlant({
        name: selectedPlant.name || "",
        wateringFrequency: selectedPlant.wateringFrequency || "",
        lastWateredDate: selectedPlant.lastWateredDate?.split("T")[0] || "",
        id: selectedPlant.id || null,
      });
    } else {
      setPlant({ name: "", wateringFrequency: "", lastWateredDate: "" });
    }
  }, [selectedPlant]);

  const handleChange = (e) => {
    setPlant({ ...plant, [e.target.name]: e.target.value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    onSubmit(plant);
    setPlant({ name: "", wateringFrequency: "", lastWateredDate: "" });
  };

  return (
    <form className="plant-form" onSubmit={handleSubmit}>
      <input
        type="text"
        name="name"
        placeholder="Plant Name"
        value={plant.name}
        onChange={handleChange}
        required
      />
      <input
        type="text"
        name="wateringFrequency"
        placeholder="Watering Frequency"
        value={plant.wateringFrequency}
        onChange={handleChange}
        required
      />
      <input
        type="date"
        name="lastWateredDate"
        aria-label="Last Watered"
        value={plant.lastWateredDate}
        onChange={handleChange}
        required
      />
      <button type="submit">{selectedPlant ? "Update Plant" : "Add Plant"}</button>
    </form>
  );
};

export default PlantForm;



  