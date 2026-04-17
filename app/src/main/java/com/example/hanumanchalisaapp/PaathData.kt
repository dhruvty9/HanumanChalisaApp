package com.example.hanumanchalisaapp

object PaathData {

    fun getPaathContent(id: Int, isHindi: Boolean): String {
        return when (id) {
            1 -> if (isHindi) HANUMAN_CHALISA_HI else HANUMAN_CHALISA_EN
            2 -> if (isHindi) BAJRANG_BAAN_HI else BAJRANG_BAAN_EN
            3 -> if (isHindi) HANUMAN_ASHTAK_HI else HANUMAN_ASHTAK_EN
            4 -> if (isHindi) HANUMAN_STAVAN_HI else HANUMAN_STAVAN_EN
            5 -> if (isHindi) MARUTI_STROTRAM_HI else MARUTI_STROTRAM_EN
            7 -> if (isHindi) HANUMAN_BAHUK_HI else HANUMAN_BAHUK_EN
            8 -> if (isHindi) SUNDARKAND_HI else SUNDARKAND_EN
            9 -> if (isHindi) RAM_STUTI_HI else RAM_STUTI_EN
            10 -> if (isHindi) BHAY_PRAKAT_KRIPALA_HI else BHAY_PRAKAT_KRIPALA_EN
            11 -> if (isHindi) SHIV_PANCHAKSHAR_HI else SHIV_PANCHAKSHAR_EN
            12 -> if (isHindi) HANUMAN_AARTI_HI else HANUMAN_AARTI_EN

            else -> if (isHindi) "यह पाठ जल्द ही जोड़ा जाएगा। जय श्री राम!" else "This Paath will be added soon. Jai Shree Ram!"
        }
    }

    fun getPaathName(id: Int, isHindi: Boolean): String {
        val titlesHindi = arrayOf(
            "श्री हनुमान चालीसा", "श्री बजरंग बाण", "संकटमोचन हनुमान अष्टक",
            "श्री हनुमान स्तवन", "श्री मारुति स्तोत्रम", "श्री हनुमान मंत्र",
            "श्री हनुमान बाहुक", "सुंदरकांड पाठ", "श्री राम स्तुति",
            "भय प्रकट कृपाला", "शिव पंचाक्षर स्तोत्रम", "श्री हनुमान आरती"
        )
        val titlesEnglish = arrayOf(
            "Shree Hanuman Chalisa", "Shree Bajrang Baan", "Sankatmochan Hanuman Ashtak",
            "Shree Hanuman Stavan", "Shree Maruti Strotram", "Shree Hanuman Mantra",
            "Shree hanuman Bahuk", "Sunderkand Paath", "Shree Ram Stuti",
            "Bhay Prakat Kripala", "Shiv Panchkshar Strotram", "Shree hanuman Aarti"
        )
        val index = id - 1
        return if (isHindi) {
            if (index in titlesHindi.indices) titlesHindi[index] else "पाठ"
        } else {
            if (index in titlesEnglish.indices) titlesEnglish[index] else "Paath"
        }
    }

    private val HANUMAN_STAVAN_HI = """
        प्रणवउँ पवनकुमार खल बन पावक ग्यान घन।
        जासु हृदय आगार बसहिं राम सर चाप धर॥
        
        अतुलितबलधामं हेमशैलाभदेहं। दनुजवनकृशानुं ज्ञानिनामग्रगण्यम्॥
        सकलगुणनिधानं वानराणामधीशं। रघुपतिप्रियभक्तं वातजातं नमामि॥
        
        पवनतनय संकट हरन मंगल मूरति रूप।
        राम लखन सीता सहित हृदय बसहु सुर भूप॥
    """.trimIndent()

    private val HANUMAN_STAVAN_EN = """
        Pranavaun pavanakumaara khala bana paavaka gyaana ghana.
        Jaasu hridaya aagaara basahin raama sara chaapa dhara.
        
        Atulitabaladhaamam hemashailaabhadeham.
        Danujavanakrishaamum gyaaninaamagraganyam.
        Sakalagunanidhaanam vaanaraanaamadheesham.
        Raghupatipriyabhaktam vaatajaatam namaami.
        
        Pavanatanaya sankata harana mangala moorati roopa.
        Raama lakhana seeta sahita hridaya basahu sura bhoopa.
    """.trimIndent()

    private val MARUTI_STROTRAM_HI = """
        भीमरूपी महारुद्रा वज्र हनुमान मारुती।
        वनारी अंजनीसूता रामदूता प्रभंजना॥
        
        महाबली प्राणदाता सकळां उठवी बळें।
        सौख्यकारी दुःखहारी दूतवैष्णव गायका॥
        
        दीनाचा कल्पतरू हा रामदूत महाबळी।
        भक्तांच्या संकटी धावे पवनपुत्र महाबळी॥
    """.trimIndent()

    private val MARUTI_STROTRAM_EN = """
        Bheemaroopee mahaarudraa vajra hanumaana maarutee.
        Vanaaree anjaneesootaa raamadootaa prabhanjanaa.
        
        Mahaabalee praanadaataa sakalaan uthavee balen.
        Saukhyakaaree duhkhaahaaree dootavaishnava gaayakaa.
        
        Deenaachaa kalpataroo haa raamadoota mahaabalee.
        Bhaktaanchya sankatee dhaave pavanaputra mahaabalee.
    """.trimIndent()

    private val HANUMAN_CHALISA_HI = """
        ।। दोहा ।।
        श्रीगुरु चरन सरोज रज, निज मनु मुकुरु सुधारि।
        बरनऊँ रघुबर बिमल जसु, जो दायकु फल चारि॥
        बुद्धिहीन तनु जानिके, सुमिरौं पवन-कुमार।
        बल बुद्धि बिद्या देहु मोहिं, हरहु कलेस बिकार॥

        ।। चौपाई ।।
        जय हनुमान ज्ञान गुन सागर। जय कपीस तिहुँ लोक उजागर॥
        राम दूत अतुलित बल धामा। अंजनि-पुत्र पवनसुत नामा॥
        महाबीर बिक्रम बजरंगी। कुमति निवार सुमति के संगी॥
        कंचन बरन बिराज सुबेसा। कानन कुंडल कुंचित केसा॥
        हाथ बज्र औ ध्वजा बिराजै। काँधे मूँज जनेऊ साजै॥
        शंकर सुवन केसरीनंदन। तेज प्रताप महा जग बंदन॥
        बिद्यावान गुनी अति चातुर। राम काज करिबे को आतुर॥
        प्रभु चरित्र सुनिबे को रसिया। राम लखन सीता मन बसिया॥
        सूक्ष्म रूप धरि सियहिं दिखावा। बिकट रूप धरि लंक जरावा॥
        भीम रूप धरि असुर सँहारे। रामचंद्र के काज सवाँरे॥
        लाय सजीवन लखन जियाये। श्रीरघुबीर हरषि उर लाये॥
        रघुपति कीन्ही बहुत वड़ाई। तुम मम प्रिय भरतहि सम भाई॥
        सहस वदन तुम्हरो जस गावैं। अस कहि श्रीपति कंठ लगावैं॥
        सनकादिक ब्रह्मादि मुनीसा। नारद सारद सहित अहीसा॥
        यम कुबेर दिगपाल जहाँ ते। कबि कोबिद कहि सके कहाँ ते॥
        तुम उपकार सुग्रीवहिं कीन्हा। राम मिलाय राज पद दीन्हा॥
        तुम्हरो मंत्र बिभीषन माना। लंकेस्वर भए सब जग जाना॥
        जुग सहस्र जोजन पर भानू। लील्यो ताहि मधुर फल जानू॥
        प्रभु मुद्रिका मेलि मुख माहीं। जलधि लाँघि गये अचरज नाहीं॥
        दुर्गम काज जगत के जेते। सुगम अनुग्रह तुम्हरे तेते॥
        राम दुआरे तुम रखवारे। होत न आज्ञा बिनु पैसारे॥
        सब सुख लहै तुम्हारी सरना। तुम रक्षक काहू को डर ना॥
        आपन तेज सम्हारो आपै। तीनों लोक हाँक तें काँपै॥
        भूत पिसाच निकट नहिं आवै। महाबीर जब नाम सुनावै॥
        नासै रोग हरै सब पीरा। जपत निरंतर हनुमत बलबीरा॥
        संकट तें हनुमान छुड़ावै। मन क्रम बचन ध्यान जो लावै॥
        सब पर राम तपस्वी राजा। तिन के काज सकल तुम साजा॥
        और मनोरथ जो कोई लावै। सोई अमित जीवन फल पावै॥
        चारों जुग परताप तुम्हारा। है परसिद्ध जगत उजियारा॥
        साधु संत के तुम रखवारे। असुर निकंदन राम दुलारे॥
        अष्ट सिद्धि नौ निधि के दाता। अस बर दीन जानकी माता॥
        राम रसायन तुम्हरे पासा। सदा रहो रघुपति के दासा॥
        तुम्हरे भजन राम को पावै। जनम जनम के दुख बिसरावै॥
        अंत काल रघुबर पुर जाई। जहाँ जन्म हरि-भक्त कहाई॥
        और देवता चित्त न धरई। हनुमत सेइ सर्ब सुख करई॥
        संकट कटै मिटै सब पीरा। जो सुमिरै हनुमत बलबीरा॥
        जै जै जै हनुमान गोसाईं। कृपा करहु गुरुदेव की नाईं॥
        जो सत बार पाठ कर कोई। छूटहि बंदि महा सुख होई॥
        जो यह पढ़ै हनुमान चालीसा। होय सिद्धि साखी गौरीसा॥
        तुलसीदास सदा हरि चेरा। कीजै नाथ हृदय महूँ डेरा॥

        ।। दोहा ।।
        पवन तनय संकट हरन, मंगल मूरति रूप।
        राम लखन सीता सहित, हृदय बसहु सुर भूप॥
    """.trimIndent()

    private val HANUMAN_CHALISA_EN = """
        .. Doha ..
        Shree Guru charan saroj raj, nij manu mukuru sudhaari.
        Barnaun Raghuvar bimal jasu, jo daayaku phal chaari.
        Buddhi-heen tanu jaanike, sumirau Pavan-Kumaar.
        Bal buddhi bidya dehu mohin, harahu kalesa vikaar.

        .. Chaupai ..
        Jai Hanuman gyaan gun saagar. Jai Kapees tihun lok ujaagar.
        Ram doot atulit bal dhaama. Anjani-putra Pavan-suta naama.
        Mahabeer bikram Bajrangi. Kumati nivaar sumati ke sangi.
        Kanchan baran biraaj subesa. Kaanan kundal kunchit kesa.
        Haath bajra au dhwaja biraajai. Kaandhe moonj janeoo saajai.
        Shankar suvan Kesari-nandan. Tej prataap maha jag bandan.
        Bidyaavaan guni ati chaatur. Ram kaaj karibe ko aatur.
        Prabhu charitra sunibe ko rasiya. Ram Lakhan Sita man basiya.
        Sukshma roop dhari Siyahin dikhaava. Vikat roop dhari Lank jaraava.
        Bheem roop dhari asur sanhaare. Ramchandra ke kaaj sanvaare.
        Laay sajeevan Lakhan jiyaaye. Shri Raghubeer harashi ur laaye.
        Raghupati keenhi bahut badaai. Tum mam priya Bharat-hi sam bhaai.
        Sahas badan tumharo jas gaavain. As kahi Shripati kanth lagaavain.
        Sankaadik Brahmaadi muneesa. Naarad Saarad sahit aheesa.
        Yam Kuber digpaal jahaan te. Kabi kobid kahi sake kahaan te.
        Tum upkaar Sugreevahin keenha. Ram milaay raj pad deenha.
        Tumharo mantra Vibheeshan maana. Lankeswar bhaye sab jag jaana.
        Jug sahastra jojan par Bhaanu. Leelyo taahi madhur phal jaanu.
        Prabhu mudrika meli mukh maahin. Jaladhi laanghi gaye achraj naahin.
        Durgam kaaj jagat ke jete. Sugam anugrah tumhare tete.
        Ram duaare tum rakhvaare. Hot na aagya binu paisaare.
        Sab sukh lahai tumhaari sarna. Tum rakshak काहू को डर ना।
        Aapan tej samhaaro aapai. Teenon lok haank ten kaanpai.
        Bhoot pisaach nikat nahin aavai. Mahabeer jab नाम सुनावै।
        Naasai herai sab peera. Japat nirantar Hanumat बलबीरा।
        Sankat ten Hanuman chhudaavai. Man kram bachan dhyaan jo laavai.
        Sab par Ram tapasvee raaja. Tin ke kaaj सकल तुम साजा।
        Aur manorath jo koi laavai. Soi amit jeevan फल पावै।
        Chaaron jug parataap tumhaara. Hai parasiddh jagat ujiyaara.
        Saadhu sant के तुम रखवारे। असुर निकंदन राम दुलारे।
        Ashta siddhi nau निधि के दाता। As bar deen Jaanaki maata.
        Ram rasaayan tumhare paasa. Sada raho Raghupati ke daasa.
        Tumhare bhajan Ram ko पावै। जनम जनम के दुख बिसरावै।
        Ant kaal Raghubar pur jaai. Jahaan janm Hari-भक्त कहाई।
        Aur devta chitt na dharई. Hanumat sei sarb sukh करई।
        Sankat katai mitai sab peera. Jo sumirai Hanumat बलबीरा।
        Jai jai jai Hanuman gosain. Kripa karahu Gurudev ki नाईं।
        Jo sat baar paath kar koi. Chhutahi बंदि महा सुख होई।
        Jo yah padhai Hanuman Chalisa. Hoy siddhi saakhi गौरीसा।
        Tulsidas sada हरि चेरा। Keejai naath hriday mahan डेरा।

        .. Doha ..
        Pavan tanay sankat heran, mangal moorati roop.
        Ram Lakhan Sita sahit, hriday basहु सुर भूप.
    """.trimIndent()

    private val BAJRANG_BAAN_HI = """
        ।। दोहा ।।
        निश्चय प्रेम प्रतीति ते, विनय करैं सनमान।
        तेहि के कारज सकल शुभ, सिद्ध करैं हनुमान॥

        ।। चौपाई ।।
        जय हनुमंत संत हितकारी। सुनि लीजै प्रभु अरज हमारी॥
        जन के काज विलंब न कीजै। आतुर दौरि महा सुख दीजै॥
        जैसे कूदि सिंधु के पारा। सुरसा बदन पैठि बिस्तारा॥
        आगे जाइ लंकिनी रोका। मारेहु लात गई सुरलोका॥
        जाय विभीषण को सुख दीन्हा। सीता निरखि परम पद लीन्हा॥
        बाग उजारि सिंधु महं बोरा। अति आतुर यम कातर तोरा॥
        अक्षय कुमार मारि संहारा। लूम लपेटि लंक को जारा॥
        लाह समान लंक जरि गई। जय जय धुनि सुर पुर में भई॥
        अब विलंब केहि कारण स्वामी। कृपा करहु उर अंतर्यामी॥
        जय जय लक्ष्मण प्राण के दाता। आतुर होइ दुख करहु निपाता॥
        जै गिरधर जै जै सुख सागर। सुर समूह समरथ भटनागर॥
        ॐ हनु हनु हनु हनु हनुमंत हठीले। बैरिहि मारु बज्र की कीले॥
        गदा बज्र लै बैरिहि मारो। महाराज प्रभु दास उबारो॥
        ओंकार हुंकार महाप्रभु धावो। बज्र गदा हनु विलंब न लावो॥
        ॐ ह्रीं ह्रीं ह्रीं हनुमंत कपीसा। ॐ हुं हुं हुं हनु अरि उर शीशा॥
        सत्य होहु हरि शपथ पाय के। राम दूत धरु मारु धाय के॥
        जय जय जय हनुमंत अगाधा। दुख पावत जन केहि अपराधा॥
        पूजा जप तप नेम अचारा। नहिं जानत है दास तुम्हारा॥
        वन उपवन मग गिरि गृह माहीं। तुम्हरे बल हम डरपत नाहीं॥
        जनक सुता हरि दास कहावो। ताकी शपथ विलंब न लावो॥
        जै जै जै धुनि होत अकाशा। सुमिरत होत दुसह दुख नाशा॥
        चरण शरण कर जोरि मनावौं। यहि अवसर अब केहि गोहरावौं॥
        उठु उठु चलु तोहि राम दुहाई। पाय परौं कर जोरि मनाई॥
        ॐ चं चं चं चं चपल चलंता। ॐ हनु हनु हनु हनु हनुमंता॥
        ॐ हं हं हां देति कपि चंचल। ॐ सं सं सहमि पराने खल दल॥
        अपने जन को तुरत उबारो। सुमिरत होय आनंद हमारो॥
        यह बजरंग बाण जेहि मारै। ताहि कहो फिर कौन उबारै॥
        पाठ करै बजरंग बाण की। हनुमत रक्षा करै प्राण की॥
        यह बजरंग बाण जो जापै। ताते भूत प्रेत सब कांपै॥
        धूप देय जो जपै हमेशा। ताके तन नहिं रहे कलेसा॥

        ।। दोहा ।।
        प्रेम प्रतीतिहि कपि भजै, सदा धरै उर ध्यान।
        तेहि के कारज सकल शुभ, सिद्ध करैं हनुमान॥
    """.trimIndent()

    private val BAJRANG_BAAN_EN = """
        .. Doha ..
        Nishchay prem prateeti te, vinay karain sanmaan.
        Tehi ke kaaraj sakal shubh, siddh karain Hanuman.

        .. Chaupai ..
        Jai Hanumant sant hitkari. Suni leejai prabhu araj hamari.
        Jana ke kaja bilamba na keejai. Aatur dauri maha sukha deejai.
        Jaise koodi Sindhu ke paara. Surasa badana paithi bistara.
        Aage jai Lankinee roka. Marehu lata gaiee Suraloka.
        Jaay Vibhishan ko sukh deenha. Sita nirakhi param pad leenha.
        Baag ujaari Sindhu mahan bora. Ati aatur yam kaater tora.
        Akshay Kumar maari sanhara. Loom lapeti Lank ko jaara.
        Laah samaan Lank jari gaiee. Jai jai dhuni sur पुर में भई।
        Ab bilamb kehi kaaran swami. Kripa karahu ur antaryami.
        Jai jai Lakshman pran ke data. Aatur hoi dukh करहु nipaata.
        Jai giridhar jai jai सुख सागर। Sur samooh samarath bhatnagar.
        Om Hanu Hanu Hanu Hanu Hanumant Hatheele. Bairihi maaru bajra ki keele.
        Gada bajra lai bairihi maaro. Maharaj prabhu daas ubaaro.
        Omkar hankar mahaprabhu dhaavo. Bajra gada hanu bilamb na laavo.
        Om Hreem Hreem Hreem Hanumant Kapeesa. Om Hum Hum Hum Hanu Ari Ur Sheesha.
        Satya hohu Hari shapath paay ke. राम दूत dharu maaru dhaay ke.
        Jai jai jai Hanumant agaadha. Dukh paavat jan केहि अपराधा।
        Pooja jap tap nem achara. Nahin jaanat hai daas tumhara.
        Van upvan mag giri grih माहीं। Tumhare bal hum डरपत नाहीं।
        Janak suta Hari daas kahaavo. Taaki shapath bilamb na laavo.
        Jai jai jai dhuni hot akaasha. Sumirat hot dusah dukh naasha.
        Charan sharan kar jori manaavaun. Yahi avasar ab केहि गोहरावाउं।
        Uthu uthu chalu tohi Ram duhaiee. Paay paraun कर जोरि मनाई।
        Om Chan Chan Chan Chan chapal चलंता। ॐ हनु हनु हनु हनु हनुमंता॥
        Om Ham Ham Haam deti kapi चंचल। ॐ सं सं सहमि पराने खल दल।
        Apne jan ko तुरत उबारो। Sumirat hoy anand hamaaro.
        Yeh Bajrang Baan jehi maarai. Taahi kaho phir kaun ubaarai.
        Paath करै Bajrang Baan ki. Hanumat raksha karै praan ki.
        Yeh Bajrang Baan जो jaapai. Taate bhoot pret सब कांपै.
        Dhoop dey jo japai hamesha. Taake tan nahin रहे कलेसा.

        .. Doha ..
        Prem prateeti kapi bhajai, sada dharai ur dhyan.
        Tehi ke kaaraj sakal shubh, siddh karain Hanuman.
    """.trimIndent()

    private val HANUMAN_ASHTAK_HI = """
        बाल समय रबि भक्षि लियो तब, तीनहुँ लोक भयो अँधियारो ।
        ताहि सों त्रास भयो जग को, यह संकट काहु सों जात न टारो ॥
        देवन आन करि बिनती तब, छाँड़ि दियो रबि कष्ट निवारो ।
        को नहिं जानत है जग में कपि, संकटमोचन नाम तिहारो ॥ १ ॥

        बालि की त्रास कपीस बसै गिरि, जात महाप्रभु पंथ निहारो ।
        चौंकि महा मुनि शाप दिया तब, चाहिय कौन बिचार बिचारो ॥
        के द्विज रूप लिवाय महाप्रभु, सो तुम दास के शोक निवारो ।
        को नहिं जानत है जग में कपि, संकटमोचन नाम तिहारो ॥ २ ॥

        अंगद के संग लेन गये सिय, खोज कपीस यह बैन उचारो ।
        जीवत ना बचिहौ हम सों जु, बिना सुधि लाय इहाँ पगु धारो ॥
        हेरि थके तट सिंधु सबै तब, लाय सिया-सुधि प्राण उबारो ।
        को नहिं जानत है जग में कपि, संकटमोचन नाम तिहारो ॥ ३ ॥

        रावन त्रास दई सिय को सब, राक्षसि सों कहि शोक निवारो ।
        ताहि समय हनुमान महाप्रभु, जाय महा रजनीचर मारो ॥
        चाहत सीय अशोक सों आगि सु, दै प्रभु मुद्रिका शोक निवारो ।
        को नहिं जानत है जग में कपि, संकटमोचन नाम तिहारो ॥ ४ ॥

        बाण लग्यो उर लछिमन के तब, प्राण तजे सुत रावण मारो ।
        लै गृह बैद्य सुषेन समेत, तबै गिरि द्रोण सु बीर उपारो ॥
        आनि सजीवन हाथ दई तब, लछिमन के तुम प्राण उबारो ।
        को नहिं जानत है जग में कपि, संकटमोचन नाम तिहारो ॥ ५ ॥

        ले रघुनाथ पठाय लंका, तिय मघि जात भयो सुखारो ।
        बजरंगि बन्धन काटि सुरासुर, जूत बिभीषन को सुख धारो ॥
        कूटि निकुम्भ सों लरिके तब, सो तुम दास के शोक निवारो ।
        को नहिं जानत है जग में कपि, संकटमोचन नाम तिहारो ॥ ६ ॥

        बंधु समेत जबै अहिरावण, लै रघुनाथ पताल सिधारो ।
        देविहि पूजि भली बिधि सों बलि, देऊ सब मिली मन्त्र बिचारो ॥
        जाय सहाय भयो तब ही, अहिरावण सैन्य समेत संहारो ।
        को नहिं जानत है जग में कपि, संकटमोचन नाम तिहारो ॥ ७ ॥

        काज किये बड़ देवन् के तुम, वीर महाप्रभु देखि बिचारो ।
        कौन सो संकट मोर गरीब को, जो तुमसों नहिं जात है टारो ॥
        बेगि हरो हनुमान महाप्रभु, जो कछु संकट होय हमारो ।
        को नहिं जानत है जग में कपि, संकटमोचन नाम तिहारो ॥ ८ ॥

        ।। दोहा ।।
        लाल देह लाली लसे, अरु धरि लाल लंगूर ।
        वज्र देह दानव दलन, जय जय जय कपि सूर ॥
    """.trimIndent()

    private val HANUMAN_ASHTAK_EN = """
        Baala samai ravi bhakshi liyo tab, teenahu loka bhayo andhiyaaro |
        Taahi so traas bhayo jag ko, yah sankat kaahu so jaat na taaro ||
        Dewan aani kari bintee tab, chaadhi diyo ravi kasht niwaaro ||
        Ko nahin jaanat hai jag mein kapi, sankat mochan naam tihaaro || 1 ||

        Baali ki traas kapees basai giri, jaat mahaaprabhu panth nihaaro |
        Chaunki maha muni shaap diya tab, chaahiy kaun bichaar bichaaro ||
        Ke dwij roop livaay mahaaprabhu, so tum daas ke shok niwaaro |
        Ko nahin jaanat hai jag mein kapi, sankat mochan naam tihaaro || 2 ||

        Angad ke sang len gaye siya, खोज कपीस यह बैन उचारो |
        Jeevat na bachihau hum so ju, बिना सुधि लाय इहाँ पगु धारो ||
        Heri thake tat sindhu sabai tab, laay siya-sudhi praan ubaaro |
        Ko nahin jaanat hai jag mein kapi, sankat mochan naam tihaaro || 3 ||

        Raavan traas dai siya ko sab, raakshasi so kahi shok niwaaro |
        Taahi samay Hanuman mahaaprabhu, jaay maha rajaneechar maaro ||
        Chaahat seey ashok so aagi su, dai prabhu mudrika shok niwaaro |
        Ko nahin jaanat hai jag mein kapi, sankat mochan naam tihaaro || 4 ||

        Baan लग्यो उर लछिमन के तब, प्राण तजे सुत रावण मारो |
        Lai grih baidy sushen samet, tabai giri dron su beer upaaro ||
        Aani sajeevan haath dai tab, lachhiman ke tum praan ubaaro |
        Ko nahin jaanat hai jag mein kapi, sankat mochan naam tihaaro || 5 ||

        Le Raghunaath pathaay Lanka, tiy maghi jaat भयो सुखारो।
        Bajrangi bandhan kaati suraasur, joot Vibheeshan ko sukh dhaaro ||
        Kooti nikumbh so larike तब, soतुम daas के शोक निवाडो |
        Ko nahin jaanat hai jag mein kapi, sankat mochan naam tihaaro || 6 ||

        Bandhu समेत जबै अहिरावण, लै रघुनाथ पताल सिधारो |
        Devihi pooji bhali bidhi so bali, deu sab mili mantra bichaaro |
        Jaay sahaay bhayo tab hee, Ahiraavan sainya samet sanhaaro |
        Ko nahin jaanat hai jag mein kapi, sankat mochan naam tihaaro || 7 ||

        Kaaj kiye bad devan ke tum, veer mahaaprabhu dekhi bichaaro |
        कौन सो संकट mor gareeb ko, जो तुमसों नहिं जात है टारो।
        बेगि हरो हनुमान महाप्रभु, जो कछु संकट होय हमारो।
        Ko nahin jaanat hai jag mein kapi, संकट मोचन नाम तिहारो। ८

        .. Doha ..
        Laal deh laalee lase, aru dhari laal langoor |
        Vajra deh daanav dalan, jay jay jay kapi soor ||
    """.trimIndent()
    private val HANUMAN_BAHUK_HI = """
        ।। श्री हनुमान बाहुक ।।

        .. छप्पय ..
        सिंधु तरन, सिय-सोच हरन, जोजन भर आनन।
        अक्षय कुमार मारन, स्रवन रुज-दोष-दवानन॥
        लंक-दहन, पावक-समन, दनुज-पितृ-कानन।
        पवन-पुत्र, कृत-पुन्य-पुंज, निसिचर-निकानन॥
        बाहुक-व्यथा-विभंजन-विमल, बरनत तुलसीदास प्रभु।
        धरि कृपा-पाउ धुनु-चाप-सर, हरो तात बाहुक-कष्टु॥ १ ॥

        .. सवैया ..
        हनुमान के बाहु बलवान को बखानियत,
        जाके बल-बलित अहैं देवन के ईश जू।
        पवन-तनय तुम नय के निधान हो,
        दीन के दयाल प्रभु कीजै शुभ आशीष जू॥
        तुलसीदास की बाहु-व्यथा को विदारि प्रभु,
        हरि लीजै पीर सब राखि लीजै सीस जू।
        राम के दुलारे तुम संकट के हारे प्रभु,
        मेरी रक्षा करौ अब पवन-पुत्र ईश जू॥ २ ॥

        .. पद ..
        जयति जयति मरुत-सुत, संकट-मोचन।
        राम-दूत, अञ्जनी-नन्दन, विमल-लोचन॥
        तुम्हरे बल, प्रताप, बल-धीरा।
        जपत निरंतर हनुमत बलबीरा॥
        बाहु-पीर, तन-पीर, सकल-पीर नसावौ।
        तुलसी को अपनी कृपा करि, दुख छुड़ावौ॥

        ।। इति श्री हनुमान बाहुक सम्पूर्णम् ।।
    """.trimIndent()

    private val HANUMAN_BAHUK_EN = """
        .. Shree Hanuman Bahuk ..

        .. Chhappay ..
        Sindhu taran, Siy-soch haran, jojan bhar aanan.
        Akshay Kumar maaran, sravan ruj-dosh-davaanan.
        Lank-dahan, paavak-saman, danuj-pitru-kaanan.
        Pavan-putra, krit-punya-punj, nisichar-nikaanan.
        Baahuk-vyatha-vibhanjan-vimal, barnat Tulsidas prabhu.
        Dhari kripa-pau dhunu-chaap-sar, haro taat baahuk-kashtu. || 1 ||

        .. Savaiya ..
        Hanuman ke baahu balwaan ko bakhaaniyat,
        Jaake bal-balit ahain devan ke eesh joo.
        Pavan-tanay tum nay ke nidhaan ho,
        Deen ke dayaal prabhu keejai shubh aasheesh joo.
        Tulsidas ki baahu-vyatha ko vidaari prabhu,
        Hari leejai peer sab raakhi leejai sees joo.
        Ram ke dulaare tum sankat ke haare prabhu,
        Meri raksha karau ab Pavan-putra eesh joo. || 2 ||

        .. Pad ..
        Jayati jayati Marut-sut, sankat-mochan.
        Ram-doot, Anjani-nandan, vimal-lochan.
        Tumhare bal, prataap, bal-dheera.
        Japat nirantar Hanumat balbeera.
        Baahu-peer, tan-peer, sakal-peer nasaavau.
        Tulsi ko apni kripa kari, dukh chhudaavau.

        .. Iti Shree Hanuman Bahuk Sampoornam ..
    """.trimIndent()
    private val SUNDARKAND_HI = """
        ।। श्री सुंदरकाण्ड (संक्षिप्त) ।।
        
        शान्तं शाश्वतमप्रमेयमनघं निर्वाणशान्तिप्रदं
        ब्रह्माशम्भुफणीन्द्रसेव्यमनिशं वेदान्तवेद्यं विभुम्।
        रामाख्यं जगदीश्वरं सुरगुरुं मायामनुष्यं हरिं
        वन्देऽहं करुणाकरं रघुवरं भूपालचूडामणिम्॥
        
        जामवंत के बचन सुहाए। सुनि हनुमंत हृदय अति भाए॥
        तब लगि मोहि परिखेहु तुम्ह भाई। सहि दुख कंद मूल फल खाई॥
        जब लगि आवौं सीतहि देखी। होइहि काजु मोहि हरष बिसेषी॥
        यह कहि नाइ सबन्हि कहुँ माथा। चलेउ हरषि हियँ धरि रघुनाथा॥
        
        .. मन्त्र ..
        अतुलितबलधामं हेमशैलाभदेहं दनुजवनकृशानुं ज्ञानिनामग्रगण्यम्।
        सकलगुणनिधानं वानराणामधीशं रघुपतिप्रियभक्तं वातजातं नमामि॥
    """.trimIndent()

    private val SUNDARKAND_EN = """
        .. Shree Sundarkand (Brief) ..
        
        Shantam Shashwatam-aprameyam-anagham nirvana-shanti-pradam
        Brahma-shambhu-phanindra-sevyam-anisham vedanta-vedyam vibhum.
        Ramakhyam jagadishwaram sur-gurum maya-manushyam harim
        Vande-ham karunakarim raghuvaram bhupal-chudamanim.
        
        Jamavant ke bachan suhae. Suni Hanumant hriday ati bhae.
        Tab lagi mohi parikhehu tumh bhai. Sahi dukh kand mool phal khai.
        Jab lagi avaun Sitahi dekhi. Hoihi kaaju mohi harash biseshi.
        Yeh kahi nai sabanhi kahu matha. Chaleu harashi hiyan dhari Raghunatha.
    """.trimIndent()

    private val RAM_STUTI_HI = """
        ।। श्री राम स्तुति ।।
        
        श्री रामचन्द्र कृपालु भजु मन हरण भवभय दारुणम्।
        नवकंज लोचन, कंज मुख, कर कंज, पद कंजारुणम्॥
        
        कंदर्प अगणित अमित छवि, नवनील नीरद सुंदरम्।
        पट पीत मानहु तड़ित रुचि शुचि नौमि जनक सुतावरम्॥
        
        भजु दीनबंधु दिनेश दानव दैत्य वंश निकंदनम्।
        रघुनंद आनंदकंद कोशल चंद दशरथ नंदनम्॥
        
        सिर मुकुट कुंडल तिलक चारु उदारु अंग विभूषणम्।
        आजानुभुज शर चाप धर संग्राम जित खर दूषणम्॥
        
        इति वदति तुलसीदास शंकर शेष मुनि मन रंजनम्।
        मम हृदय कंज निवास कुरु कामादि खल दल गंजनम्॥
    """.trimIndent()

    private val RAM_STUTI_EN = """
        .. Shree Ram Stuti ..
        
        Shree Ramachandra kripalu bhaju man haran bhav-bhay darunam.
        Nav-kanj lochan, kanj mukh, kar kanj, pad kanjarunam.
        
        Kandarp aganit amit chhavi, nav-neel neerad sundaram.
        Pat peet manahu tadit ruchi shuchi naumi janak sutavaram.
        
        Bhaju deen-bandhu dinesh danav daitya vansh nikandanam.
        Raghunand aand-kand Koshal chand Dashrath nandanam.
        
        Sir mukut kundal tilak charu udaru ang vibhushanam.
        Aajanubhuj shar chaap dhar sangram jit khar dushanam.
        
        Iti vadati Tulsidas Shankar shesh muni man ranjanam.
        Mam hriday kanj nivas kuru kaamadi khal dal ganjanam.
    """.trimIndent()

    private val BHAY_PRAKAT_KRIPALA_HI = """
        ।। श्री राम जन्मोत्सव बधाई ।।
        
        भए प्रगट कृपाला दीनदयाला कौसल्या हितकारी।
        हर्षित महतारी मुनि मन हारी अद्भुत रूप बिचारी॥
        
        लोचन अभिरामा तनु घनस्यामा निज आयुध भुज चारी।
        भूषन बनमाला नयन बिसाला सोभासिंधु खरारी॥
        
        कह दुइ कर जोरी अस्तुति तोरी केहि बिधि करौं अनंता।
        माया गुन ग्यानातीत अमाना बेद पुरान भनंता॥
        
        करुना सुख सागर सब गुन आगर जेहि गावहिं श्रुति संता।
        सो मम हित लागी जन अनुरागी भयउ प्रगट श्रीकंता॥
    """.trimIndent()

    private val BHAY_PRAKAT_KRIPALA_EN = """
        .. Bhay Prakat Kripala ..
        
        Bhaye pragat kripala deendayala Kausalya hitkari.
        Harshit mahtari muni man haari adbhut roop bichari.
        
        Lochan abhirama tanu ghansyama nij aayudh bhuj chari.
        Bhushan banmala nayan bisala sobhasindhu kharari.
        
        Kah dui kar jori astuti tori kehi bidhi karaun ananta.
        Maya gun gyanateet amaana bed puran bhananta.
        
        Karuna sukh saagar sab gun aagar jehi gavahin shruti santa.
        So mam hit laagi jan anuragi bhayau pragat Shreekanta.
    """.trimIndent()

    private val SHIV_PANCHAKSHAR_HI = """
        ।। श्री शिव पञ्चाक्षर स्तोत्रम् ।।
        
        नागेन्द्रहाराय त्रिलोचनाय भस्माङ्गरागाय महेश्वराय।
        नित्याय शुद्धाय दिगम्बराय तस्मै नकाराय नमः शिवाय॥ १ ॥
        
        मन्दाकिनीसलिलचन्दनचर्चिताय नन्दीश्वरप्रमथनाथमहेश्वराय।
        मन्दारपुष्पबहुपुष्पसुपूजिताय तस्मै मकाराय नमः शिवाय॥ २ ॥
        
        शिवाय गौरीवदनाब्जवृन्दसूर्याय दक्षाध्वरनाशकाय।
        श्रीनीलकण्ठाय वृषध्वजाय तस्मै शिकाराय नमः शिवाय॥ ३ ॥
        
        वशिष्ठकुम्भोद्भवगौतमार्यमुनीन्द्रदेवार्चितशेखराय।
        चन्द्रार्कवैश्वानरलोचनाय तस्मै वकाराय नमः शिवाय॥ ४ ॥
        
        यक्षस्वरूपाय जटाधराय पिनाकहस्ताय सनातनाय।
        दिव्याय देवाय दिगम्बराय तस्मै यकाराय नमः शिवाय॥ ५ ॥
    """.trimIndent()

    private val SHIV_PANCHAKSHAR_EN = """
        .. Shiv Panchakshar Stotram ..
        
        Nagendra-haaraya trilochanaya bhasmanga-ragaya maheshwaraya.
        Nityaya shuddhaya digambaraya tasmai nakaraya namah shivaya. || 1 ||
        
        Mandakini-salila-chandan-charchitaya nandishwara-pramathanatha-maheshwaraya.
        Mandara-pushpa-bahu-pushpa-supujitaya tasmai makaraya namah shivaya. || 2 ||
        
        Shivaya gauri-vadanabja-vinda-suryaya dakshadhwara-nashakaya.
        Shree-neelkanthaya vrishadhwajaya tasmai shikaraya namah shivaya. || 3 ||
        
        Vashishtha-kumbhodbhava-gautamarya-munindra-devarchita-shekharaya.
        Chandrarka-vaishwanara-lochanaya tasmai vakaraya namah shivaya. || 4 ||
        
        Yaksha-swaroopaya jatadharaya pinaka-hastaya sanatanaya.
        Divyaya devaya digambaraya tasmai yakaraya namah shivaya. || 5 ||
    """.trimIndent()

    private val HANUMAN_AARTI_HI = """
        ।। श्री हनुमान जी की आरती ।।
        
        आरती कीजै हनुमान लला की। दुष्ट दलन रघुनाथ कला की॥
        जाके बल से गिरिवर कांपै। रोग दोष जाके निकट न झांपै॥
        
        अंजनि पुत्र महा बलदाई। सन्तन के प्रभु सदा सहाई॥
        दे बीरा रघुनाथ पठाए। लंका जारि सिया सुधि लाये॥
        
        लंका सो कोट समुद्र सी खाई। जात पवनसुत बार न लाई॥
        लंका जारि असुर संहारे। सियारामजी के काज सवारे॥
        
        लक्ष्मण मूर्छित पड़े सकारे। आनि सजीवन प्राण उबारे॥
        पैठि पताल तोरि यम कारे। अहिरावन की भुजा उखारे॥
        
        बाएं भुजा असुर दल मारे। दाहिने भुजा संतजन तारे॥
        सुर नर मुनि आरती उतारें। जय जय जय हनुमान उचारें॥
        
        कंचन थार कपूर लौ छाई। आरति करत अंजना माई॥
        जो हनुमान जी की आरति गावै। बसि बैकुण्ठ परम पद पावै॥
    """.trimIndent()

    private val HANUMAN_AARTI_EN = """
        .. Shree Hanuman Aarti ..
        
        Aarti keejai Hanuman lala ki. Dusht dalan Raghunath kala ki.
        Jaake bal se girivar kanpai. Rog dosh jaake nikat na jhanpai.
        
        Anjani putra maha baldai. Santan ke prabhu sada sahai.
        De beera Raghunath pathae. Lanka jaari Siya sudhi laaye.
        
        Lanka so kot samudre si khai. Jaat Pavansut baar na lai.
        Lanka jaari asur sanhare. Siyaramji ke kaaj savare.
        
        Lakshman murchhit pade sakare. Aani sajeevan pran ubare.
        Paithi patal tori yam kare. Ahiravan ki bhuja ukhare.
        
        Baayen bhuja asur dal mare. Dahine bhuja santjan tare.
        Sur nar muni aarti utaren. Jai jai jai Hanuman ucharen.
        
        Kanchan thar kapoor lau chhai. Aarti karat Anjana mai.
        Jo Hanuman ji ki aarti gavai. Basi baikunth param pad pavai.
    """.trimIndent()


}
