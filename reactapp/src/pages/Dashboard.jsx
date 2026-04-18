import React, { useState } from "react";
import PlantForm from "../components/PlantForm";
import PlantList from "../components/PlantList";
import { addPlant, updatePlant, deletePlant } from "../services/api";
import "../styles/Dashboard.css";

const Dashboard = ({ plants = [], loading, onRefresh }) => {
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

  const handleEdit = (plant) => setSelectedPlant(plant);
  const handleDelete = async (id) => {
    try {
      await deletePlant(id);
      onRefresh();
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <div>
      <h1>Dashboard</h1>
      <PlantForm onSubmit={handleSubmit} selectedPlant={selectedPlant} />
      {loading ? <p>Loading plants...</p> : <PlantList plants={plants} onEdit={handleEdit} onDelete={handleDelete} />}
    </div>
  );
};

export default Dashboard;
