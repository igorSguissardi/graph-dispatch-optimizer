import streamlit as st
import folium
import requests
from streamlit_folium import st_folium

url = 'http://localhost:8080'
response = requests.get(url + '/hungarian-algorithm')
allocations = response.json();

# center on Liberty Bell, add marker
m = folium.Map(location=[-23.571257, -46.637728], zoom_start=12)
for alloc in allocations:

  alloc["workerLocation"]["latitude"] = float(alloc["workerLocation"]["latitude"]) / 10**6
  alloc["workerLocation"]["longitude"] = float(alloc["workerLocation"]["longitude"]) / 10**6
  alloc["noteLocation"]["latitude"] = float(alloc["noteLocation"]["latitude"]) / 10**6
  alloc["noteLocation"]["longitude"] = float(alloc["noteLocation"]["longitude"]) / 10**6

  folium.Marker(
    [alloc["workerLocation"]["latitude"], alloc["workerLocation"]["longitude"]],
  ).add_to(m) 

  folium.Marker(
    [alloc["noteLocation"]["latitude"], alloc["noteLocation"]["longitude"]]
  ).add_to(m) 

# call to render Folium map in Streamlit
st_data = st_folium(m, width=725)
