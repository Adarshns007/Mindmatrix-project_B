package com.prathamchikitse.app;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmergencyData {

    private static final Map<Integer, EmergencyItem> emergencyMap = new HashMap<>();

    static {
        buildData();
    }

    private static void buildData() {
        // 1. Snake Bite
        EmergencyItem snakeBite = new EmergencyItem(1, "Snake Bite", "ಹಾವು ಕಡಿತ", R.drawable.ic_snake, "#C0392B");
        snakeBite.addStep(new EmergencyStep(1, "Keep the victim calm and still. Movement speeds venom spread.", "ಸಂತ್ರಸ್ತರನ್ನು ಶಾಂತವಾಗಿ ಇರಿಸಿ. ಚಲನೆಯು ವಿಷ ಹರಡುವಿಕೆಯನ್ನು ವೇಗಗೊಳಿಸುತ್ತದೆ."));
        snakeBite.addStep(new EmergencyStep(2, "Remove tight clothing, rings, and watches near the bite.", "ಕಡಿತದ ಸ್ಥಳದ ಬಳಿ ಬಿಗಿಯಾದ ಬಟ್ಟೆ, ಉಂಗುರಗಳನ್ನು ತೆಗೆಯಿರಿ."));
        snakeBite.addStep(new EmergencyStep(3, "Keep the bitten limb below heart level.", "ಕಡಿದ ಅಂಗವನ್ನು ಹೃದಯ ಮಟ್ಟಕ್ಕಿಂತ ಕೆಳಗೆ ಇರಿಸಿ."));
        snakeBite.addStep(new EmergencyStep(4, "Note the time of bite and snake description if possible.", "ಕಡಿತದ ಸಮಯ ಮತ್ತು ಹಾವಿನ ವಿವರ ಗಮನಿಸಿ."));
        snakeBite.addStep(new EmergencyStep(5, "Rush to nearest hospital immediately. Call 108.", "ತಕ್ಷಣ ಹತ್ತಿರದ ಆಸ್ಪತ್ರೆಗೆ ಹೋಗಿ. 108 ಕರೆ ಮಾಡಿ."));
        snakeBite.addDo("Keep victim still");
        snakeBite.addDo("Note snake appearance");
        snakeBite.addDo("Call 108 immediately");
        snakeBite.addDo("Keep bite below heart level");
        snakeBite.addDont("DO NOT suck the venom");
        snakeBite.addDont("DO NOT cut the wound");
        snakeBite.addDont("DO NOT apply tourniquet");
        snakeBite.addDont("DO NOT give alcohol");
        emergencyMap.put(1, snakeBite);

        // 2. Heart Attack
        EmergencyItem heartAttack = new EmergencyItem(2, "Heart Attack", "ಹೃದಯಾಘಾತ", R.drawable.ic_heart, "#E74C3C");
        heartAttack.addStep(new EmergencyStep(1, "Call 108 immediately. Time is critical!", "ತಕ್ಷಣ 108 ಕರೆ ಮಾಡಿ. ಸಮಯ ಮಹತ್ವಪೂರ್ಣ!"));
        heartAttack.addStep(new EmergencyStep(2, "Have the person sit or lie down comfortably. Loosen tight clothing.", "ವ್ಯಕ್ತಿಯನ್ನು ಆರಾಮದಾಯಕವಾಗಿ ಕೂಡಿಸಿ ಅಥವಾ ಮಲಗಿಸಿ."));
        heartAttack.addStep(new EmergencyStep(3, "If conscious and not allergic, give one Aspirin 325mg to chew.", "ಪ್ರಜ್ಞಾವಂತರಾಗಿದ್ದರೆ, ಒಂದು ಆಸ್ಪಿರಿನ್ 325mg ಚಿವುಟಲು ಕೊಡಿ."));
        heartAttack.addStep(new EmergencyStep(4, "If unconscious and not breathing, begin CPR – 30 chest compressions then 2 rescue breaths.", "ಪ್ರಜ್ಞಾಹೀನರಾಗಿದ್ದರೆ, CPR ಆರಂಭಿಸಿ – 30 ಎದೆ ಒತ್ತಡ ನಂತರ 2 ಉಸಿರು."));
        heartAttack.addStep(new EmergencyStep(5, "Continue CPR until ambulance arrives or victim recovers.", "ಆಂಬ್ಯುಲೆನ್ಸ್ ಬರುವವರೆಗೆ ಅಥವಾ ಚೇತರಿಕೆ ಆಗುವವರೆಗೆ CPR ಮುಂದುವರಿಸಿ."));
        heartAttack.addDo("Call 108 immediately");
        heartAttack.addDo("Give Aspirin if available");
        heartAttack.addDo("Perform CPR if needed");
        heartAttack.addDo("Stay with the person");
        heartAttack.addDont("DO NOT leave them alone");
        heartAttack.addDont("DO NOT give food or water");
        heartAttack.addDont("DO NOT ignore symptoms");
        emergencyMap.put(2, heartAttack);

        // 3. Choking
        EmergencyItem choking = new EmergencyItem(3, "Choking", "ಉಸಿರು ಕಟ್ಟುವಿಕೆ", R.drawable.ic_choking, "#8E44AD");
        choking.addStep(new EmergencyStep(1, "Ask 'Are you choking?' If they can speak/cough, encourage coughing.", "ಅವರಿಗೆ ಮಾತನಾಡಲು/ಕೆಮ್ಮಲು ಸಾಧ್ಯವಾದರೆ, ಕೆಮ್ಮಲು ಪ್ರೋತ್ಸಾಹಿಸಿ."));
        choking.addStep(new EmergencyStep(2, "Give 5 firm back blows between shoulder blades with heel of hand.", "ಭುಜದ ಮಧ್ಯೆ ಹಸ್ತದಿಂದ 5 ಬಾರಿ ಬಲವಾಗಿ ಹೊಡೆಯಿರಿ."));
        choking.addStep(new EmergencyStep(3, "If back blows fail, do Heimlich Maneuver: stand behind, wrap arms around waist, thrust upward.", "ಹಿಂದಿನಿಂದ ನಿಂತು ಸೊಂಟ ಸುತ್ತಿ, ಮೇಲ್ಮುಖ ಒತ್ತಿ."));
        choking.addStep(new EmergencyStep(4, "Alternate 5 back blows and 5 abdominal thrusts until object dislodges.", "ವಸ್ತು ಬೇರ್ಪಡುವವರೆಗೆ ಪರ್ಯಾಯವಾಗಿ ಮಾಡಿ."));
        choking.addStep(new EmergencyStep(5, "If person becomes unconscious, call 108 and begin CPR.", "ಪ್ರಜ್ಞಾಹೀನರಾದರೆ, 108 ಕರೆ ಮಾಡಿ ಮತ್ತು CPR ಆರಂಭಿಸಿ."));
        choking.addDo("Act quickly");
        choking.addDo("Use Heimlich if back blows fail");
        choking.addDo("Call 108 if unconscious");
        choking.addDont("DO NOT do blind finger sweeps");
        choking.addDont("DO NOT give water");
        choking.addDont("DO NOT wait too long");
        emergencyMap.put(3, choking);

        // 4. Burns
        EmergencyItem burns = new EmergencyItem(4, "Burns", "ಸುಟ್ಟ ಗಾಯ", R.drawable.ic_burn, "#E67E22");
        burns.addStep(new EmergencyStep(1, "Remove person from heat source safely.", "ವ್ಯಕ್ತಿಯನ್ನು ಸುರಕ್ಷಿತವಾಗಿ ಶಾಖ ಮೂಲದಿಂದ ದೂರ ಸರಿಸಿ."));
        burns.addStep(new EmergencyStep(2, "Cool the burn under cool (NOT cold/ice) running water for 10–20 minutes.", "ಸುಟ್ಟ ಜಾಗವನ್ನು 10-20 ನಿಮಿಷ ತಂಪು ನೀರಿನಿಂದ ತೊಳೆಯಿರಿ (ಐಸ್ ಅಲ್ಲ)."));
        burns.addStep(new EmergencyStep(3, "Remove clothing and jewelry near burn, unless stuck to skin.", "ಚರ್ಮಕ್ಕೆ ಅಂಟಿಕೊಂಡಿಲ್ಲದ ಹೊರತು ಬಟ್ಟೆ ಮತ್ತು ಆಭರಣ ತೆಗೆಯಿರಿ."));
        burns.addStep(new EmergencyStep(4, "Cover with clean non-fluffy material or cling film.", "ಸ್ವಚ್ಛ ಮತ್ತು ಮೃದುವಲ್ಲದ ಬಟ್ಟೆಯಿಂದ ಮುಚ್ಚಿ."));
        burns.addStep(new EmergencyStep(5, "Seek medical help for large/deep burns. Call 108.", "ದೊಡ್ಡ/ಆಳ ಸುಟ್ಟ ಗಾಯಗಳಿಗೆ ವೈದ್ಯಕೀಯ ಸಹಾಯ ಪಡೆಯಿರಿ."));
        burns.addDo("Cool with running water");
        burns.addDo("Cover loosely");
        burns.addDo("Seek medical help");
        burns.addDont("DO NOT use ice");
        burns.addDont("DO NOT apply butter or toothpaste");
        burns.addDont("DO NOT burst blisters");
        burns.addDont("DO NOT remove stuck clothing");
        emergencyMap.put(4, burns);

        // 5. Fracture
        EmergencyItem fracture = new EmergencyItem(5, "Fracture", "ಮೂಳೆ ಮುರಿತ", R.drawable.ic_fracture, "#2980B9");
        fracture.addStep(new EmergencyStep(1, "Do not move the injured person unless in immediate danger.", "ತಕ್ಷಣದ ಅಪಾಯವಿಲ್ಲದ ಹೊರತು ಗಾಯಾಳುವನ್ನು ಚಲಿಸಬೇಡಿ."));
        fracture.addStep(new EmergencyStep(2, "Stop any bleeding by applying gentle pressure with clean cloth.", "ಸ್ವಚ್ಛ ಬಟ್ಟೆಯಿಂದ ಮೃದುವಾಗಿ ಒತ್ತಿ ರಕ್ತಸ್ರಾವ ನಿಲ್ಲಿಸಿ."));
        fracture.addStep(new EmergencyStep(3, "Immobilize the injured area with a makeshift splint (straight sticks, rolled newspaper).", "ನೇರ ಕೋಲು ಅಥವಾ ಸುರುಳಿ ಮಾಡಿದ ಪತ್ರಿಕೆಯಿಂದ ಸ್ಪ್ಲಿಂಟ್ ಮಾಡಿ."));
        fracture.addStep(new EmergencyStep(4, "Apply ice pack wrapped in cloth to reduce swelling.", "ಊತ ಕಡಿಮೆ ಮಾಡಲು ಬಟ್ಟೆಯಲ್ಲಿ ಸುತ್ತಿದ ಐಸ್ ಪ್ಯಾಕ್ ಇರಿಸಿ."));
        fracture.addStep(new EmergencyStep(5, "Take to hospital for X-ray and proper treatment.", "X-ರೇ ಮತ್ತು ಸರಿಯಾದ ಚಿಕಿತ್ಸೆಗಾಗಿ ಆಸ್ಪತ್ರೆಗೆ ಕರೆದೊಯ್ಯಿರಿ."));
        fracture.addDo("Immobilize the bone");
        fracture.addDo("Apply ice wrapped in cloth");
        fracture.addDo("Go to hospital");
        fracture.addDont("DO NOT try to straighten");
        fracture.addDont("DO NOT move unnecessarily");
        fracture.addDont("DO NOT ignore pain");
        emergencyMap.put(5, fracture);

        // 6. Drowning
        EmergencyItem drowning = new EmergencyItem(6, "Drowning", "ಮುಳುಗುವಿಕೆ", R.drawable.ic_drowning, "#1ABC9C");
        drowning.addStep(new EmergencyStep(1, "Call 108. Do NOT jump in unless trained – throw a rope or object.", "108 ಕರೆ ಮಾಡಿ. ತರಬೇತಿ ಇಲ್ಲದ ಹೊರತು ಜಿಗಿಯಬೇಡಿ – ಹಗ್ಗ ಎಸೆಯಿರಿ."));
        drowning.addStep(new EmergencyStep(2, "Once out of water, check responsiveness and breathing.", "ನೀರಿನಿಂದ ಹೊರಗೆ ತಂದ ನಂತರ ಪ್ರತಿಕ್ರಿಯೆ ಮತ್ತು ಉಸಿರನ್ನು ಪರಿಶೀಲಿಸಿ."));
        drowning.addStep(new EmergencyStep(3, "If not breathing, begin CPR immediately – 30 compressions, 2 breaths.", "ಉಸಿರಾಡದಿದ್ದರೆ, ತಕ್ಷಣ CPR ಪ್ರಾರಂಭಿಸಿ – 30 ಒತ್ತಡ, 2 ಉಸಿರು."));
        drowning.addStep(new EmergencyStep(4, "Turn victim on their side to drain water if breathing resumes.", "ಉಸಿರಾಟ ಮರಳಿದರೆ ನೀರು ಹರಿಯಲು ಪಕ್ಕಕ್ಕೆ ತಿರುಗಿಸಿ."));
        drowning.addStep(new EmergencyStep(5, "Keep warm and get to hospital even if they seem recovered.", "ಚೇತರಿಸಿದಂತೆ ಕಾಣಿಸಿದರೂ ಬೆಚ್ಚಗಿರಿಸಿ ಮತ್ತು ಆಸ್ಪತ್ರೆಗೆ ಕರೆದೊಯ್ಯಿರಿ."));
        drowning.addDo("Call 108 first");
        drowning.addDo("Perform CPR");
        drowning.addDo("Keep victim warm");
        drowning.addDont("DO NOT enter water untrained");
        drowning.addDont("DO NOT try to drain water by shaking");
        emergencyMap.put(6, drowning);

        // 7. Electric Shock
        EmergencyItem electricShock = new EmergencyItem(7, "Electric Shock", "ವಿದ್ಯುತ್ ಶಾಕ್", R.drawable.ic_electric, "#F39C12");
        electricShock.addStep(new EmergencyStep(1, "Turn OFF the power source first. Do NOT touch the victim while current is active.", "ಮೊದಲು ವಿದ್ಯುತ್ ಆಫ್ ಮಾಡಿ. ಕರೆಂಟ್ ಇರುವಾಗ ಸ್ಪರ್ಶಿಸಬೇಡಿ."));
        electricShock.addStep(new EmergencyStep(2, "Use dry wood, rubber gloves, or dry cloth to push victim away from source.", "ಒಣ ಮರ ಅಥವಾ ರಬ್ಬರ್ ಗ್ಲೌಸ್ ಬಳಸಿ ಸಂತ್ರಸ್ತರನ್ನು ದೂರ ಸರಿಸಿ."));
        electricShock.addStep(new EmergencyStep(3, "Check breathing. Begin CPR if not breathing.", "ಉಸಿರಾಟ ಪರಿಶೀಲಿಸಿ. ಉಸಿರಾಡದಿದ್ದರೆ CPR ಆರಂಭಿಸಿ."));
        electricShock.addStep(new EmergencyStep(4, "Cover any burns with dry, sterile dressing.", "ಸುಟ್ಟ ಗಾಯಗಳನ್ನು ಒಣ, ಶುದ್ಧ ಬ್ಯಾಂಡೇಜ್‌ನಿಂದ ಮುಚ್ಚಿ."));
        electricShock.addStep(new EmergencyStep(5, "Call 108 – all electric shock victims need hospital evaluation.", "108 ಕರೆ ಮಾಡಿ – ಎಲ್ಲಾ ವಿದ್ಯುತ್ ಶಾಕ್ ಸಂತ್ರಸ್ತರಿಗೆ ಆಸ್ಪತ್ರೆ ಮೌಲ್ಯಮಾಪನ ಅಗತ್ಯ."));
        electricShock.addDo("Turn power off first");
        electricShock.addDo("Use insulating material");
        electricShock.addDo("Do CPR if needed");
        electricShock.addDont("DO NOT touch with bare hands");
        electricShock.addDont("DO NOT use wet objects");
        emergencyMap.put(7, electricShock);

        // 8. Seizure / Epilepsy
        EmergencyItem seizure = new EmergencyItem(8, "Seizure", "ಅಪಸ್ಮಾರ / ಫಿಟ್ಸ್", R.drawable.ic_seizure, "#9B59B6");
        seizure.addStep(new EmergencyStep(1, "Stay calm. Note the time the seizure starts.", "ಶಾಂತವಾಗಿರಿ. ಫಿಟ್ ಪ್ರಾರಂಭವಾದ ಸಮಯ ಗಮನಿಸಿ."));
        seizure.addStep(new EmergencyStep(2, "Clear the area of hard or sharp objects around the person.", "ವ್ಯಕ್ತಿಯ ಸುತ್ತ ಗಡಸು ಅಥವಾ ಚೂಪಾದ ವಸ್ತುಗಳನ್ನು ಸರಿಸಿ."));
        seizure.addStep(new EmergencyStep(3, "Cushion their head. Loosen tight clothing around neck.", "ತಲೆಯನ್ನು ಮೃದುವಾಗಿ ಆಧರಿಸಿ. ಕತ್ತಿನ ಬಿಗಿ ಬಟ್ಟೆ ಸಡಿಲಿಸಿ."));
        seizure.addStep(new EmergencyStep(4, "After seizure, turn them on their side (recovery position).", "ಫಿಟ್ ನಂತರ ಪಕ್ಕಕ್ಕೆ ತಿರುಗಿಸಿ (ರಿಕವರಿ ಸ್ಥಿತಿ)."));
        seizure.addStep(new EmergencyStep(5, "Call 108 if seizure lasts over 5 minutes or person doesn't recover.", "ಫಿಟ್ 5 ನಿಮಿಷಕ್ಕಿಂತ ಹೆಚ್ಚು ಇದ್ದರೆ ಅಥವಾ ಚೇತರಿಕೆ ಆಗದಿದ್ದರೆ 108 ಕರೆ ಮಾಡಿ."));
        seizure.addDo("Note seizure duration");
        seizure.addDo("Protect from injury");
        seizure.addDo("Recovery position after");
        seizure.addDont("DO NOT restrain movements");
        seizure.addDont("DO NOT put anything in mouth");
        seizure.addDont("DO NOT give water during seizure");
        emergencyMap.put(8, seizure);

        // 9. Bleeding
        EmergencyItem bleeding = new EmergencyItem(9, "Severe Bleeding", "ತೀವ್ರ ರಕ್ತಸ್ರಾವ", R.drawable.ic_bleeding, "#C0392B");
        bleeding.addStep(new EmergencyStep(1, "Wear gloves if available. Apply firm pressure with clean cloth.", "ಗ್ಲೌಸ್ ಧರಿಸಿ. ಸ್ವಚ್ಛ ಬಟ್ಟೆಯಿಂದ ದೃಢವಾಗಿ ಒತ್ತಿ ಹಿಡಿಯಿರಿ."));
        bleeding.addStep(new EmergencyStep(2, "Maintain pressure for at least 10 minutes without peeking.", "ಕನಿಷ್ಠ 10 ನಿಮಿಷ ಒತ್ತಡ ಬಿಡದೆ ಮುಂದುವರಿಸಿ."));
        bleeding.addStep(new EmergencyStep(3, "Raise the injured limb above heart level if possible.", "ಸಾಧ್ಯವಾದರೆ ಗಾಯಗೊಂಡ ಅಂಗವನ್ನು ಹೃದಯ ಮಟ್ಟಕ್ಕಿಂತ ಮೇಲೆ ಎತ್ತಿ ಹಿಡಿಯಿರಿ."));
        bleeding.addStep(new EmergencyStep(4, "If cloth soaks through, add more on top – don't remove.", "ಬಟ್ಟೆ ತೋಯ್ದರೆ ಮೇಲೆ ಮತ್ತೊಂದು ಸೇರಿಸಿ – ತೆಗೆಯಬೇಡಿ."));
        bleeding.addStep(new EmergencyStep(5, "Call 108 for heavy bleeding. Keep victim calm and warm.", "ತೀವ್ರ ರಕ್ತಸ್ರಾವಕ್ಕೆ 108 ಕರೆ ಮಾಡಿ. ಸಂತ್ರಸ್ತರನ್ನು ಶಾಂತ ಮತ್ತು ಬೆಚ್ಚಗಿರಿಸಿ."));
        bleeding.addDo("Apply direct pressure");
        bleeding.addDo("Elevate the wound");
        bleeding.addDo("Use clean material");
        bleeding.addDont("DO NOT remove pressure");
        bleeding.addDont("DO NOT remove embedded objects");
        bleeding.addDont("DO NOT use tourniquet unnecessarily");
        emergencyMap.put(9, bleeding);

        // 10. Fainting
        EmergencyItem fainting = new EmergencyItem(10, "Fainting", "ಮೂರ್ಛೆ", R.drawable.ic_fainting, "#27AE60");
        fainting.addStep(new EmergencyStep(1, "Lay the person flat on their back. Raise legs 12 inches if possible.", "ವ್ಯಕ್ತಿಯನ್ನು ಬೆನ್ನ ಮೇಲೆ ಮಲಗಿಸಿ. ಸಾಧ್ಯವಾದರೆ ಕಾಲುಗಳನ್ನು 12 ಇಂಚು ಎತ್ತಿ ಇರಿಸಿ."));
        fainting.addStep(new EmergencyStep(2, "Loosen tight clothing around neck and waist.", "ಕತ್ತು ಮತ್ತು ಸೊಂಟದ ಬಿಗಿ ಬಟ್ಟೆ ಸಡಿಲಿಸಿ."));
        fainting.addStep(new EmergencyStep(3, "Check breathing. If not breathing, start CPR.", "ಉಸಿರಾಟ ಪರಿಶೀಲಿಸಿ. ಉಸಿರಾಡದಿದ್ದರೆ CPR ಪ್ರಾರಂಭಿಸಿ."));
        fainting.addStep(new EmergencyStep(4, "Fan them and give fresh air. Don't crowd around them.", "ಗಾಳಿ ಹಾಕಿ ಮತ್ತು ತಾಜಾ ಗಾಳಿ ಕೊಡಿ. ಸುತ್ತ ಜನ ಸೇರಬೇಡಿ."));
        fainting.addStep(new EmergencyStep(5, "Once conscious, help sit up slowly. Give water if fully alert.", "ಪ್ರಜ್ಞೆ ಬಂದ ನಂತರ ನಿಧಾನವಾಗಿ ಕೂಡಿಸಿ. ಸಂಪೂರ್ಣ ಎಚ್ಚರವಿದ್ದರೆ ನೀರು ಕೊಡಿ."));
        fainting.addDo("Lie them down, raise legs");
        fainting.addDo("Give fresh air");
        fainting.addDo("Check breathing");
        fainting.addDont("DO NOT give water while unconscious");
        fainting.addDont("DO NOT crowd around");
        fainting.addDont("DO NOT splash cold water on face");
        emergencyMap.put(10, fainting);

        // 11. Diabetic Emergency
        EmergencyItem diabetes = new EmergencyItem(11, "Diabetic Emergency", "ಮಧುಮೇಹ ತುರ್ತು", R.drawable.ic_diabetes, "#3498DB");
        diabetes.addStep(new EmergencyStep(1, "If conscious and can swallow, give sugary food/drink (glucose, juice, sugar water).", "ಪ್ರಜ್ಞಾವಂತರಾಗಿ ನುಂಗಬಹುದಾದರೆ, ಸಕ್ಕರೆ ಆಹಾರ/ಪಾನೀಯ ಕೊಡಿ."));
        diabetes.addStep(new EmergencyStep(2, "Have them rest sitting down comfortably.", "ಆರಾಮದಾಯಕವಾಗಿ ಕೂಡಿಸಿ ವಿಶ್ರಾಂತಿ ತೆಗೆದುಕೊಳ್ಳಲು ಹೇಳಿ."));
        diabetes.addStep(new EmergencyStep(3, "Check if they carry diabetes medication.", "ಅವರ ಬಳಿ ಮಧುಮೇಹ ಔಷಧ ಇದೆಯೇ ಎಂದು ಪರಿಶೀಲಿಸಿ."));
        diabetes.addStep(new EmergencyStep(4, "Symptoms should improve in 15 minutes. If not, call 108.", "ಲಕ್ಷಣಗಳು 15 ನಿಮಿಷದಲ್ಲಿ ಸುಧಾರಿಸಬೇಕು. ಆಗದಿದ್ದರೆ 108 ಕರೆ ಮಾಡಿ."));
        diabetes.addStep(new EmergencyStep(5, "If unconscious, place in recovery position and call 108 immediately.", "ಪ್ರಜ್ಞಾಹೀನರಾದರೆ ರಿಕವರಿ ಸ್ಥಿತಿಯಲ್ಲಿ ಇರಿಸಿ ಮತ್ತು 108 ಕರೆ ಮಾಡಿ."));
        diabetes.addDo("Give sugar if conscious");
        diabetes.addDo("Keep calm");
        diabetes.addDo("Call 108 if no improvement");
        diabetes.addDont("DO NOT give sugar if unconscious");
        diabetes.addDont("DO NOT leave alone");
        emergencyMap.put(11, diabetes);

        // 12. Heatstroke
        EmergencyItem heatstroke = new EmergencyItem(12, "Heatstroke", "ಶಾಖ ಪ್ರಕೋಪ", R.drawable.ic_heat, "#E74C3C");
        heatstroke.addStep(new EmergencyStep(1, "Move person to cool, shady area immediately.", "ವ್ಯಕ್ತಿಯನ್ನು ತಕ್ಷಣ ತಂಪಾದ, ನೆರಳಿನ ಸ್ಥಳಕ್ಕೆ ಸ್ಥಳಾಂತರಿಸಿ."));
        heatstroke.addStep(new EmergencyStep(2, "Remove excess clothing and fan continuously.", "ಹೆಚ್ಚುವರಿ ಬಟ್ಟೆ ತೆಗೆದು ನಿರಂತರ ಗಾಳಿ ಹಾಕಿ."));
        heatstroke.addStep(new EmergencyStep(3, "Apply cool water to skin, especially neck, armpits, groin.", "ತ್ವಚೆಗೆ ತಂಪು ನೀರು ಹಚ್ಚಿ, ವಿಶೇಷವಾಗಿ ಕತ್ತು, ಕಂಕುಳು, ತೊಡೆ ಸಂದಿಗೆ."));
        heatstroke.addStep(new EmergencyStep(4, "Give cool water to drink if conscious and can swallow.", "ಪ್ರಜ್ಞಾವಂತರಾಗಿ ನುಂಗಬಹುದಾದರೆ ತಂಪು ನೀರು ಕೊಡಿ."));
        heatstroke.addStep(new EmergencyStep(5, "Call 108 – heatstroke is life-threatening.", "108 ಕರೆ ಮಾಡಿ – ಶಾಖ ಪ್ರಕೋಪ ಮಾರಕ."));
        heatstroke.addDo("Cool body immediately");
        heatstroke.addDo("Move to shade");
        heatstroke.addDo("Hydrate if conscious");
        heatstroke.addDont("DO NOT give ice-cold water to drink");
        heatstroke.addDont("DO NOT leave in sun");
        emergencyMap.put(12, heatstroke);

        // 13. Allergic Reaction
        EmergencyItem allergy = new EmergencyItem(13, "Allergic Reaction", "ಅಲರ್ಜಿ ಪ್ರತಿಕ್ರಿಯೆ", R.drawable.ic_allergy, "#E67E22");
        allergy.addStep(new EmergencyStep(1, "Identify and remove the allergen source if possible.", "ಸಾಧ್ಯವಾದರೆ ಅಲರ್ಜಿ ಮೂಲ ಗುರುತಿಸಿ ತೆಗೆಯಿರಿ."));
        allergy.addStep(new EmergencyStep(2, "For mild reactions, give antihistamine if available.", "ಸೌಮ್ಯ ಪ್ರತಿಕ್ರಿಯೆಗೆ ಆಂಟಿಹಿಸ್ಟಮಿನ್ ಲಭ್ಯವಿದ್ದರೆ ಕೊಡಿ."));
        allergy.addStep(new EmergencyStep(3, "For severe reaction (anaphylaxis): use EpiPen if available.", "ತೀವ್ರ ಪ್ರತಿಕ್ರಿಯೆಗೆ (ಅನಾಫಿಲ್ಯಾಕ್ಸಿಸ್): ಎಪಿಪೆನ್ ಇದ್ದರೆ ಬಳಸಿ."));
        allergy.addStep(new EmergencyStep(4, "Have person sit up if breathing difficult, lie down if dizzy.", "ಉಸಿರಾಡಲು ಕಷ್ಟವಾದರೆ ಕೂಡಿಸಿ, ತಲೆ ತಿರುಗಿದರೆ ಮಲಗಿಸಿ."));
        allergy.addStep(new EmergencyStep(5, "Call 108 for all severe allergic reactions.", "ಎಲ್ಲಾ ತೀವ್ರ ಅಲರ್ಜಿ ಪ್ರತಿಕ್ರಿಯೆಗಳಿಗೆ 108 ಕರೆ ಮಾಡಿ."));
        allergy.addDo("Identify the allergen");
        allergy.addDo("Use EpiPen for anaphylaxis");
        allergy.addDo("Call 108 for severe cases");
        allergy.addDont("DO NOT ignore swelling of throat");
        allergy.addDont("DO NOT re-expose to allergen");
        emergencyMap.put(13, allergy);

        // 14. Eye Injury
        EmergencyItem eyeInjury = new EmergencyItem(14, "Eye Injury", "ಕಣ್ಣಿನ ಗಾಯ", R.drawable.ic_eye, "#16A085");
        eyeInjury.addStep(new EmergencyStep(1, "Do NOT rub the eye.", "ಕಣ್ಣನ್ನು ತಿಕ್ಕಬೇಡಿ."));
        eyeInjury.addStep(new EmergencyStep(2, "For chemical splash: flush eye with clean water for 15–20 minutes.", "ರಾಸಾಯನಿಕ ಸಿಡಿತಕ್ಕೆ: 15-20 ನಿಮಿಷ ಸ್ವಚ್ಛ ನೀರಿನಿಂದ ಕಣ್ಣು ತೊಳೆಯಿರಿ."));
        eyeInjury.addStep(new EmergencyStep(3, "For foreign body: blink repeatedly or rinse with clean water.", "ಅನ್ಯ ವಸ್ತುವಿಗೆ: ಪದೇ ಪದೇ ರೆಪ್ಪೆ ಬಡಿಯಿರಿ ಅಥವಾ ಸ್ವಚ್ಛ ನೀರಿನಿಂದ ತೊಳೆಯಿರಿ."));
        eyeInjury.addStep(new EmergencyStep(4, "Cover eye loosely with clean pad if pain is severe.", "ನೋವು ತೀವ್ರವಾದರೆ ಸ್ವಚ್ಛ ಪ್ಯಾಡ್‌ನಿಂದ ಮೃದುವಾಗಿ ಮುಚ್ಚಿ."));
        eyeInjury.addStep(new EmergencyStep(5, "See a doctor or go to hospital eye department.", "ವೈದ್ಯರನ್ನು ಭೇಟಿ ಮಾಡಿ ಅಥವಾ ಆಸ್ಪತ್ರೆ ಕಣ್ಣಿನ ವಿಭಾಗಕ್ಕೆ ಹೋಗಿ."));
        eyeInjury.addDo("Flush with water for chemicals");
        eyeInjury.addDo("See eye doctor");
        eyeInjury.addDont("DO NOT rub the eye");
        eyeInjury.addDont("DO NOT try to remove embedded objects");
        emergencyMap.put(14, eyeInjury);

        // 15. Dog Bite
        EmergencyItem dogBite = new EmergencyItem(15, "Dog Bite", "ನಾಯಿ ಕಡಿತ", R.drawable.ic_dog, "#7F8C8D");
        dogBite.addStep(new EmergencyStep(1, "Move away from the dog safely.", "ನಾಯಿಯಿಂದ ಸುರಕ್ಷಿತವಾಗಿ ದೂರ ಸರಿಯಿರಿ."));
        dogBite.addStep(new EmergencyStep(2, "Wash wound thoroughly with soap and water for 10 minutes.", "ಗಾಯವನ್ನು ಸಾಬೂನು ಮತ್ತು ನೀರಿನಿಂದ 10 ನಿಮಿಷ ಚೆನ್ನಾಗಿ ತೊಳೆಯಿರಿ."));
        dogBite.addStep(new EmergencyStep(3, "Apply antiseptic and cover with clean bandage.", "ಆಂಟಿಸೆಪ್ಟಿಕ್ ಹಚ್ಚಿ ಮತ್ತು ಸ್ವಚ್ಛ ಬ್ಯಾಂಡೇಜ್‌ನಿಂದ ಮುಚ್ಚಿ."));
        dogBite.addStep(new EmergencyStep(4, "Go to hospital immediately for anti-rabies vaccination.", "ಆಂಟಿ-ರೇಬೀಸ್ ಲಸಿಕೆಗಾಗಿ ತಕ್ಷಣ ಆಸ್ಪತ್ರೆಗೆ ಹೋಗಿ."));
        dogBite.addStep(new EmergencyStep(5, "Note vaccination status of the dog if known.", "ನಾಯಿಯ ಲಸಿಕೆ ಸ್ಥಿತಿ ತಿಳಿದಿದ್ದರೆ ಗಮನಿಸಿ."));
        dogBite.addDo("Wash wound immediately");
        dogBite.addDo("Get anti-rabies vaccine");
        dogBite.addDo("Report the bite");
        dogBite.addDont("DO NOT ignore even minor bites");
        dogBite.addDont("DO NOT apply chilli or lime");
        emergencyMap.put(15, dogBite);

        // 16. Nose Bleed
        EmergencyItem noseBleed = new EmergencyItem(16, "Nose Bleed", "ಮೂಗಿನ ರಕ್ತಸ್ರಾವ", R.drawable.ic_nose, "#E74C3C");
        noseBleed.addStep(new EmergencyStep(1, "Sit upright and lean slightly forward.", "똑바로 ಕೂಡಿ ಸ್ವಲ್ಪ ಮುಂದೆ ಬಾಗಿ."));
        noseBleed.addStep(new EmergencyStep(2, "Pinch the soft part of nose (below bony bridge) firmly.", "ಮೂಗಿನ ಮೃದು ಭಾಗವನ್ನು ದೃಢವಾಗಿ ಚಿವುಟಿ ಹಿಡಿಯಿರಿ."));
        noseBleed.addStep(new EmergencyStep(3, "Breathe through mouth. Hold for 10–15 minutes.", "ಬಾಯಿಯಿಂದ ಉಸಿರಾಡಿ. 10-15 ನಿಮಿಷ ಹಿಡಿಯಿರಿ."));
        noseBleed.addStep(new EmergencyStep(4, "Apply cold pack on nose bridge to help constrict vessels.", "ನಾಳಗಳನ್ನು ಸಂಕುಚಿತಗೊಳಿಸಲು ಮೂಗಿನ ಸೇತುವೆಯ ಮೇಲೆ ಕೋಲ್ಡ್ ಪ್ಯಾಕ್ ಹಾಕಿ."));
        noseBleed.addStep(new EmergencyStep(5, "Seek medical help if bleeding continues beyond 20 minutes.", "20 ನಿಮಿಷಕ್ಕಿಂತ ಹೆಚ್ಚು ರಕ್ತಸ್ರಾವ ಮುಂದುವರಿದರೆ ವೈದ್ಯಕೀಯ ಸಹಾಯ ಪಡೆಯಿರಿ."));
        noseBleed.addDo("Sit up and lean forward");
        noseBleed.addDo("Pinch nose and breathe through mouth");
        noseBleed.addDo("Apply cold compress");
        noseBleed.addDont("DO NOT tilt head back");
        noseBleed.addDont("DO NOT pack nose tightly");
        emergencyMap.put(16, noseBleed);

        // 17. Poisoning
        EmergencyItem poisoning = new EmergencyItem(17, "Poisoning", "ವಿಷ ಸೇವನೆ", R.drawable.ic_poison, "#8E44AD");
        poisoning.addStep(new EmergencyStep(1, "Call 108 or Poison Control. Try to identify the substance.", "108 ಕರೆ ಮಾಡಿ. ವಿಷ ಯಾವುದು ಎಂದು ತಿಳಿದುಕೊಳ್ಳಲು ಪ್ರಯತ್ನಿಸಿ."));
        poisoning.addStep(new EmergencyStep(2, "If conscious, do NOT give anything to eat or drink.", "ಪ್ರಜ್ಞಾವಂತರಾಗಿದ್ದರೂ ತಿನ್ನಲು ಅಥವಾ ಕುಡಿಯಲು ಏನೂ ಕೊಡಬೇಡಿ."));
        poisoning.addStep(new EmergencyStep(3, "If skin exposure, remove contaminated clothing and rinse skin.", "ತ್ವಚೆಗೆ ಸಂಪರ್ಕವಾದರೆ, ಮಲಿನ ಬಟ್ಟೆ ತೆಗೆದು ತ್ವಚೆ ತೊಳೆಯಿರಿ."));
        poisoning.addStep(new EmergencyStep(4, "Keep the person awake and calm. Monitor breathing.", "ವ್ಯಕ್ತಿಯನ್ನು ಎಚ್ಚರ ಮತ್ತು ಶಾಂತವಾಗಿ ಇರಿಸಿ. ಉಸಿರಾಟ ಮೇಲ್ವಿಚಾರಣೆ ಮಾಡಿ."));
        poisoning.addStep(new EmergencyStep(5, "Take packaging of poison to hospital.", "ವಿಷದ ಪ್ಯಾಕೇಜಿಂಗ್ ಅನ್ನು ಆಸ್ಪತ್ರೆಗೆ ತೆಗೆದುಕೊಳ್ಳಿ."));
        poisoning.addDo("Call 108 immediately");
        poisoning.addDo("Identify the substance");
        poisoning.addDo("Monitor breathing");
        poisoning.addDont("DO NOT induce vomiting unless told by doctor");
        poisoning.addDont("DO NOT give milk or food");
        emergencyMap.put(17, poisoning);

        // 18. Stroke
        EmergencyItem stroke = new EmergencyItem(18, "Stroke", "ಪಾರ್ಶ್ವವಾಯು", R.drawable.ic_stroke, "#2C3E50");
        stroke.addStep(new EmergencyStep(1, "Use FAST test: Face drooping, Arm weakness, Speech difficulty, Time to call 108.", "FAST ಪರೀಕ್ಷೆ ಬಳಸಿ: ಮುಖ ಬಾಗುವಿಕೆ, ತೋಳು ದೌರ್ಬಲ್ಯ, ಮಾತು ತೊಂದರೆ, ಸಮಯ: 108."));
        stroke.addStep(new EmergencyStep(2, "Call 108 immediately – every minute matters in stroke.", "ತಕ್ಷಣ 108 ಕರೆ ಮಾಡಿ – ಪ್ರತಿ ನಿಮಿಷವೂ ಮುಖ್ಯ."));
        stroke.addStep(new EmergencyStep(3, "Keep the person calm and comfortable. Note onset time.", "ವ್ಯಕ್ತಿಯನ್ನು ಶಾಂತ ಮತ್ತು ಆರಾಮದಾಯಕವಾಗಿ ಇರಿಸಿ. ಆರಂಭದ ಸಮಯ ಗಮನಿಸಿ."));
        stroke.addStep(new EmergencyStep(4, "Do not give food, water, or medication.", "ಆಹಾರ, ನೀರು ಅಥವಾ ಔಷಧ ಕೊಡಬೇಡಿ."));
        stroke.addStep(new EmergencyStep(5, "If unconscious and breathing, place in recovery position.", "ಪ್ರಜ್ಞಾಹೀನ ಮತ್ತು ಉಸಿರಾಡುತ್ತಿದ್ದರೆ ರಿಕವರಿ ಸ್ಥಿತಿಯಲ್ಲಿ ಇರಿಸಿ."));
        stroke.addDo("Use FAST to identify");
        stroke.addDo("Call 108 immediately");
        stroke.addDo("Note time of onset");
        stroke.addDont("DO NOT give anything by mouth");
        stroke.addDont("DO NOT ignore symptoms");
        emergencyMap.put(18, stroke);

        // 19. Spinal Injury
        EmergencyItem spinal = new EmergencyItem(19, "Spinal Injury", "ಬೆನ್ನೆಲುಬಿನ ಗಾಯ", R.drawable.ic_spine, "#34495E");
        spinal.addStep(new EmergencyStep(1, "Do NOT move the person unless in immediate life-threatening danger.", "ತಕ್ಷಣದ ಅಪಾಯ ಇಲ್ಲದ ಹೊರತು ವ್ಯಕ್ತಿಯನ್ನು ಚಲಿಸಬೇಡಿ."));
        spinal.addStep(new EmergencyStep(2, "Call 108 immediately.", "ತಕ್ಷಣ 108 ಕರೆ ಮಾಡಿ."));
        spinal.addStep(new EmergencyStep(3, "Keep head, neck, and back in alignment. Support without moving.", "ತಲೆ, ಕತ್ತು, ಮತ್ತು ಬೆನ್ನನ್ನು ಸಮರೇಖೆಯಲ್ಲಿ ಇರಿಸಿ."));
        spinal.addStep(new EmergencyStep(4, "Encourage person to remain still. Reassure them.", "ಅಲ್ಲಾಡದಂತೆ ಉಳಿಯಲು ಹೇಳಿ. ಸಮಾಧಾನ ಪಡಿಸಿ."));
        spinal.addStep(new EmergencyStep(5, "Monitor breathing until help arrives.", "ಸಹಾಯ ಬರುವವರೆಗೆ ಉಸಿರಾಟ ಮೇಲ್ವಿಚಾರಣೆ ಮಾಡಿ."));
        spinal.addDo("Keep person still");
        spinal.addDo("Call 108 immediately");
        spinal.addDo("Support head and neck");
        spinal.addDont("DO NOT move or twist the spine");
        spinal.addDont("DO NOT remove helmet if wearing");
        emergencyMap.put(19, spinal);

        // 20. Childbirth Emergency
        EmergencyItem childbirth = new EmergencyItem(20, "Emergency Childbirth", "ತುರ್ತು ಹೆರಿಗೆ", R.drawable.ic_baby, "#E91E63");
        childbirth.addStep(new EmergencyStep(1, "Call 108 immediately.", "ತಕ್ಷಣ 108 ಕರೆ ಮಾಡಿ."));
        childbirth.addStep(new EmergencyStep(2, "Help mother to a clean, comfortable lying position.", "ತಾಯಿಯನ್ನು ಸ್ವಚ್ಛ, ಆರಾಮದಾಯಕ ಮಲಗುವ ಸ್ಥಿತಿಗೆ ಸಹಾಯ ಮಾಡಿ."));
        childbirth.addStep(new EmergencyStep(3, "Encourage mother to breathe deeply and push with contractions.", "ಆಳವಾಗಿ ಉಸಿರಾಡಲು ಮತ್ತು ನೋವಿನೊಂದಿಗೆ ತಳ್ಳಲು ಹೇಳಿ."));
        childbirth.addStep(new EmergencyStep(4, "As baby emerges, support head gently. Do not pull.", "ಮಗು ಹೊರಬರುವಾಗ ತಲೆಯನ್ನು ಮೃದುವಾಗಿ ಆಧರಿಸಿ. ಎಳೆಯಬೇಡಿ."));
        childbirth.addStep(new EmergencyStep(5, "Keep baby warm. Do NOT cut cord – wait for medical help.", "ಮಗುವನ್ನು ಬೆಚ್ಚಗಿರಿಸಿ. ಹೊಕ್ಕಳ ಬಳ್ಳಿ ಕತ್ತರಿಸಬೇಡಿ – ವೈದ್ಯಕೀಯ ಸಹಾಯಕ್ಕಾಗಿ ಕಾಯಿರಿ."));
        childbirth.addDo("Call 108 immediately");
        childbirth.addDo("Keep mother and baby warm");
        childbirth.addDo("Support baby's head");
        childbirth.addDont("DO NOT cut the cord");
        childbirth.addDont("DO NOT leave mother alone");
        emergencyMap.put(20, childbirth);
    }

    public static List<EmergencyItem> getAllEmergencies() {
        List<EmergencyItem> list = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            if (emergencyMap.containsKey(i)) {
                list.add(emergencyMap.get(i));
            }
        }
        return list;
    }

    public static EmergencyItem getById(int id) {
        return emergencyMap.get(id);
    }
}
