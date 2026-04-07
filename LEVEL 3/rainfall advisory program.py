def rainfall_advisory(rainfall, temp):
    if rainfall < 200:
     return "Irrigation Required"
    elif rainfall >= 200 and temp > 30:
     return "Monitor Soil"
    else:
     return "Normal Conditions"
    
print(f"Machakos Report: {rainfall_advisory(150, 32)}")