# OnSite Emergency System  

---

## Overview

The **OnSite Emergency System** is a graph-based desktop application designed to solve real-world emergency-related problems using image processing and graph algorithms.

It supports two main functionalities:

-  **Image Similarity Detection** using graph structures  
-  **Emergency Pathfinding** using shortest path algorithms  

Images are converted into graphs where:
- Nodes represent image regions/features  
- Edges represent relationships between regions  

---

##  How to Run the Project

###  Option 1: Running in Eclipse (Development Mode)

1. Open the project in **Eclipse**
2. Locate the `Main` class
3. Run the application:
    Right-click → Run As → Java Application

4. The home screen will launch

>  Final submission will be executed using a `.jar` file in the `dist/` folder.

---

## Home Page Navigation

When the application starts, you will land on the **Home Page**.

You can choose between:

- Similarity Mode  
- Pathfinding Mode  

Navigation back to Home is available using the **breadcrumb (Home button)**.

---

# Similarity Mode (Image Comparison)

## Step 1: Upload Images
- Upload **two images**
- The images will be displayed in the two image panels

---

## Step 2: Generate Graphs
- Click **Generate Graphs**
- Wait for confirmation in the **status bar**

Important:
- Do NOT interact with the system while graphs are being generated

---

## Step 3: View Graphs (Optional)
- You may view the generated graph structures
- Helps visualise image-to-graph conversion

---

## Step 4: Analyse Similarity
- Click **Analyse Similarity**
- The system calculates similarity using graph-based comparison
- Result is displayed as a **percentage in the status bar**

---

## Step 5: Reset Workspace
- Click **Reset Workspace**
- Clears images, graphs, and results
- Prepares system for a new comparison

---

## Step 6: Return Home
- Click **Home (breadcrumb navigation)**

---

# Pathfinding Mode (Emergency Routing)

## Step 1: Upload Image
- Upload a **single map image**

---

## Step 2: Generate Graph
- Click **Generate Graph**
- Image is converted into a graph representation

---

## Step 3: View Graph (Optional)
- You may visualise the graph structure of the image

---

## Step 4: Select Start Point
- Click the **Start button**
- Click a location on the image to set the starting node

---

## Step 5: Select End Point
- Click the **End button**
- Click a destination point on the image

---

## Step 6: Find Shortest Path
- Click **Find Path**
- The system computes the shortest route using graph algorithms

### Output:
- ✔ Path is drawn on the image if a valid route exists  
- ❌ Status message displayed if no path exists  

---

## Step 7: Reset Workspace
- Clears current image, graph, and selections
- Allows new pathfinding session

---

## Step 8: Return Home
- Click **Home (breadcrumb navigation)**

---

# System Features Summary

## Graph-Based Processing
- Images are transformed into graph structures
- Nodes represent image regions/features
- Edges represent relationships between nodes

---

## Image Similarity Detection
- Compares two image graphs
- Produces a **similarity percentage**
- Uses structural graph comparison techniques

---

## Pathfinding System
- Implements shortest path algorithms (Dijkstra/A*)
- Finds optimal routes between selected points
- Designed for emergency navigation scenarios

---

# Important Usage Notes

- Do not interact while graphs are being generated
- Ensure valid images are uploaded before processing
- Always reset workspace before starting a new task
- System must be run from the correct entry point

---

# Learning Outcomes Demonstrated

This project demonstrates:

- Graph Abstract Data Type (ADT) implementation  
- Graph traversal and shortest path algorithms  
- Image-to-graph transformation  
- Similarity detection using graph structures  
- Real-world emergency system modelling  
- GUI-based desktop application development  

---