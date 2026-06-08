package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

data class VoltenSlide(
    val id: Int,
    val title: String,
    val subtitle: String,
    val description: String,
    val laotianTranslation: String = "",
    val bullets: List<String> = emptyList(),
    val category: String, // "Overview", "Laos", "Products", "Business", "Rewards"
)

data class VoltenProduct(
    val id: String,
    val name: String,
    val codeName: String,
    val category: String, // "Coffee & Milk", "Supplements"
    val subtitle: String,
    val description: String,
    val ingredients: List<String>,
    val benefits: List<String>,
    val usage: String,
    val matchingNeeds: List<String>, // e.g. "Diabetes", "Joint Pain"
    val highlights: Map<String, String> // e.g. "Ratio" to "10:1"
)

data class VoltenReward(
    val rpRequired: Int,
    val label: String,
    val valueLak: String,
    val category: String, // "Goods & Travel", "Cash", "Car & House"
)

object VoltenData {
    val slides = listOf(
        VoltenSlide(
            id = 1,
            title = "Malaysia to Asia",
            subtitle = "Transforming Lives Globally",
            description = "Welcome to Volten International, a global network pioneering natural black ginger wellness solutions.",
            laotianTranslation = "ການປ່ຽນແປງຊີວິດທົ່ວໂລກ - ຍິນດີຕ້ອນຮັບສູ່ ໂວເຕັມ ອິນເຕີເນຊັນແນລ",
            bullets = listOf(
                "Founded in 2018",
                "Expanding across 10+ Asian countries",
                "Leading the market in high-tech black ginger extracts",
                "Operated by Volten Expert Network (14/03/2026)"
            ),
            category = "Overview"
        ),
        VoltenSlide(
            id = 2,
            title = "Executive Leadership",
            subtitle = "Visionary Leadership Behind the Brand",
            description = "Volten's massive expansion is spearheaded by prominent award-winning industry leaders.",
            laotianTranslation = "ຜູ້ກໍ່ຕັ້ງ ແລະ ວິໄສທັດຂອງ Datuk Ismail Che Ani",
            bullets = listOf(
                "Datuk Ismail Che Ani (Founder & President)",
                "Madam Nor Zahira (Co-Founder & Vice President)",
                "Winner of SMEs Best Brands 2021",
                "e-Branding & Brand Leadership Awards 2021"
            ),
            category = "Overview"
        ),
        VoltenSlide(
            id = 3,
            title = "Outstanding Global Scale",
            subtitle = "Rapid Milestones Since 2018",
            description = "Volten is not just a direct sales business; it owns its manufacturing and global distribution pipeline.",
            laotianTranslation = "ສ້າງຕັ້ງຂຶ້ນໃນ ປີ 2018 - ມີ 10 ປະເທດ ແລະ ຕາງໜ້າ 250,000 ຄົນ",
            bullets = listOf(
                "Operating in 10 countries with 10 Headquarters and 13 Branches",
                "3 Dedicated Production Factories with 100% ownership",
                "3 Large Central Storage Warehouses",
                "176 Dedicated corporate support staff",
                "Over 250,000 Registered Distributors globally",
                "Leading market pioneer in 'Black Ginger' technology"
            ),
            category = "Overview"
        ),
        VoltenSlide(
            id = 4,
            title = "Volten Laos Presence",
            subtitle = "Bridging Wellness to the Heart of Laos",
            description = "Registered and officially certified, Volten Laos brings local support with offices close to you.",
            laotianTranslation = "ສຳນັກງານໃຫຍ່ ແລະ ສາຂາ ໃນ ປະເທດລາວ",
            bullets = listOf(
                "Official Entity: VOLTEN INTERNATIONAL LAOS SOLE CO. LTD",
                "Primary HQ: Bd Khamphengmeung, Don Koi Village, Si Sattanak District, Vientiane",
                "Key Regional Centers: Vientiane Capital (ນະຄອນຫຼວງວຽງຈັນ), Pakse (ນະຄອນປາກເຊ), Savannakhet (ນະຄອນໄກສອນ ພົມວິຫານ)",
                "Fully certified by the Ministry of Health and Trade in Lao PDR"
            ),
            category = "Laos"
        ),
        VoltenSlide(
            id = 5,
            title = "Business Certificates & Legal",
            subtitle = "100% Legitimate and Fully Approved",
            description = "Peace of mind. Every product has strict registration documents complying with the laws of Lao PDR.",
            laotianTranslation = "ເອກະສານຢັ້ງຢືນການດຳເນີນທຸລະກິດ ໃນ ສປປ ລາວ",
            bullets = listOf(
                "Enterprise License No: 1722/ຈທວ, issued 25 October 2023",
                "Operating License No: 156/ພອຄ.ນວ.ຄພນ, issued 17 August 2022",
                "Authorized registered capital of 20,000,000,000 LAK",
                "FDA Registered & Premium Health food certifications"
            ),
            category = "Laos"
        ),
        VoltenSlide(
            id = 6,
            title = "The Black Ginger Breakthrough",
            subtitle = "Kaempferia Parviflora 10:1 Extraction",
            description = "The secret lies in premium biotechnology. We don't just compress raw root powder; we extract the active bioactives.",
            laotianTranslation = "ນະວັດຕະກໍາ VR4: ວິທະຍາສາດ ແລະ ສະໝຸນໄພທ້ອງຖິ່ນ",
            bullets = listOf(
                "100% pure premium raw black ginger from dedicated farms",
                "Super Extraction Biotechnology at 10:1 concentration ratio",
                "Contains highly concentrated Bioflavonoids and Methoxyflavones",
                "Supports active Nitric Oxide formulation to improve Vasodilation (blood flow)",
                "Boosts cellular metabolism with enhanced Mitochondrial Energy (ATP)",
                "Scientific references: JMA Thailand, Herba Polonica, Scopus indexed journals"
            ),
            category = "Products"
        ),
        VoltenSlide(
            id = 7,
            title = "The Perfect Business Model",
            subtitle = "E-Commerce + Network Marketing",
            description = "Welcome to Net Commerce. The fusion of global electronic commerce dropshipping and personal networking.",
            laotianTranslation = "ລະບົບ Net Commerce ທີ່ລວມອອນລາຍ ແລະ ເຄືອຂ່າຍເຂົ້າກັນ",
            bullets = listOf(
                "No need to carry heavy stock (100% Dropshipping Support)",
                "Digital Platform (V-O2 System) gives you a 24-hour virtual office",
                "One Code, One World: single registration unlocks all 10 countries",
                "Simple & Scalable: starts with personal usage, share results, earn daily payouts"
            ),
            category = "Business"
        ),
        VoltenSlide(
            id = 8,
            title = "Hybrid Compensation & No-Debt Plan",
            subtitle = "CV Cash + RP Lifestyle Rewards",
            description = "A plan engineered to prevent debt. Most companies push you into luxury car loans that can bankrupt you if sales dip. Volten rewards you with 100% fully paid assets.",
            laotianTranslation = "ແຜນລາຍໄດ້ CV ແລະ ລາງວັນ RP ທີ່ບໍ່ຕ້ອງເປັນໜີ້",
            bullets = listOf(
                "Commission Value (CV) converts directly to bank deposited Cash Payouts",
                "Redemption Points (RP) are accumulated FREE on top of your CV, never deducted",
                "RP is accumulated over time with NO auto-flushing or time-caps",
                "Exchange points directly for fully paid Smart Phones, Laptops, Gold and Luxury Houses"
            ),
            category = "Business"
        )
    )

    val products = listOf(
        VoltenProduct(
            id = "vr4",
            name = "VOLTEN VR4 CAPSULE",
            codeName = "VR4 Capsule",
            category = "Supplements",
            subtitle = "Our flagship 100% Black Ginger Extract",
            description = "The absolute core of our lineup. Standardized medicinal grade extract of Kaempferia Parviflora engineered to restore cellular wellness.",
            ingredients = listOf(
                "100% Premium Black Ginger (Kaempferia Parviflora) Extract",
                "Concentrated Methoxyflavones (5,7-dimethoxyflavone: 2.26%)",
                "Naturally occurring Bioflavonoids"
            ),
            benefits = listOf(
                "Improves systemic blood circulation via Nitric Oxide vasodilation",
                "Enhances glucose metabolism & insulin sensitivity (highly effective for Diabetes / NCDs)",
                "Boosts physical energy, endurance and reduces fatigue (cellular ATP production)",
                "Powerful anti-inflammatory properties helping relieve persistent Joint Pain and arthritis"
            ),
            usage = "Take 1-2 capsules daily before breakfast or on an empty stomach.",
            matchingNeeds = listOf("Diabetes Control", "Joint Pain & Arthritis", "High Blood Pressure", "Low Energy / High Fatigue", "Metabolic Improvement"),
            highlights = mapOf(
                "Concentration Ratio" to "10:1",
                "Active Methoxyflavone" to "2.26% (Standard is 1.0%)",
                "Certificates" to "Group 2 Special Supplement"
            )
        ),
        VoltenProduct(
            id = "vcafe_coffee",
            name = "VCAFE PREMIUM BRAZILIAN ARABICA COFFEE",
            codeName = "Vcafe Coffee",
            category = "Coffee & Milk",
            subtitle = "Gourmet Coffee with a Healthy Punch",
            description = "Premium imported Brazilian Arabica bean selection enriched with Black Ginger extract and Mangosteen peel active elements. Smooth, rich, and containing absolutely NO sucrose sugar.",
            ingredients = listOf(
                "Gourmet Brazilian Arabica Coffee Beans",
                "Black Ginger (Kaempferia Parviflora) Extract",
                "Mangosteen Skin Extract (rich in Xanthones)",
                "Sweet Nano Technology (healthy natural sweetening compound)"
            ),
            benefits = listOf(
                "Aromatic boost that keeps you awake without jitters/palpitations",
                "Aids digestion and healthy bowel movements",
                "Contains powerful antioxidants from mangosteen peel",
                "Zero added white sugar, perfect for health-conscious and diabetic individuals"
            ),
            usage = "Mix 1 sachet with 140ml hot water. Stir well and consume after meals.",
            matchingNeeds = listOf("Weight Management", "Anti-oxidants", "Diabetic Friendly", "Healthy Morning Kickstart"),
            highlights = mapOf(
                "Sachet Count" to "20 sachets x 20g",
                "Sweetener" to "Nano Sweetener Technology",
                "Origin" to "Brazil Arabica Quality"
            )
        ),
        VoltenProduct(
            id = "vcafe_tea",
            name = "VCAFE PREMIUM BLACK TEA",
            codeName = "Vcafe Black Tea",
            category = "Coffee & Milk",
            subtitle = "Soothing Health-infused Black Tea",
            description = "For the non-coffee drinkers. Exquisite black tea leaves paired with our signature black ginger extract and protective mangosteen peel extract for perfect digestion and vitality.",
            ingredients = listOf(
                "Premium Selected Black Tea Leaves",
                "Black Ginger Extract",
                "Mangosteen Skin Extract",
                "Nano-sweetening technology"
            ),
            benefits = listOf(
                "Calms the gut and assists with bloating or digestive symptoms",
                "High antioxidant profile promoting healthy skin and cell recovery",
                "Refreshes system with continuous gentle energy dispersion"
            ),
            usage = "Mix 1 sachet into 140ml hot water. Perfect as a mid-afternoon healthy snack.",
            matchingNeeds = listOf("Digestive Comfort", "Gentle Energy Boost", "High Antioxidants", "Sugar-Free Lifestyle"),
            highlights = mapOf(
                "Format" to "Premium Sachet Tea",
                "Alternative" to "100% Coffee Alternative"
            )
        ),
        VoltenProduct(
            id = "v20",
            name = "V20 INDIVIDUAL LIQUID FORMULA",
            codeName = "V20 Liquid",
            category = "Supplements",
            subtitle = "Engineered Exclusively for Women",
            description = "An exquisite tonic designed to assist elegant, busy women with direct hormone balancing, skin radiant recovery, and systemic energy.",
            ingredients = listOf(
                "High concentrative Black Ginger extract",
                "Genuine Bird's Nest Essence",
                "Meticulous Arabic Herbs selection",
                "Pomegranate Extract (rich in Ellagic Acid)",
                "Aromatic Wild Forest Honey"
            ),
            benefits = listOf(
                "Balances female endocrine system & hormone levels",
                "Radically reduces painful menstrual cramps (period pain)",
                "Regulates hormonal moods and increases vigor",
                "Enhances collagen integrity for glowing skin and anti-aging"
            ),
            usage = "Drink 1-2 pouches daily. Best consumed before breakfast or right before sleep.",
            matchingNeeds = listOf("Hormone Balancing", "Menstrual Pain Relief", "Radiant Skin & Anti-aging", "Post-pregnancy Recovery"),
            highlights = mapOf(
                "Format" to "15 pouches x 18ml Liquid",
                "Key Benefit" to "No-boil ready-to-consume"
            )
        ),
        VoltenProduct(
            id = "vtameen",
            name = "VTAMEEN NEW ZEALAND SNOW LOTUS MILK",
            codeName = "Vtameen Milk",
            category = "Coffee & Milk",
            subtitle = "Highest Quality Dairy Nutrient Base",
            description = "The ultimate family health shake. Pure imported dairy goodness from New Zealand enriched with black ginger, rare snowy mountain lotus, and black seed elements.",
            ingredients = listOf(
                "Premium New Zealand Grass-fed Dairy Milk",
                "Black Ginger Extract",
                "Snow Lotus (Tianshan) Extract",
                "Black Seed (Habbatus Sauda) / Black Cumin seed",
                "Prebiotic Inulin dietary fiber",
                "Premium Bird's Nest details"
            ),
            benefits = listOf(
                "Strengthens skeletal bone density and joint mobility",
                "Nurtures intestinal gut health with prebiotic fiber",
                "Dramatically boosts bodily immunity to defend against seasonal colds",
                "Satiates hunger and provides fully complete high-protein nutrition"
            ),
            usage = "Mix 1 sachet in 140ml hot water. Excellent replacement for breakfast or dynamic snack. Can mix with Vcafe coffee!",
            matchingNeeds = listOf("Bone & Joint Strength", "Digestive Health", "Child & Elder Immunity", "High Protein Supplement"),
            highlights = mapOf(
                "Origin" to "100% New Zealand Grass-Fed",
                "Sachet Count" to "15 sachets x 20g"
            )
        )
    )

    val rewards = listOf(
        VoltenReward(15, "Smart Phone (9,000,000 LAK)", "9,000,000 LAK", "Goods & Travel"),
        VoltenReward(25, "Premium Laptop (15,000,000 LAK)", "15,000,000 LAK", "Goods & Travel"),
        VoltenReward(50, "Gold Bar / Designer Handbag", "30,000,000 LAK", "Goods & Travel"),
        VoltenReward(70, "Umrah Pilgrimage / Luxury Trip", "42,000,000 LAK", "Goods & Travel"),
        VoltenReward(100, "Cash Payout LAK 60M", "60,000,000 LAK", "Cash"),
        VoltenReward(350, "Car / Big Bike (No Debt)", "210,000,000 LAK", "Car & House"),
        VoltenReward(750, "Upgrade Sedan Car (No Debt)", "450,000,000 LAK", "Car & House"),
        VoltenReward(1000, "Mega Cash Payout LAK 600M", "600,000,000 LAK", "Cash"),
        VoltenReward(1500, "Executive Luxury Sedan", "900,000,000 LAK", "Car & House"),
        VoltenReward(3000, "Premium Dream Home", "1,800,000,000 LAK", "Car & House"),
        VoltenReward(6000, "Presidential Villa", "3,600,000,000 LAK", "Car & House")
    )
}
