package com.healthguard.heathai.data

object MedicalDatabase {

    val symptoms = listOf(
        Symptom("s1", "Fever", "Elevated body temperature above 100.4°F (38°C)", "General"),
        Symptom("s2", "Cough", "Persistent coughing, dry or with mucus", "Respiratory"),
        Symptom("s3", "Headache", "Pain in head or upper neck", "Neurological"),
        Symptom("s4", "Sore Throat", "Pain or irritation in the throat", "Respiratory"),
        Symptom("s5", "Runny Nose", "Nasal congestion or discharge", "Respiratory"),
        Symptom("s6", "Fatigue", "Extreme tiredness or lack of energy", "General"),
        Symptom("s7", "Body Aches", "Pain in muscles or joints", "Musculoskeletal"),
        Symptom("s8", "Nausea", "Feeling of wanting to vomit", "Digestive"),
        Symptom("s9", "Vomiting", "Forceful expulsion of stomach contents", "Digestive"),
        Symptom("s10", "Diarrhea", "Loose or watery bowel movements", "Digestive"),
        Symptom("s11", "Abdominal Pain", "Pain in stomach area", "Digestive"),
        Symptom("s12", "Shortness of Breath", "Difficulty breathing", "Respiratory"),
        Symptom("s13", "Chest Pain", "Pain or discomfort in chest", "Cardiovascular"),
        Symptom("s14", "Dizziness", "Feeling lightheaded or unsteady", "Neurological"),
        Symptom("s15", "Loss of Appetite", "Reduced desire to eat", "General"),
        Symptom("s16", "Skin Rash", "Red or irritated skin patches", "Skin"),
        Symptom("s17", "Itching", "Persistent urge to scratch", "Skin"),
        Symptom("s18", "Sweating", "Excessive perspiration", "General"),
        Symptom("s19", "Chills", "Feeling cold with shivering", "General"),
        Symptom("s20", "Sneezing", "Involuntary expulsion of air from nose", "Respiratory"),
        Symptom("s21", "Confusion", "Difficulty thinking clearly", "Neurological"),
        Symptom("s22", "Rapid Heartbeat", "Heart beating faster than normal", "Cardiovascular"),
        Symptom("s23", "Joint Pain", "Pain in joints", "Musculoskeletal"),
        Symptom("s24", "Back Pain", "Pain in back area", "Musculoskeletal"),
        Symptom("s25", "Constipation", "Difficulty passing stool", "Digestive"),
        Symptom("s26", "Bloating", "Feeling of fullness in abdomen", "Digestive"),
        Symptom("s27", "Loss of Taste", "Unable to taste food properly", "Sensory"),
        Symptom("s28", "Loss of Smell", "Unable to smell properly", "Sensory"),
        Symptom("s29", "Eye Redness", "Red or bloodshot eyes", "Eye"),
        Symptom("s30", "Ear Pain", "Pain in or around ear", "Ear"),
        Symptom(
            "s31",
            "Difficulty Swallowing",
            "Pain or difficulty when swallowing",
            "Respiratory"
        ),
        Symptom("s32", "Wheezing", "Whistling sound when breathing", "Respiratory"),
        Symptom("s33", "Anxiety", "Feeling of worry or unease", "Mental Health"),
        Symptom("s34", "Depression", "Persistent sadness or low mood", "Mental Health"),
        Symptom("s35", "Insomnia", "Difficulty falling or staying asleep", "Neurological"),
        Symptom("s36", "Frequent Urination", "Need to urinate more often", "Urinary"),
        Symptom("s37", "Burning Urination", "Pain or burning when urinating", "Urinary"),
        Symptom("s38", "Blood in Urine", "Visible blood in urine", "Urinary"),
        Symptom("s39", "Swelling", "Abnormal enlargement of body parts", "General"),
        Symptom("s40", "Weight Loss", "Unintentional loss of weight", "General")
    )

    val diseases = listOf(
        // Respiratory Diseases
        Disease(
            id = "d1",
            name = "Common Cold",
            category = DiseaseCategory.RESPIRATORY,
            symptoms = listOf(
                "Runny Nose",
                "Sneezing",
                "Sore Throat",
                "Cough",
                "Headache",
                "Fatigue"
            ),
            description = "A viral infection of the upper respiratory tract. It's one of the most common illnesses and usually resolves on its own within 7-10 days.",
            severity = Severity.MILD,
            selfCareTips = listOf(
                "Rest and get plenty of sleep",
                "Drink lots of fluids (water, warm tea, soup)",
                "Use a humidifier to ease congestion",
                "Gargle with salt water for sore throat"
            ),
            whenToSeeDoctorImmediately = listOf(
                "Difficulty breathing or shortness of breath",
                "High fever above 103°F (39.4°C)",
                "Symptoms lasting more than 10 days",
                "Severe headache or sinus pain"
            ),
            whenToSeeDoctor = listOf(
                "Symptoms worsen after 5-7 days",
                "Persistent high fever",
                "Difficulty swallowing",
                "Wheezing or chest pain"
            ),
            possibleCauses = listOf(
                "Rhinovirus (most common)",
                "Coronavirus (not COVID-19)",
                "Close contact with infected person",
                "Touching contaminated surfaces"
            ),
            preventionTips = listOf(
                "Wash hands frequently with soap",
                "Avoid close contact with sick people",
                "Don't touch face with unwashed hands",
                "Keep immune system strong with good diet and exercise"
            ),
            homeRemedies = listOf(
                "Warm honey and lemon tea",
                "Steam inhalation",
                "Chicken soup",
                "Ginger tea"
            ),
            medications = listOf(
                "Acetaminophen or ibuprofen for pain/fever",
                "Decongestants (pseudoephedrine)",
                "Cough suppressants (dextromethorphan)",
                "Throat lozenges"
            ),
            lifestyleChanges = listOf(
                "Maintain good hand hygiene",
                "Stay hydrated",
                "Get adequate sleep",
                "Reduce stress"
            )
        ),

        Disease(
            id = "d2",
            name = "Influenza (Flu)",
            category = DiseaseCategory.RESPIRATORY,
            symptoms = listOf(
                "Fever",
                "Cough",
                "Sore Throat",
                "Body Aches",
                "Headache",
                "Fatigue",
                "Chills"
            ),
            description = "A viral infection that attacks the respiratory system. More severe than common cold and can lead to serious complications.",
            severity = Severity.MODERATE,
            selfCareTips = listOf(
                "Rest in bed until fever subsides",
                "Drink plenty of warm fluids",
                "Take fever-reducing medications",
                "Isolate from others to prevent spread"
            ),
            whenToSeeDoctorImmediately = listOf(
                "Difficulty breathing or chest pain",
                "Persistent dizziness or confusion",
                "Severe muscle pain",
                "Dehydration",
                "Seizures"
            ),
            whenToSeeDoctor = listOf(
                "Fever above 100.4°F (38°C) for more than 3 days",
                "Symptoms don't improve after 5 days",
                "You have chronic health conditions",
                "You're pregnant or elderly"
            ),
            possibleCauses = listOf(
                "Influenza A, B, or C virus",
                "Airborne transmission from infected person",
                "Contact with contaminated surfaces"
            ),
            preventionTips = listOf(
                "Get annual flu vaccine",
                "Wash hands frequently",
                "Avoid crowded places during flu season",
                "Cover mouth when coughing/sneezing"
            ),
            homeRemedies = listOf(
                "Warm saltwater gargle",
                "Honey and ginger tea",
                "Steam inhalation with eucalyptus",
                "Chicken broth"
            ),
            medications = listOf(
                "Antiviral drugs (oseltamivir, zanamivir) if taken early",
                "Acetaminophen or ibuprofen for fever",
                "Decongestants",
                "Cough medicine"
            ),
            lifestyleChanges = listOf(
                "Boost immune system with vitamin C",
                "Get adequate sleep",
                "Exercise regularly",
                "Manage stress"
            )
        ),

        Disease(
            id = "d3",
            name = "Bronchitis",
            category = DiseaseCategory.RESPIRATORY,
            symptoms = listOf(
                "Cough",
                "Fatigue",
                "Shortness of Breath",
                "Chest Pain",
                "Fever",
                "Wheezing"
            ),
            description = "Inflammation of the bronchial tubes that carry air to lungs. Can be acute (short-term) or chronic.",
            severity = Severity.MODERATE,
            selfCareTips = listOf(
                "Get plenty of rest",
                "Drink lots of fluids",
                "Use a humidifier",
                "Avoid smoke and air pollutants"
            ),
            whenToSeeDoctorImmediately = listOf(
                "Coughing up blood",
                "Severe difficulty breathing",
                "High fever above 100.4°F for more than 3 days",
                "Symptoms last more than 3 weeks"
            ),
            whenToSeeDoctor = listOf(
                "Cough prevents sleep",
                "Wheezing or shortness of breath worsens",
                "Persistent fever",
                "Chronic bronchitis symptoms"
            ),
            possibleCauses = listOf(
                "Viral infection (most common)",
                "Bacterial infection",
                "Smoking",
                "Air pollution and irritants"
            ),
            preventionTips = listOf(
                "Don't smoke and avoid secondhand smoke",
                "Get vaccinated for flu and pneumonia",
                "Wash hands regularly",
                "Wear mask in polluted areas"
            ),
            homeRemedies = listOf(
                "Steam inhalation",
                "Honey and warm water",
                "Ginger tea",
                "Turmeric milk"
            ),
            medications = listOf(
                "Antibiotics (if bacterial)",
                "Bronchodilators",
                "Cough medicine",
                "Mucolytics to thin mucus"
            ),
            lifestyleChanges = listOf(
                "Quit smoking",
                "Avoid air irritants",
                "Exercise regularly when recovered",
                "Maintain healthy weight"
            )
        ),

        // Digestive Diseases
        Disease(
            id = "d4",
            name = "Gastroenteritis (Stomach Flu)",
            category = DiseaseCategory.DIGESTIVE,
            symptoms = listOf(
                "Diarrhea",
                "Nausea",
                "Vomiting",
                "Abdominal Pain",
                "Fever",
                "Headache",
                "Fatigue"
            ),
            description = "Inflammation of the stomach and intestines, usually caused by viral or bacterial infection. Also known as stomach flu.",
            severity = Severity.MODERATE,
            selfCareTips = listOf(
                "Stay hydrated with clear fluids",
                "Eat bland foods (BRAT diet: bananas, rice, applesauce, toast)",
                "Rest adequately",
                "Avoid dairy, caffeine, and fatty foods"
            ),
            whenToSeeDoctorImmediately = listOf(
                "Signs of severe dehydration (no urination for 12 hours)",
                "Blood in vomit or stool",
                "High fever above 104°F (40°C)",
                "Severe abdominal pain",
                "Symptoms in infants or elderly"
            ),
            whenToSeeDoctor = listOf(
                "Vomiting for more than 2 days",
                "Diarrhea for more than several days",
                "Unable to keep liquids down",
                "Dehydration signs (dry mouth, dizziness)"
            ),
            possibleCauses = listOf(
                "Viral infection (norovirus, rotavirus)",
                "Bacterial infection (E. coli, Salmonella)",
                "Contaminated food or water",
                "Person-to-person contact"
            ),
            preventionTips = listOf(
                "Wash hands thoroughly before eating",
                "Properly cook and store food",
                "Drink clean, safe water",
                "Avoid sharing utensils"
            ),
            homeRemedies = listOf(
                "Oral rehydration solution",
                "Ginger tea for nausea",
                "Peppermint tea",
                "Plain crackers or toast"
            ),
            medications = listOf(
                "Anti-diarrheal medication (loperamide)",
                "Anti-nausea medication",
                "Oral rehydration salts",
                "Probiotics"
            ),
            lifestyleChanges = listOf(
                "Practice good hygiene",
                "Eat freshly prepared food",
                "Maintain clean kitchen",
                "Stay home when sick"
            )
        ),

        Disease(
            id = "d5",
            name = "Acid Reflux (GERD)",
            category = DiseaseCategory.DIGESTIVE,
            symptoms = listOf(
                "Chest Pain",
                "Sore Throat",
                "Difficulty Swallowing",
                "Cough",
                "Nausea"
            ),
            description = "Gastroesophageal reflux disease where stomach acid frequently flows back into the esophagus, irritating its lining.",
            severity = Severity.MILD,
            selfCareTips = listOf(
                "Eat smaller, more frequent meals",
                "Avoid trigger foods (spicy, fatty, acidic)",
                "Don't lie down after eating",
                "Elevate head of bed"
            ),
            whenToSeeDoctorImmediately = listOf(
                "Severe chest pain (could be heart attack)",
                "Difficulty breathing",
                "Vomiting blood",
                "Black, tarry stools"
            ),
            whenToSeeDoctor = listOf(
                "Symptoms occur more than twice a week",
                "Over-the-counter medications don't help",
                "Difficulty swallowing",
                "Persistent nausea or vomiting"
            ),
            possibleCauses = listOf(
                "Weak lower esophageal sphincter",
                "Hiatal hernia",
                "Obesity",
                "Certain foods and medications"
            ),
            preventionTips = listOf(
                "Maintain healthy weight",
                "Avoid trigger foods",
                "Eat smaller meals",
                "Don't eat before bedtime"
            ),
            homeRemedies = listOf(
                "Baking soda in water",
                "Chew gum after meals",
                "Aloe vera juice",
                "Chamomile tea"
            ),
            medications = listOf(
                "Antacids (calcium carbonate)",
                "H2 blockers (famotidine)",
                "Proton pump inhibitors (omeprazole)",
                "Alginate drugs"
            ),
            lifestyleChanges = listOf(
                "Lose excess weight",
                "Quit smoking",
                "Avoid alcohol",
                "Wear loose clothing"
            )
        ),

        // Cardiovascular
        Disease(
            id = "d6",
            name = "Hypertension (High Blood Pressure)",
            category = DiseaseCategory.CARDIOVASCULAR,
            symptoms = listOf(
                "Headache",
                "Shortness of Breath",
                "Dizziness",
                "Chest Pain",
                "Fatigue"
            ),
            description = "A chronic condition where blood pressure in the arteries is persistently elevated. Often called 'silent killer' as it may have no symptoms.",
            severity = Severity.MODERATE,
            selfCareTips = listOf(
                "Monitor blood pressure regularly",
                "Reduce sodium intake",
                "Exercise regularly",
                "Manage stress"
            ),
            whenToSeeDoctorImmediately = listOf(
                "Blood pressure above 180/120 mmHg",
                "Severe headache with confusion",
                "Chest pain",
                "Difficulty breathing",
                "Vision changes"
            ),
            whenToSeeDoctor = listOf(
                "Consistently high readings above 140/90",
                "Symptoms of high blood pressure",
                "Medications causing side effects",
                "Regular monitoring if at risk"
            ),
            possibleCauses = listOf(
                "Genetics",
                "Age",
                "Obesity",
                "High salt diet",
                "Lack of exercise",
                "Stress"
            ),
            preventionTips = listOf(
                "Eat heart-healthy diet (DASH diet)",
                "Limit sodium to 2300mg per day",
                "Exercise 30 minutes daily",
                "Maintain healthy weight"
            ),
            homeRemedies = listOf(
                "Garlic supplements",
                "Hibiscus tea",
                "Fish oil",
                "Dark chocolate (in moderation)"
            ),
            medications = listOf(
                "ACE inhibitors",
                "Beta blockers",
                "Diuretics",
                "Calcium channel blockers"
            ),
            lifestyleChanges = listOf(
                "Reduce salt intake",
                "Quit smoking",
                "Limit alcohol",
                "Reduce stress",
                "Regular exercise"
            )
        ),

        // Infectious Diseases
        Disease(
            id = "d7",
            name = "COVID-19",
            category = DiseaseCategory.INFECTIOUS,
            symptoms = listOf(
                "Fever",
                "Cough",
                "Fatigue",
                "Loss of Taste",
                "Loss of Smell",
                "Shortness of Breath",
                "Body Aches",
                "Sore Throat"
            ),
            description = "A respiratory illness caused by the SARS-CoV-2 virus. Ranges from mild to severe symptoms and can be life-threatening.",
            severity = Severity.MODERATE,
            selfCareTips = listOf(
                "Isolate for at least 5 days",
                "Rest and stay hydrated",
                "Monitor oxygen levels",
                "Take fever-reducing medications"
            ),
            whenToSeeDoctorImmediately = listOf(
                "Difficulty breathing or shortness of breath",
                "Persistent chest pain or pressure",
                "Confusion or inability to wake",
                "Bluish lips or face",
                "Oxygen saturation below 95%"
            ),
            whenToSeeDoctor = listOf(
                "High fever persisting over 3 days",
                "Worsening symptoms",
                "Difficulty breathing",
                "At high risk (elderly, immunocompromised)"
            ),
            possibleCauses = listOf(
                "SARS-CoV-2 virus",
                "Airborne transmission",
                "Close contact with infected person",
                "Touching contaminated surfaces"
            ),
            preventionTips = listOf(
                "Get vaccinated and boosted",
                "Wear masks in crowded indoor spaces",
                "Maintain social distancing",
                "Wash hands frequently"
            ),
            homeRemedies = listOf(
                "Steam inhalation",
                "Warm fluids",
                "Vitamin C and D supplements",
                "Honey for cough"
            ),
            medications = listOf(
                "Acetaminophen or ibuprofen for fever",
                "Antiviral medications (if prescribed early)",
                "Cough suppressants",
                "Oxygen therapy if needed"
            ),
            lifestyleChanges = listOf(
                "Boost immune system",
                "Practice good hygiene",
                "Adequate sleep",
                "Healthy diet"
            )
        ),

        Disease(
            id = "d8",
            name = "Urinary Tract Infection (UTI)",
            category = DiseaseCategory.URINARY,
            symptoms = listOf(
                "Burning Urination",
                "Frequent Urination",
                "Abdominal Pain",
                "Fever",
                "Fatigue"
            ),
            description = "An infection in any part of the urinary system. More common in women than men.",
            severity = Severity.MODERATE,
            selfCareTips = listOf(
                "Drink plenty of water",
                "Urinate frequently",
                "Avoid irritating products",
                "Use heating pad for pain"
            ),
            whenToSeeDoctorImmediately = listOf(
                "Blood in urine",
                "High fever with chills",
                "Severe back or side pain",
                "Vomiting",
                "Symptoms in pregnant women"
            ),
            whenToSeeDoctor = listOf(
                "Symptoms last more than 2 days",
                "Recurring UTIs",
                "Severe burning or pain",
                "Signs of kidney infection"
            ),
            possibleCauses = listOf(
                "Bacterial infection (E. coli most common)",
                "Poor hygiene",
                "Sexual activity",
                "Holding urine too long"
            ),
            preventionTips = listOf(
                "Drink plenty of water",
                "Urinate after sexual activity",
                "Wipe front to back",
                "Avoid irritating feminine products"
            ),
            homeRemedies = listOf(
                "Cranberry juice (unsweetened)",
                "D-Mannose supplements",
                "Vitamin C",
                "Probiotics"
            ),
            medications = listOf(
                "Antibiotics (trimethoprim, nitrofurantoin)",
                "Pain relievers (phenazopyridine)",
                "Acetaminophen for fever"
            ),
            lifestyleChanges = listOf(
                "Stay well hydrated",
                "Don't hold urine",
                "Wear cotton underwear",
                "Avoid bubble baths"
            )
        ),

        // Skin Diseases
        Disease(
            id = "d9",
            name = "Eczema (Atopic Dermatitis)",
            category = DiseaseCategory.SKIN,
            symptoms = listOf("Skin Rash", "Itching", "Swelling", "Dry skin"),
            description = "A chronic condition causing inflamed, itchy, and dry skin. Often begins in childhood but can occur at any age.",
            severity = Severity.MILD,
            selfCareTips = listOf(
                "Keep skin moisturized",
                "Avoid harsh soaps and detergents",
                "Take lukewarm baths",
                "Wear soft, breathable fabrics"
            ),
            whenToSeeDoctorImmediately = listOf(
                "Signs of infection (pus, increased pain)",
                "Severe pain or discomfort",
                "Eczema not responding to treatment",
                "Widespread rash"
            ),
            whenToSeeDoctor = listOf(
                "Home treatments not working",
                "Rash interfering with sleep",
                "Signs of skin infection",
                "First-time severe outbreak"
            ),
            possibleCauses = listOf(
                "Genetic factors",
                "Immune system dysfunction",
                "Environmental triggers",
                "Allergens (dust, pollen, pets)"
            ),
            preventionTips = listOf(
                "Identify and avoid triggers",
                "Keep skin well moisturized",
                "Use gentle skin products",
                "Manage stress"
            ),
            homeRemedies = listOf(
                "Coconut oil",
                "Oatmeal baths",
                "Aloe vera gel",
                "Cold compress"
            ),
            medications = listOf(
                "Topical corticosteroids",
                "Moisturizers and emollients",
                "Antihistamines for itching",
                "Topical calcineurin inhibitors"
            ),
            lifestyleChanges = listOf(
                "Avoid known triggers",
                "Use humidifier in dry weather",
                "Wear gloves when using chemicals",
                "Reduce stress"
            )
        ),

        // Mental Health
        Disease(
            id = "d10",
            name = "Anxiety Disorder",
            category = DiseaseCategory.MENTAL_HEALTH,
            symptoms = listOf(
                "Anxiety",
                "Rapid Heartbeat",
                "Sweating",
                "Fatigue",
                "Insomnia",
                "Difficulty concentrating"
            ),
            description = "A mental health condition characterized by excessive worry, fear, and nervousness that interferes with daily activities.",
            severity = Severity.MODERATE,
            selfCareTips = listOf(
                "Practice deep breathing exercises",
                "Regular physical activity",
                "Maintain sleep schedule",
                "Limit caffeine and alcohol"
            ),
            whenToSeeDoctorImmediately = listOf(
                "Thoughts of self-harm",
                "Panic attacks",
                "Unable to function in daily life",
                "Severe physical symptoms"
            ),
            whenToSeeDoctor = listOf(
                "Anxiety interfering with work or relationships",
                "Using alcohol or drugs to cope",
                "Symptoms persist for weeks",
                "Physical symptoms concern you"
            ),
            possibleCauses = listOf(
                "Genetic factors",
                "Brain chemistry",
                "Traumatic experiences",
                "Chronic stress",
                "Medical conditions"
            ),
            preventionTips = listOf(
                "Practice stress management",
                "Regular exercise",
                "Adequate sleep",
                "Social connection"
            ),
            homeRemedies = listOf(
                "Meditation and mindfulness",
                "Chamomile tea",
                "Lavender aromatherapy",
                "Progressive muscle relaxation"
            ),
            medications = listOf(
                "SSRIs (sertraline, escitalopram)",
                "Benzodiazepines (short-term)",
                "Beta-blockers for physical symptoms",
                "Buspirone"
            ),
            lifestyleChanges = listOf(
                "Regular exercise routine",
                "Therapy or counseling",
                "Mindfulness practice",
                "Reduce caffeine",
                "Join support groups"
            )
        ),

        Disease(
            id = "d11",
            name = "Depression",
            category = DiseaseCategory.MENTAL_HEALTH,
            symptoms = listOf(
                "Depression",
                "Fatigue",
                "Loss of Appetite",
                "Insomnia",
                "Loss of interest",
                "Difficulty concentrating"
            ),
            description = "A mood disorder causing persistent feelings of sadness and loss of interest, affecting how you feel, think, and handle daily activities.",
            severity = Severity.MODERATE,
            selfCareTips = listOf(
                "Maintain regular sleep schedule",
                "Stay physically active",
                "Eat nutritious meals",
                "Stay connected with loved ones"
            ),
            whenToSeeDoctorImmediately = listOf(
                "Suicidal thoughts or behaviors",
                "Self-harm",
                "Severe inability to function",
                "Psychotic symptoms"
            ),
            whenToSeeDoctor = listOf(
                "Symptoms persist for more than 2 weeks",
                "Affecting work or relationships",
                "Physical health declining",
                "Using substances to cope"
            ),
            possibleCauses = listOf(
                "Biological factors (brain chemistry)",
                "Genetics",
                "Traumatic life events",
                "Chronic stress",
                "Medical conditions"
            ),
            preventionTips = listOf(
                "Build strong relationships",
                "Manage stress effectively",
                "Regular exercise",
                "Seek help early"
            ),
            homeRemedies = listOf(
                "Regular physical activity",
                "Sunlight exposure",
                "Omega-3 supplements",
                "St. John's Wort (consult doctor first)"
            ),
            medications = listOf(
                "Antidepressants (SSRIs, SNRIs)",
                "Atypical antidepressants",
                "Tricyclic antidepressants",
                "MAO inhibitors"
            ),
            lifestyleChanges = listOf(
                "Psychotherapy (CBT, IPT)",
                "Regular exercise",
                "Healthy sleep habits",
                "Social activities",
                "Avoid alcohol and drugs"
            )
        ),

        // Musculoskeletal
        Disease(
            id = "d12",
            name = "Lower Back Pain",
            category = DiseaseCategory.MUSCULOSKELETAL,
            symptoms = listOf("Back Pain", "Body Aches", "Fatigue", "Difficulty moving"),
            description = "Pain in the lower back area, one of the most common medical problems. Can range from muscle ache to shooting or stabbing pain.",
            severity = Severity.MILD,
            selfCareTips = listOf(
                "Apply ice for first 48 hours, then heat",
                "Stay active with gentle movements",
                "Practice good posture",
                "Use proper lifting techniques"
            ),
            whenToSeeDoctorImmediately = listOf(
                "Loss of bowel or bladder control",
                "Numbness in legs or groin",
                "Severe pain after injury",
                "Fever with back pain",
                "Unexplained weight loss"
            ),
            whenToSeeDoctor = listOf(
                "Pain persists beyond a few weeks",
                "Severe pain not improving with rest",
                "Pain radiating down legs",
                "Weakness or numbness in legs"
            ),
            possibleCauses = listOf(
                "Muscle or ligament strain",
                "Bulging or ruptured disks",
                "Arthritis",
                "Poor posture",
                "Obesity"
            ),
            preventionTips = listOf(
                "Exercise regularly to strengthen back",
                "Maintain healthy weight",
                "Practice good posture",
                "Use proper lifting techniques"
            ),
            homeRemedies = listOf(
                "Ice and heat therapy",
                "Gentle stretching",
                "Yoga",
                "Epsom salt bath"
            ),
            medications = listOf(
                "NSAIDs (ibuprofen, naproxen)",
                "Acetaminophen",
                "Muscle relaxants",
                "Topical pain relievers"
            ),
            lifestyleChanges = listOf(
                "Core strengthening exercises",
                "Ergonomic workspace setup",
                "Regular physical activity",
                "Weight management",
                "Stress reduction"
            )
        ),

        // Endocrine
        Disease(
            id = "d13",
            name = "Type 2 Diabetes",
            category = DiseaseCategory.ENDOCRINE,
            symptoms = listOf(
                "Frequent Urination",
                "Fatigue",
                "Weight Loss",
                "Blurred vision",
                "Slow healing wounds"
            ),
            description = "A chronic condition affecting how your body processes blood sugar. The body becomes resistant to insulin or doesn't produce enough insulin.",
            severity = Severity.MODERATE,
            selfCareTips = listOf(
                "Monitor blood sugar regularly",
                "Follow meal plan",
                "Exercise regularly",
                "Take medications as prescribed"
            ),
            whenToSeeDoctorImmediately = listOf(
                "Blood sugar above 240 mg/dL with ketones",
                "Severe hypoglycemia (below 54 mg/dL)",
                "Confusion or unconsciousness",
                "Persistent vomiting",
                "Chest pain"
            ),
            whenToSeeDoctor = listOf(
                "Consistently high blood sugar readings",
                "Symptoms of complications",
                "Medication side effects",
                "Regular checkups every 3 months"
            ),
            possibleCauses = listOf(
                "Genetics",
                "Obesity",
                "Lack of physical activity",
                "Poor diet",
                "Age"
            ),
            preventionTips = listOf(
                "Maintain healthy weight",
                "Eat balanced diet",
                "Exercise at least 150 minutes per week",
                "Regular health screenings"
            ),
            homeRemedies = listOf(
                "Cinnamon supplements",
                "Bitter melon",
                "Fenugreek",
                "Aloe vera"
            ),
            medications = listOf(
                "Metformin",
                "Sulfonylureas",
                "DPP-4 inhibitors",
                "GLP-1 receptor agonists",
                "Insulin (if needed)"
            ),
            lifestyleChanges = listOf(
                "Low-carb, high-fiber diet",
                "Regular exercise",
                "Weight loss if overweight",
                "Quit smoking",
                "Stress management"
            )
        ),

        // More common conditions
        Disease(
            id = "d14",
            name = "Migraine",
            category = DiseaseCategory.NEUROLOGICAL,
            symptoms = listOf(
                "Headache",
                "Nausea",
                "Vomiting",
                "Sensitivity to light",
                "Dizziness"
            ),
            description = "A neurological condition causing intense, throbbing headache usually on one side of the head, often with nausea and sensitivity to light and sound.",
            severity = Severity.MODERATE,
            selfCareTips = listOf(
                "Rest in dark, quiet room",
                "Apply cold or warm compress",
                "Stay hydrated",
                "Avoid triggers"
            ),
            whenToSeeDoctorImmediately = listOf(
                "Sudden severe headache (thunderclap)",
                "Headache with fever and stiff neck",
                "Confusion or difficulty speaking",
                "Vision loss",
                "Weakness or numbness"
            ),
            whenToSeeDoctor = listOf(
                "Frequent migraines interfering with life",
                "Migraines not responding to treatment",
                "Pattern changes in migraines",
                "New symptoms"
            ),
            possibleCauses = listOf(
                "Genetics",
                "Hormonal changes",
                "Food triggers (aged cheese, alcohol)",
                "Stress",
                "Sleep changes",
                "Weather changes"
            ),
            preventionTips = listOf(
                "Identify and avoid triggers",
                "Maintain regular sleep schedule",
                "Manage stress",
                "Stay hydrated",
                "Regular meals"
            ),
            homeRemedies = listOf(
                "Feverfew supplements",
                "Magnesium",
                "Riboflavin (vitamin B2)",
                "Peppermint oil",
                "Ginger tea"
            ),
            medications = listOf(
                "Triptans (sumatriptan)",
                "NSAIDs (ibuprofen, aspirin)",
                "Anti-nausea medications",
                "Preventive medications (beta-blockers, antidepressants)"
            ),
            lifestyleChanges = listOf(
                "Keep migraine diary",
                "Regular exercise",
                "Biofeedback or relaxation training",
                "Adequate sleep",
                "Stress management"
            )
        ),

        Disease(
            id = "d15",
            name = "Allergic Rhinitis (Hay Fever)",
            category = DiseaseCategory.RESPIRATORY,
            symptoms = listOf("Runny Nose", "Sneezing", "Itching", "Eye Redness", "Fatigue"),
            description = "An allergic response to airborne allergens like pollen, dust mites, or pet dander, causing cold-like symptoms.",
            severity = Severity.MILD,
            selfCareTips = listOf(
                "Avoid allergens when possible",
                "Use air purifier",
                "Keep windows closed during high pollen",
                "Shower after being outdoors"
            ),
            whenToSeeDoctorImmediately = listOf(
                "Severe difficulty breathing",
                "Signs of anaphylaxis",
                "Wheezing or chest tightness",
                "Symptoms affecting sleep severely"
            ),
            whenToSeeDoctor = listOf(
                "Symptoms interfere with daily life",
                "Over-the-counter medications don't help",
                "Symptoms persist year-round",
                "Complications like sinus infections"
            ),
            possibleCauses = listOf(
                "Tree, grass, or weed pollen",
                "Dust mites",
                "Pet dander",
                "Mold spores"
            ),
            preventionTips = listOf(
                "Monitor pollen counts",
                "Use HEPA filters",
                "Wash bedding weekly in hot water",
                "Keep pets out of bedroom"
            ),
            homeRemedies = listOf(
                "Saline nasal rinse",
                "Local honey",
                "Butterbur supplements",
                "Quercetin supplements"
            ),
            medications = listOf(
                "Antihistamines (loratadine, cetirizine)",
                "Nasal corticosteroids",
                "Decongestants",
                "Leukotriene modifiers",
                "Immunotherapy (allergy shots)"
            ),
            lifestyleChanges = listOf(
                "Allergen avoidance",
                "Use air conditioning",
                "Vacuum with HEPA filter",
                "Remove shoes indoors",
                "Shower before bed during allergy season"
            )
        )
    )

    fun searchSymptoms(query: String): List<Symptom> {
        return symptoms.filter {
            it.name.contains(query, ignoreCase = true) ||
                    it.description.contains(query, ignoreCase = true)
        }
    }

    fun getDiseasesByCategory(category: DiseaseCategory): List<Disease> {
        return diseases.filter { it.category == category }
    }
}
