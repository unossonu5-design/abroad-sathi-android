package com.abroadsathi.app.data

data class ChecklistDoc(
    val id: String,
    val categoryNe: String,
    val categoryEn: String,
    val titleNe: String,
    val titleEn: String,
    val tipNe: String,
    val tipEn: String
)

data class ConsultantProfile(
    val id: String,
    val name: String,
    val city: String,
    val verified: Boolean,
    val avgRating: Double,
    val reviewCount: Int,
    val feesRating: Double,
    val refundRating: Double,
    val docsRating: Double,
    val responseRating: Double,
    val honestyRating: Double,
    val medianFeeNPR: Int,
    val sampleReviews: List<StudentReview>
)

data class StudentReview(
    val id: String,
    val intake: String,
    val school: String,
    val outcomeNe: String,
    val outcomeEn: String,
    val verifiedProof: Boolean,
    val feePaidNPR: Int,
    val comment: String,
    val consultantReply: String? = null
)

data class FaqItem(
    val id: String,
    val qNe: String,
    val qEn: String,
    val aNe: String,
    val aEn: String
)

object SampleData {
    val checklistDocs = listOf(
        ChecklistDoc("passport", "व्यक्तिगत", "Personal", "राहदानी (Passport) — ६ महिना म्याद", "Passport — valid 6+ months", "School/Embassy अनुसार जाँच गर्नुहोस्", "Verify with school/embassy"),
        ChecklistDoc("photos", "व्यक्तिगत", "Personal", "पासपोर्ट साइज फोटो (सेतो ब्याकग्राउन्ड)", "Passport photos (white background)", "३ महिनाभित्र खिचेको ४×३ सेमी", "4x3 cm taken within 3 months"),
        ChecklistDoc("medical", "व्यक्तिगत", "Personal", "स्वास्थ्य परीक्षण प्रतिवेदन (TB/X-Ray)", "Medical report (TB / Chest X-Ray)", "जापान सरकारको नियम अनुसार", "Per Japan immigration rules"),
        ChecklistDoc("academic", "शैक्षिक", "Academic", "शैक्षिक प्रमाणपत्र (SEE, +2 Transcript)", "Academic certificates (SEE, +2 Transcript)", "मूल प्रमाणपत्र र प्रमाणित प्रतिलिपि", "Keep originals and attested copies"),
        ChecklistDoc("language", "शैक्षिक", "Academic", "भाषा प्रमाणपत्र (JLPT N5 / NAT 5Q / १५० घण्टा)", "Language cert (JLPT N5 / NAT 5Q / 150h)", "प्रायः १५० घण्टा भाषा कक्षा अनिवार्य", "150 hours Japanese class typically required"),
        ChecklistDoc("studyPlan", "शैक्षिक", "Academic", "Study Plan / Statement of Purpose", "Study Plan / Statement of Purpose", "आफ्नै स्पष्ट उद्देश्य लेख्नुहोस्", "Write honest post-study plans"),
        ChecklistDoc("bank", "आर्थिक", "Financial", "बैंक ब्यालेन्स प्रमाणपत्र (Sponsor)", "Bank balance certificate (Sponsor)", "प्रायः २०–२५ लाख बराबर", "Typically JPY 1.5M–2M equivalent"),
        ChecklistDoc("sponsor", "आर्थिक", "Financial", "Sponsor को आयस्रोत कागजात", "Sponsor income proof", "३ वर्षको बैंक स्टेटमेन्ट सहित", "Include 3-year bank statements"),
        ChecklistDoc("relationship", "आर्थिक", "Financial", "नाता प्रमाणित (वडा कार्यालय)", "Relationship certificate (Ward)", "अंग्रेजी अनुवाद सहित", "With English translation"),
        ChecklistDoc("income", "आर्थिक", "Financial", "कर चुक्ता र आय प्रमाणित", "Tax clearance & income certificate", "नक्कली कागजातले स्थायी प्रतिबन्ध लाग्छ", "Fake documents cause permanent bans"),
        ChecklistDoc("police", "कानुनी", "Legal", "प्रहरी प्रतिवेदन (Police Report)", "Police clearance report", "नेपाल प्रहरीको अनलाइन पोर्टलबाट", "Apply via Nepal Police portal"),
        ChecklistDoc("application", "कानुनी", "Legal", "School Application Form", "School Application Form", "Passport सँग मिति हुबहु मिल्नुपर्छ", "Must match passport details"),
        ChecklistDoc("coe", "कानुनी", "Legal", "COE (Certificate of Eligibility)", "COE (Certificate of Eligibility)", "जापान Immigration बाट २–३ महिनामा", "Issued by Japan Immigration in 2–3 mos"),
        ChecklistDoc("visa", "कानुनी", "Legal", "Visa Application Form (VFS/Embassy)", "Visa Application Form (VFS/Embassy)", "COE आएपछि पेश गर्ने", "Submit after COE arrives")
    )

    val consultants = listOf(
        ConsultantProfile(
            id = "c1",
            name = "Sakura Education Hub",
            city = "Kathmandu (Putalisadak)",
            verified = true,
            avgRating = 4.5,
            reviewCount = 18,
            feesRating = 4.6,
            refundRating = 4.4,
            docsRating = 4.7,
            responseRating = 4.3,
            honestyRating = 4.5,
            medianFeeNPR = 165_000,
            sampleReviews = listOf(
                StudentReview(
                    id = "r1",
                    intake = "April 2026",
                    school = "ISI Language School, Tokyo",
                    outcomeNe = "Visa लाग्यो",
                    outcomeEn = "Visa Approved",
                    verifiedProof = true,
                    feePaidNPR = 160_000,
                    comment = "Itemised receipt दिइयो र २८ घण्टाको नियम सुरुमै स्पष्ट भनियो।",
                    consultantReply = "धन्यवाद! जापानमा तपाईंको पढाइ सफल रहोस्।"
                )
            )
        ),
        ConsultantProfile(
            id = "c2",
            name = "Fuji Gateway Consultancy",
            city = "Pokhara (Chipledhunga)",
            verified = true,
            avgRating = 4.1,
            reviewCount = 11,
            feesRating = 4.0,
            refundRating = 4.2,
            docsRating = 4.3,
            responseRating = 3.9,
            honestyRating = 4.1,
            medianFeeNPR = 185_000,
            sampleReviews = listOf(
                StudentReview(
                    id = "r2",
                    intake = "October 2025",
                    school = "Osaka YMCA",
                    outcomeNe = "COE आयो",
                    outcomeEn = "COE Received",
                    verifiedProof = true,
                    feePaidNPR = 185_000,
                    comment = "Document checking राम्रो छ तर response कहिलेकाहीँ ढिलो भयो।"
                )
            )
        ),
        ConsultantProfile(
            id = "c3",
            name = "Nihon Bridge Abroad",
            city = "Chitwan (Bharatpur)",
            verified = false,
            avgRating = 3.2,
            reviewCount = 6,
            feesRating = 2.8,
            refundRating = 3.0,
            docsRating = 3.5,
            responseRating = 3.4,
            honestyRating = 3.3,
            medianFeeNPR = 240_000,
            sampleReviews = listOf(
                StudentReview(
                    id = "r3",
                    intake = "April 2025",
                    school = "Fukuoka Language Academy",
                    outcomeNe = "प्रक्रियामा छ",
                    outcomeEn = "Ongoing",
                    verifiedProof = false,
                    feePaidNPR = 250_000,
                    comment = "सुरुमा भनिएको भन्दा पछि documentation शुल्क बढी लाग्यो।"
                )
            )
        )
    )

    val faqs = listOf(
        FaqItem("cost", "जापान जान जम्मा कति खर्च लाग्छ?", "How much does going to Japan really cost?", "नेपालमा सुरुवाती खर्च करिब रु १०–१५ लाख पर्न सक्छ। जापान पुगेपछि मासिक कोठा भाडा, खाना, बीमा र पेन्सन सहित ¥१,००,०००–¥१,२०,००० खर्च हुन्छ।", "Upfront Nepal costs are roughly NPR 10–15 lakhs. Monthly living in Japan including rent, food, insurance, and pension is ¥100,000–¥120,000."),
        FaqItem("hours", "हप्ताको २८ घण्टा भन्दा बढी काम गरे के हुन्छ?", "What happens if I work over 28 hours/week?", "यो गैरकानुनी हो। अध्यागमनले बैंक र कर रेकर्ड जाँच गर्छ र भिसा रद्द वा देश निकाला हुन सक्छ।", "It is illegal. Immigration checks tax and bank records; exceeding 28 hrs/week risks visa cancellation or deportation."),
        FaqItem("coe", "COE भनेको के हो?", "What is a COE?", "जापानको Immigration ले जारी गर्ने Certificate of Eligibility हो, जुन बिना Student Visa लाग्दैन।", "Certificate of Eligibility issued by Japan Immigration, required before applying for a student visa."),
        FaqItem("jlpt", "के JLPT अनिवार्य छ?", "Is JLPT mandatory?", "प्रायः JLPT N5, NAT 5Q, वा कम्तीमा १५० घण्टा भाषा पढेको प्रमाणपत्र चाहिन्छ।", "Most schools require JLPT N5, NAT 5Q, or 150+ hours of Japanese language study."),
        FaqItem("loan", "ऋण लिएर जानु ठीक हो?", "Is taking a loan worth it?", "यदि २४ महिना भित्र तिर्न सकिने अवस्था (Green) छ भने सम्भव छ; अन्यथा उच्च ब्याजदर जोखिमपूर्ण हुन्छ।", "Manageable if repayable within ~24 months (Green); otherwise high interest loans carry heavy risk.")
    )
}
