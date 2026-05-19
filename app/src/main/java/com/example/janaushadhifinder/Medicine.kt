package com.example.janaushadhifinder


data class Medicine(
    val brandName: String,
    val genericName: String,
    val brandedPrice: Double,
    val genericPrice: Double
)

    val allMedicines = listOf(
        Medicine("Dolo 650", "Paracetamol 650mg", 30.0, 10.0),
Medicine("Combiflam", "Ibuprofen + Paracetamol", 45.0, 12.0),
Medicine("Pan 40", "Pantoprazole 40mg", 160.0, 25.0),
Medicine("Augmentin 625", "Amoxycillin + Clavulanate", 200.0, 60.0),
Medicine("Azithral 500", "Azithromycin 500mg", 120.0, 35.0),
Medicine("Glycomet 500", "Metformin 500mg", 50.0, 12.0),
Medicine("Telma 40", "Telmisartan 40mg", 95.0, 20.0),
Medicine("Shelcal 500", "Calcium + Vitamin D3", 120.0, 35.0),
Medicine("Allegra 120", "Fexofenadine 120mg", 210.0, 50.0),
Medicine("Omez", "Omeprazole", 60.0, 15.0),
Medicine("Taxim O 200", "Cefixime 200mg", 110.0, 45.0),
Medicine("Galvus Met", "Vildagliptin + Metformin", 250.0, 70.0),
Medicine("Amlokind 5", "Amlodipine 5mg", 30.0, 8.0),
Medicine("Ecosprin 75", "Aspirin 75mg", 10.0, 4.0),
Medicine("Rosuvas 10", "Rosuvastatin 10mg", 180.0, 40.0),
Medicine("Becosules", "Vitamin B-Complex", 50.0, 15.0),
Medicine("Neurobion Forte", "Vitamin B12", 40.0, 12.0),
Medicine("Limcee", "Vitamin C 500mg", 30.0, 10.0),
Medicine("Okacet", "Cetirizine", 40.0, 10.0),
Medicine("Montair LC", "Montelukast + Levocetirizine", 180.0, 45.0),
Medicine("Ascoril LS", "Ambroxol + Levosalbutamol", 110.0, 40.0),
Medicine("Zyrtec", "Cetirizine", 50.0, 12.0),
Medicine("Avil", "Pheniramine Maleate", 25.0, 7.0),
Medicine("Vicks Action 500", "Paracetamol + Caffeine", 40.0, 15.0),
Medicine("Gelusil", "Antacid", 15.0, 6.0)
)