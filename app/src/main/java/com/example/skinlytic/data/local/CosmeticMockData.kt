package com.example.skinlytic.data.local

import java.util.Calendar

object CosmeticMockData {

    private fun dateMillis(year: Int, monthZeroBased: Int, day: Int): Long {
        return Calendar.getInstance().apply {
            set(year, monthZeroBased, day, 8, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }

    fun sampleCosmetics(): List<CosmeticEntity> = listOf(
        // --- RUTINA DIURNA (5 cosméticos) ---
        CosmeticEntity(
            name = "Gel limpiador suave",
            openingDate = dateMillis(2026, Calendar.OCTOBER, 10),
            paoMonths = 12,
            step = 1,
            stepName = "Limpieza",
            composition = "Aqua, Glycerin, Coco-Glucoside, Panthenol",
            isDaytime = true
        ),
        CosmeticEntity(
            name = "Sérum vitamina C",
            openingDate = dateMillis(2026, Calendar.AUGUST, 15),
            paoMonths = 6,
            step = 2,
            stepName = "Tratamiento",
            composition = "Aqua, Ascorbic Acid, Ferulic Acid, Tocopherol",
            isDaytime = true
        ),
        CosmeticEntity(
            name = "Bruma hidratante calmante",
            openingDate = dateMillis(2026, Calendar.FEBRUARY, 1),
            paoMonths = 6,
            step = 2,
            stepName = "Preparación",
            composition = "Aqua, Aloe Barbadensis Leaf Juice, Betaine, Allantoin",
            isDaytime = true
        ),
        CosmeticEntity(
            name = "Crema hidratante ligera",
            openingDate = dateMillis(2026, Calendar.SEPTEMBER, 20),
            paoMonths = 12,
            step = 3,
            stepName = "Hidratación",
            composition = "Aqua, Squalane, Ceramide NP, Hyaluronic Acid",
            isDaytime = true
        ),
        CosmeticEntity(
            name = "Protector solar SPF 50",
            openingDate = dateMillis(2026, Calendar.NOVEMBER, 1),
            paoMonths = 12,
            step = 4,
            stepName = "Protección",
            composition = "Aqua, Homosalate, Ethylhexyl Salicylate, Zinc Oxide",
            isDaytime = true
        ),

        // --- RUTINA NOCTURNA (5 cosméticos) ---
        CosmeticEntity(
            name = "Bálsamo desmaquillante",
            openingDate = dateMillis(2026, Calendar.OCTOBER, 5),
            paoMonths = 12,
            step = 1,
            stepName = "Doble limpieza",
            composition = "Ethylhexyl Palmitate, Caprylic/Capric Triglyceride, Chamomilla",
            isDaytime = false
        ),
        CosmeticEntity(
            name = "Limpiador amino suave",
            openingDate = dateMillis(2026, Calendar.SEPTEMBER, 12),
            paoMonths = 12,
            step = 1,
            stepName = "Limpieza",
            composition = "Aqua, Sodium Cocoyl Glycinate, Glycerin, Niacinamide",
            isDaytime = false
        ),
        CosmeticEntity(
            name = "Esencia reparadora",
            openingDate = dateMillis(2026, Calendar.JULY, 20),
            paoMonths = 12,
            step = 2,
            stepName = "Preparación",
            composition = "Aqua, Centella Asiatica Extract, Panthenol, Madecassoside",
            isDaytime = false
        ),
        CosmeticEntity(
            name = "Sérum de retinol",
            openingDate = dateMillis(2026, Calendar.APRIL, 10),
            paoMonths = 6,
            step = 3,
            stepName = "Renovación",
            composition = "Squalane, Retinol, Bisabolol, Tocopheryl Acetate",
            isDaytime = false
        ),
        CosmeticEntity(
            name = "Crema de noche nutritiva",
            openingDate = dateMillis(2026, Calendar.OCTOBER, 25),
            paoMonths = 12,
            step = 4,
            stepName = "Sellado",
            composition = "Aqua, Butyrospermum Parkii Butter, Ceramide AP, Cholesterol",
            isDaytime = false
        )
    )
}