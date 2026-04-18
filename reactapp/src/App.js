// import React, { useState, useEffect } from "react";
// import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
// import Header from "./components/Header";
// import Navbar from "./components/Navbar";
// import Footer from "./components/Footer";
// import { getPlants, addPlant, updatePlant, deletePlant } from "./services/api";
// import PlantForm from "./components/PlantForm";
// import PlantList from "./components/PlantList";
// import About from "./pages/About";
// import Contact from "./pages/Contact";
// import Gallery from "./pages/Gallery";
// import Notifications from "./pages/Notifications";
// import PlantDetails from "./pages/PlantDetails";
// import Home from "./pages/Home";

// function App() {
//   const [plants, setPlants] = useState([]);
//   const [selectedPlant, setSelectedPlant] = useState(null);

//   useEffect(() => {
//     fetchPlants();
//   }, []);

//   const fetchPlants = async () => {
//     try {
//       const response = await getPlants();
//       setPlants(response.data);
//     } catch (err) {
//       console.error("Error fetching plants:", err);
//     }
//   };

//   const handleAdd = async (plant) => {
//     try {
//       await addPlant(plant);
//       fetchPlants();
//     } catch (err) {
//       console.error("Error adding plant:", err);
//     }
//   };

//   const handleUpdate = async (plant) => {
//     try {
//       await updatePlant(plant.id, plant);
//       fetchPlants();
//       setSelectedPlant(null);
//     } catch (err) {
//       console.error("Error updating plant:", err);
//     }
//   };

//   const handleDelete = async (id) => {
//     try {
//       await deletePlant(id);
//       fetchPlants();
//     } catch (err) {
//       console.error("Error deleting plant:", err);
//     }
//   };

//  return (
// <Router>
// <Header />
// <Navbar />

// <main className="main-content">
// <Routes>
// {/* Home Page */}
// <Route path="/" element={<Home />} />

// {/* Plants Page */}
// <Route
// path="/plants"
// element={
// <>
// <PlantForm
// onSubmit={selectedPlant ? handleUpdate : handleAdd}
// selectedPlant={selectedPlant}
// />
// <PlantList
// plants={plants}
// onEdit={setSelectedPlant}
// onDelete={handleDelete}
// />
// </>
// }
// />

// {/* Other Pages */}
// <Route path="/about" element={<About />} />
// <Route path="/contact" element={<Contact />} />
// <Route path="/gallery" element={<Gallery />} />
// <Route path="/notifications" element={<Notifications />} />
// <Route path="/plant/:id" element={<PlantDetails />} />
// </Routes>
// </main>

// <Footer />
// </Router>
// );
// }

// export default App;



import React, { useState, useEffect } from "react";
import { Routes, Route } from "react-router-dom";
import Header from "./components/Header";
import Navbar from "./components/Navbar";
import Footer from "./components/Footer";
import { getPlants, addPlant, updatePlant, deletePlant } from "./services/api";
import PlantForm from "./components/PlantForm";
import PlantList from "./components/PlantList";
import About from "./pages/About";
import Contact from "./pages/Contact";
import Gallery from "./pages/Gallery";
import Notifications from "./pages/Notifications";
import PlantDetails from "./pages/PlantDetails";
import Home from "./pages/Home";

const App = () => {
  const [plants, setPlants] = useState([]);
  const [selectedPlant, setSelectedPlant] = useState(null);

  useEffect(() => {
    fetchPlants();
  }, []);

  const fetchPlants = async () => {
    try {
      const response = await getPlants();
      setPlants(response.data);
    } catch (err) {
      console.error(err);
      setPlants([]); // ensure no crash on fetch error
    }
  };

  const handleAdd = async (plant) => {
    try {
      await addPlant(plant);
      fetchPlants();
    } catch (err) {
      console.error(err);
    }
  };

  const handleUpdate = async (plant) => {
    try {
      await updatePlant(plant.id, plant);
      setSelectedPlant(null);
      fetchPlants();
    } catch (err) {
      console.error(err);
    }
  };

  const handleDelete = async (id) => {
    try {
      await deletePlant(id);
      fetchPlants();
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <>
      <Header />
      <h1>Plant Care Scheduler</h1>
      <Navbar />
      <PlantForm onSubmit={selectedPlant ? handleUpdate : handleAdd} selectedPlant={selectedPlant} />
      <PlantList plants={plants || []} onEdit={setSelectedPlant} onDelete={handleDelete} />

      <main className="main-content">
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/about" element={<About />} />
          <Route path="/contact" element={<Contact />} />
          <Route path="/gallery" element={<Gallery />} />
          <Route path="/notifications" element={<Notifications />} />
          <Route path="/plant/:id" element={<PlantDetails />} />
        </Routes>
      </main>
      <Footer />
    </>
  );
};

export default App;
