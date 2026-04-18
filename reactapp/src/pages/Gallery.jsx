// src/pages/Gallery.jsx
import React, { useState, useEffect } from "react";
import "../styles/Gallery.css";

const Gallery = () => {
  const [images, setImages] = useState([]);

  useEffect(() => {
    // Dummy gallery
    setImages([
      "https://via.placeholder.com/200x150?text=Rose",
      "https://via.placeholder.com/200x150?text=Tulip",
      "https://via.placeholder.com/200x150?text=Sunflower"
    ]);
  }, []);

  return (
    <div className="gallery-page">
      <h2>Plant Gallery</h2>
      <div className="gallery-grid">
        {images.map((img, idx) => (
          <img key={idx} src={img} alt={`Plant ${idx}`} />
        ))}
      </div>
    </div>
  );
};

export default Gallery;
