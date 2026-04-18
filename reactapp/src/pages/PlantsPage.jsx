import React, { useState } from "react";
import PlantForm from "../components/PlantForm";
import PlantList from "../components/PlantList";
import { addPlant, updatePlant, deletePlant } from "../services/api";

const PlantsPage = ({ plants = [], onRefresh }) => {
  const [selectedPlant, setSelectedPlant] = useState(null);

  const handleSubmit = async (plant) => {
    try {
      if (selectedPlant) {
        await updatePlant(selectedPlant.id, plant);
        setSelectedPlant(null);
      } else {
        await addPlant(plant);
      }
      onRefresh();
    } catch (err) {
      console.error(err);
    }
  };

  const handleEdit = (p) => setSelectedPlant(p);
  const handleDelete = async (id) => {
    await deletePlant(id);
    onRefresh();
  };

  return (
    <div>
      <h1>Plants</h1>
      <PlantForm onSubmit={handleSubmit} selectedPlant={selectedPlant} />
      <PlantList plants={plants} onEdit={handleEdit} onDelete={handleDelete} />
    </div>
  );
};

export default PlantsPage;
