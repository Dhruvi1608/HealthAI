package com.healthguard.heathai.data

object InjuryDatabase {

    val injuries = listOf(
        InjuryType(
            id = "cut_laceration",
            name = "Cut or Laceration",
            description = "A break or opening in the skin caused by a sharp object. Can range from minor cuts to deep wounds.",
            severity = "Mild to Severe",
            firstAid = listOf(
                "Stop the bleeding by applying gentle pressure with a clean cloth",
                "Clean the wound with cool water (avoid hydrogen peroxide)",
                "Apply antibiotic ointment if available",
                "Cover with a sterile bandage or clean cloth",
                "Keep the wound elevated above heart level if possible",
                "Change the bandage daily or when it gets wet"
            ),
            symptoms = listOf(
                "Bleeding from the wound",
                "Pain at the injury site",
                "Visible break in the skin",
                "Possible swelling around the area"
            ),
            whenToSeekHelp = listOf(
                "Bleeding doesn't stop after 10 minutes of pressure",
                "Cut is deep, wide, or jagged",
                "Cut is on the face, hand, or joint",
                "Wound shows signs of infection (redness, warmth, pus)",
                "Object is embedded in the wound",
                "You haven't had a tetanus shot in 10 years"
            ),
            homeRemedies = listOf(
                "Apply honey as a natural antibacterial (after cleaning)",
                "Use aloe vera gel to promote healing",
                "Keep the wound moist with petroleum jelly",
                "Avoid picking at scabs",
                "Ensure proper nutrition for healing (protein, vitamin C)"
            )
        ),
        InjuryType(
            id = "burn",
            name = "Burn",
            description = "Tissue damage caused by heat, chemicals, electricity, or radiation. Classified into first, second, and third-degree burns.",
            severity = "Mild to Severe",
            firstAid = listOf(
                "Cool the burn under running water for 10-20 minutes",
                "Remove jewelry or tight items before swelling starts",
                "DO NOT use ice, butter, or ointments immediately",
                "Cover with a sterile, non-stick bandage",
                "Take over-the-counter pain reliever if needed",
                "DO NOT break blisters"
            ),
            symptoms = listOf(
                "Redness and pain (first-degree)",
                "Blisters and severe pain (second-degree)",
                "White or charred skin, may be painless (third-degree)",
                "Swelling"
            ),
            whenToSeekHelp = listOf(
                "Burn is larger than 3 inches in diameter",
                "Burn is on face, hands, feet, genitals, or major joints",
                "Burn is third-degree (white, charred, or leathery)",
                "Burn is caused by chemicals or electricity",
                "Victim is a child or elderly person",
                "Signs of infection develop"
            ),
            homeRemedies = listOf(
                "Apply aloe vera gel for minor burns",
                "Use cool, moist compresses",
                "Keep the burn elevated",
                "Stay hydrated",
                "Avoid sun exposure to burned area"
            )
        ),
        InjuryType(
            id = "sprain_strain",
            name = "Sprain or Strain",
            description = "Sprain: Stretched or torn ligament. Strain: Stretched or torn muscle or tendon. Common in ankles, wrists, and knees.",
            severity = "Mild to Moderate",
            firstAid = listOf(
                "Rest: Avoid using the injured area",
                "Ice: Apply ice pack for 15-20 minutes every 2-3 hours",
                "Compression: Use elastic bandage (not too tight)",
                "Elevation: Keep injured area above heart level",
                "Take over-the-counter pain medication if needed",
                "Use crutches if weight-bearing is painful"
            ),
            symptoms = listOf(
                "Pain and tenderness",
                "Swelling and bruising",
                "Limited range of motion",
                "Difficulty bearing weight (for lower extremities)",
                "Muscle spasms"
            ),
            whenToSeekHelp = listOf(
                "Unable to bear weight or move the joint",
                "Severe pain or swelling",
                "Visible deformity",
                "Numbness in the affected area",
                "No improvement after several days",
                "Signs of infection"
            ),
            homeRemedies = listOf(
                "Continue RICE protocol for 48-72 hours",
                "After 48 hours, apply heat to increase blood flow",
                "Gentle stretching after initial healing",
                "Gradually return to activity",
                "Use supportive wraps or braces"
            )
        ),
        InjuryType(
            id = "bruise_contusion",
            name = "Bruise (Contusion)",
            description = "Discoloration of the skin caused by broken blood vessels beneath the surface, usually from blunt trauma.",
            severity = "Mild",
            firstAid = listOf(
                "Apply ice pack immediately for 15-20 minutes",
                "Rest the affected area",
                "Elevate the bruised area above heart level",
                "Apply gentle compression if swelling occurs",
                "Take pain relievers if needed"
            ),
            symptoms = listOf(
                "Discoloration (red, purple, blue, yellow, green)",
                "Swelling",
                "Pain or tenderness",
                "Limited mobility in severe cases"
            ),
            whenToSeekHelp = listOf(
                "Bruise appears without injury",
                "Bruise is unusually large or painful",
                "Bruises appear frequently without explanation",
                "Bruise doesn't improve after 2 weeks",
                "Signs of broken bone (severe pain, deformity)"
            ),
            homeRemedies = listOf(
                "Apply arnica gel or cream",
                "Use warm compress after 48 hours",
                "Gentle massage around the area (not directly on bruise)",
                "Vitamin K cream may help",
                "Ensure adequate vitamin C intake"
            )
        ),
        InjuryType(
            id = "scrape_abrasion",
            name = "Scrape (Abrasion)",
            description = "Superficial wound where skin is rubbed or scraped off, commonly called a 'road rash' or 'rug burn'.",
            severity = "Mild",
            firstAid = listOf(
                "Rinse the area with cool water",
                "Clean gently with mild soap",
                "Remove any debris with clean tweezers",
                "Apply antibiotic ointment",
                "Cover with a bandage",
                "Change bandage daily"
            ),
            symptoms = listOf(
                "Raw, red area of skin",
                "Minor bleeding or oozing",
                "Pain or stinging",
                "Possible small pieces of debris in wound"
            ),
            whenToSeekHelp = listOf(
                "Abrasion is large or very deep",
                "Cannot remove embedded debris",
                "Signs of infection (increased redness, pus, warmth)",
                "Not healing after a week",
                "Caused by rusty metal or dirty object"
            ),
            homeRemedies = listOf(
                "Keep the wound moist with petroleum jelly",
                "Use honey as natural antibacterial",
                "Apply aloe vera for soothing",
                "Avoid picking at scabs",
                "Protect from sun exposure"
            )
        ),
        InjuryType(
            id = "fracture",
            name = "Suspected Fracture",
            description = "A break in a bone. Can be complete or partial. Requires immediate medical attention.",
            severity = "Severe",
            firstAid = listOf(
                "DO NOT move the person unless necessary",
                "Immobilize the injured area - don't try to realign",
                "Apply ice packs to reduce swelling",
                "Treat for shock - keep person warm and calm",
                "Call emergency services immediately",
                "DO NOT give food or drink"
            ),
            symptoms = listOf(
                "Intense pain",
                "Swelling and bruising",
                "Deformity or abnormal position",
                "Inability to move or bear weight",
                "Grinding sensation",
                "Bone protruding through skin (open fracture)"
            ),
            whenToSeekHelp = listOf(
                "Suspected fracture - seek immediate medical attention",
                "Call 911 for compound fractures",
                "Any bone injury with severe pain",
                "Visible deformity",
                "Loss of sensation below injury",
                "Inability to move limb"
            ),
            homeRemedies = listOf(
                "NO home treatment - seek immediate medical care",
                "After medical treatment, follow doctor's orders",
                "Eat calcium-rich foods for healing",
                "Get adequate vitamin D",
                "Follow physical therapy recommendations"
            )
        ),
        InjuryType(
            id = "head_injury",
            name = "Head Injury",
            description = "Any trauma to the head, scalp, or brain. Can range from minor bumps to serious concussions.",
            severity = "Moderate to Severe",
            firstAid = listOf(
                "Have the person lie down and rest",
                "Apply ice pack to reduce swelling",
                "Monitor for signs of concussion",
                "DO NOT give aspirin (may increase bleeding)",
                "Keep the person awake if concussion suspected",
                "Seek medical attention immediately if serious"
            ),
            symptoms = listOf(
                "Bump or bruise on head",
                "Headache",
                "Confusion or disorientation",
                "Nausea or vomiting",
                "Dizziness",
                "Loss of consciousness"
            ),
            whenToSeekHelp = listOf(
                "Loss of consciousness",
                "Severe headache that worsens",
                "Repeated vomiting",
                "Seizures",
                "Unequal pupil size",
                "Slurred speech or confusion",
                "Clear fluid from nose or ears",
                "Weakness in limbs"
            ),
            homeRemedies = listOf(
                "For minor bumps: rest and ice",
                "Avoid strenuous activity for 48 hours",
                "Limit screen time",
                "Ensure adequate sleep",
                "Return to activity gradually",
                "ALWAYS consult doctor for head injuries"
            )
        ),
        InjuryType(
            id = "bite_sting",
            name = "Insect Bite or Sting",
            description = "Reaction to venom or saliva from insects like bees, wasps, mosquitoes, or spiders.",
            severity = "Mild to Moderate",
            firstAid = listOf(
                "Remove stinger if present (scrape, don't pinch)",
                "Wash area with soap and water",
                "Apply ice pack to reduce swelling",
                "Apply hydrocortisone cream or calamine lotion",
                "Take antihistamine for itching",
                "Watch for allergic reaction"
            ),
            symptoms = listOf(
                "Redness and swelling",
                "Itching or pain",
                "Small puncture wound",
                "Warmth at the site"
            ),
            whenToSeekHelp = listOf(
                "Difficulty breathing or swallowing",
                "Swelling of face, lips, or throat",
                "Rapid pulse or dizziness",
                "Hives or widespread rash",
                "Nausea or vomiting",
                "Known severe allergy to stings"
            ),
            homeRemedies = listOf(
                "Baking soda paste for bee stings",
                "Vinegar for wasp stings",
                "Cold tea bags to reduce swelling",
                "Oatmeal bath for multiple bites",
                "Aloe vera for soothing",
                "Avoid scratching"
            )
        ),
        InjuryType(
            id = "nosebleed",
            name = "Nosebleed",
            description = "Bleeding from the nose, usually from the blood vessels in the front part of the nose.",
            severity = "Mild",
            firstAid = listOf(
                "Sit upright and lean slightly forward",
                "Pinch the soft part of nose firmly for 10 minutes",
                "Breathe through your mouth",
                "DO NOT tilt head back",
                "DO NOT lie down",
                "Apply ice pack to bridge of nose"
            ),
            symptoms = listOf(
                "Blood flowing from one or both nostrils",
                "Blood draining down throat (try to avoid swallowing)"
            ),
            whenToSeekHelp = listOf(
                "Bleeding continues after 20 minutes of pressure",
                "Nosebleed after head injury",
                "Difficulty breathing",
                "Large amount of blood loss",
                "Frequent nosebleeds",
                "Taking blood thinners"
            ),
            homeRemedies = listOf(
                "Use saline nasal spray to keep moist",
                "Apply petroleum jelly inside nostrils",
                "Use humidifier in dry environments",
                "Avoid picking nose",
                "Avoid hot beverages immediately after"
            )
        ),
        InjuryType(
            id = "eye_injury",
            name = "Eye Injury",
            description = "Any trauma to the eye or surrounding area, including foreign objects, chemicals, or blunt trauma.",
            severity = "Moderate to Severe",
            firstAid = listOf(
                "DO NOT rub the eye",
                "DO NOT try to remove embedded objects",
                "For chemicals: flush with water for 15-20 minutes",
                "For small particles: blink repeatedly or rinse with water",
                "Cover eye with loose bandage",
                "Seek medical attention immediately"
            ),
            symptoms = listOf(
                "Pain or discomfort",
                "Redness",
                "Tearing",
                "Sensitivity to light",
                "Blurred vision",
                "Visible blood in eye"
            ),
            whenToSeekHelp = listOf(
                "Any penetrating eye injury",
                "Chemical exposure",
                "Loss of vision",
                "Severe pain",
                "Blood in the eye",
                "Object embedded in eye",
                "Inability to move eye normally"
            ),
            homeRemedies = listOf(
                "For minor irritation: artificial tears",
                "Cool compress for swelling (not directly on eye)",
                "Rest eyes - avoid screens",
                "Wear sunglasses outdoors",
                "MOST eye injuries need professional care"
            )
        )
    )

    fun getInjuryById(id: String): InjuryType? {
        return injuries.find { it.id == id }
    }

    fun searchInjuries(query: String): List<InjuryType> {
        if (query.isEmpty()) return injuries
        return injuries.filter {
            it.name.contains(query, ignoreCase = true) ||
                    it.description.contains(query, ignoreCase = true)
        }
    }

    fun analyzeImage(labels: List<String>): InjuryAnalysis {
        // Basic pattern matching based on image labels
        // In a real app, this would use a trained ML model

        val injuryKeywords = mapOf(
            "cut" to "cut_laceration",
            "wound" to "cut_laceration",
            "bleeding" to "cut_laceration",
            "burn" to "burn",
            "fire" to "burn",
            "red skin" to "burn",
            "bruise" to "bruise_contusion",
            "swelling" to "sprain_strain",
            "twisted" to "sprain_strain",
            "scrape" to "scrape_abrasion",
            "bite" to "bite_sting",
            "sting" to "bite_sting",
            "insect" to "bite_sting"
        )

        var detectedInjury: InjuryType? = null

        // Try to match labels with injury types
        for ((keyword, injuryId) in injuryKeywords) {
            if (labels.any { it.contains(keyword, ignoreCase = true) }) {
                detectedInjury = getInjuryById(injuryId)
                break
            }
        }

        // Default to general injury advice if nothing specific detected
        if (detectedInjury == null) {
            detectedInjury = injuries.first()
        }

        return InjuryAnalysis(
            injuryType = detectedInjury.name,
            severity = detectedInjury.severity,
            confidence = 0.75f, // Placeholder confidence
            description = detectedInjury.description,
            firstAidSteps = detectedInjury.firstAid,
            whenToSeekHelp = detectedInjury.whenToSeekHelp,
            homeRemedies = detectedInjury.homeRemedies,
            warningSign = "⚠️ If condition worsens or you're unsure, seek immediate medical attention."
        )
    }
}
