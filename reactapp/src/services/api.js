


// import axios from "axios";

// // Use environment variable for flexibility
// const BASE_URL = process.env.REACT_APP_API_URL || "https://8080-eaadfbcbbfbdfdbfcdecfafccfe.premiumproject.examly.io/api/plants";

// // ✅ Get all plants
// export const getPlants = () => {
//   return axios.get(BASE_URL); // Return full axios promise for Jest mocks
// };

// // ✅ Add a plant
// export const addPlant = (plant) => {
//   return axios.post(BASE_URL, plant); // Return full axios promise
// };

// // ✅ Update a plant
// export const updatePlant = (id, plant) => {
//   return axios.put(`${BASE_URL}/${id}`, plant);
// };

// // ✅ Delete a plant
// export const deletePlant = (id) => {
//   return axios.delete(`${BASE_URL}/${id}`);
// };

// // ✅ Get care plan (optional)
// export const getCarePlan = (method) => {
//   return axios.get(`${BASE_URL}/plan`, { params: { method } });
// };

// --------------------------------------------------------------------------------


// import axios from "axios";

// const BASE_URL =
//   process.env.REACT_APP_API_URL ||
//   "https://8080-eaadfbcbbfbdfdbfcdecfafccfe.premiumproject.examly.io/api/plants";

// // Get all plants
// export const getPlants = () => axios.get(BASE_URL);

// // Add a plant
// export const addPlant = (plant) => axios.post(BASE_URL, plant);

// // Update a plant
// export const updatePlant = (id, plant) => axios.put(`${BASE_URL}/${id}`, plant);

// // Delete a plant
// export const deletePlant = (id) => axios.delete(`${BASE_URL}/${id}`);

// // Optional: Get care plan
// export const getCarePlan = (method) => axios.get(`${BASE_URL}/plan`, { params: { method } });
