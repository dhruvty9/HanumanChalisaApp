package com.example.hanumanchalisaapp

object BhajanData {

    fun getBhajanContent(id: Int, isHindi: Boolean): String {
        return when (id) {
            1 -> if (isHindi) HE_DUKH_BHANJAN_HI else HE_DUKH_BHANJAN_EN
            2 -> if (isHindi) JAI_HO_JAI_HO_HI else JAI_HO_JAI_HO_EN
            3 -> if (isHindi) TUNE_LANKA_JALAI_HI else TUNE_LANKA_JALAI_EN
            4 -> if (isHindi) CHHAM_CHHAM_NACHE_HI else CHHAM_CHHAM_NACHE_EN
            5 -> if (isHindi) JAI_HANUMAN_GOSAI_HI else JAI_HANUMAN_GOSAI_EN
            6 -> if (isHindi) ANJANI_KA_LALA_HI else ANJANI_KA_LALA_EN
            else -> if (isHindi) "भजन जल्द ही जोड़ा जाएगा।" else "Bhajan will be added soon."
        }
    }

    fun getBhajanName(id: Int, isHindi: Boolean): String {
        val namesHindi = arrayOf(
            "हे दुःख भंजन", "जय हो तुम्हारी", "तूने लंका जलाई",
            "छम छम नाचे", "जय हनुमान गोसाई", "अंजनी का लाला"
        )
        val namesEnglish = arrayOf(
            "He Dukh Bhanjan", "Jai Ho Tumhari", "Tune Lanka Jalai",
            "Chham Chham Nache", "Jai Hanuman Gosai", "Anjani Ka Lala"
        )
        val index = id - 1
        return if (isHindi) namesHindi.getOrElse(index) { "भजन" }
        else namesEnglish.getOrElse(index) { "Bhajan" }
    }

    private val HE_DUKH_BHANJAN_HI = """
       हे दुःख भन्जन, मारुती नंदन,
       सुन लो मेरी पुकार ।
       पवनसुत विनती बारम्बार |

        

       अष्ट सिद्धि, नव निद्दी के दाता,
       दुखिओं के तुम भाग्यविदाता ।
       सियाराम के काज सवारे,
       मेरा करो उधार ॥
       पवनसुत विनती बारम्बार ।

        

       हे दुःख भन्जन, मारुती नंदन,
       सुन लो मेरी पुकार ।
       पवनसुत विनती बारम्बार |

        

       अपरम्पार है शक्ति तुम्हारी,
       तुम पर रीझे अवधबिहारी ।
       भक्ति भाव से ध्याऊं तुम्हे,
       कर दुखों से पार ॥
       पवनसुत विनती बारम्बार ।

        

       हे दुःख भन्जन, मारुती नंदन,
       सुन लो मेरी पुकार ।
       पवनसुत विनती बारम्बार |

        

       जपूं निरंतर नाम तिहरा,
       अब नहीं छोडूं तेरा द्वारा ।
       राम भक्त मोहे शरण मे लीजे,
       भाव सागर से तार ॥
       पवनसुत विनती बारम्बार ।

        

       हे दुःख भन्जन, मारुती नंदन,
       सुन लो मेरी पुकार ।
       पवनसुत विनती बारम्बार ॥

        

       हे दुःख भन्जन, मारुती नंदन,
       सुन लो मेरी पुकार ।
       पवनसुत विनती बारम्बार ॥
    """.trimIndent()

    private val HE_DUKH_BHANJAN_EN = """
        .. Chorus ..
       Hey dukh bhanjan Maruti Nandan,
       sun lo meri pukar Pawansut vinti baarambaar

       ast siddhi naw nidhi ke data
       dukhiyon ke tum bhagya vidhata
       Siya Ram ke kaj sawaren mera kar uddhar
       Pawansut vinti barambar

       Hey dukh bhanjan maruti nandan,
       sun lo meri pukar pawansut vinti baarambaar
       Pawansut vinti barambar

       aprampar hai shakti tumhari
       tum par reejhe awadh bihari
       bhakti bhav se dhyaoo tohe
       kar dukhho se par Pawansut vinti baarambaar

       Hey dukh bhanjan Maruti Nandan,
       sun lo meri pukar Pawansut vinti baarambaar
       Pawansut vinti barambar

       japu nirantar naam tihaara
       ab nahi chodun tera dwar
       Ram bhakt mohe sharan me lije
       bhav saagar se taar
       Pawansut vinti baarambaar

       Hey dukh bhanjan maruti nandan sun lo meri pukar
       Pawansut vinti baarambaar
    """.trimIndent()

    private val JAI_HO_JAI_HO_HI = """
       जय हो जय हो तुम्हारी जी बजरंग बली
       लेके शिव रूप आना गजब हो गया
       त्रेतायुग में थे तुम आये द्वापर में भी
       तेरा कलयुग में आना गजब गो गया ॥
       
       बचपन की कहानी निराली बड़ी
       जब लगी भूख हनुमत मचलने लगे
       फल समझ कर उड़े आप आकाश में
       तेरा सूरज को खाना गजब हो गया ॥

       कूदे लंका में जब मच गयी खलबली
       मारे चुनचुन कर असुरो को बजरंगबली
       मारडाले अच्छो को पटककर वही
       तेरा लंका जलाना गजब हो गया ॥

       आके शक्ति लगी जो लखनलाल को
       राम जी देख रोये लखनलाल को
       लेके संजीवन बूटी पवन वेग से
       पूरा पर्वत उठाना गजब हो गया ॥

       जब विभीषण संग बैठे थे श्री राम जी
       और चरनो में हाजिर थे हनुमान जी
       सुन के ताना विभीषण का अंजनी के लाल
       फाड़ सीना दिखाना गजब हो गया ॥

       जय हो जय हो तुम्हारी जी बजरंग बली
       लेके शिव रूप आना गजब हो गया
       त्रेतायुग में थे तुम आये द्वापर में भी
       तेरा कलयुग में आना गजब गो गया ॥
    """.trimIndent()

    private val JAI_HO_JAI_HO_EN = """
       Jai Ho Jai Ho Tumhari Ji Bajrang Bali
       Leke Shiv Roop Aana Gajab Ho Gaya
       Tretayug Mein the Tum Aaye Dwapar Mein Bhi
       Tera Kalayug Mein Aana Gajab Go Gaya ॥
       Bachpan Ki Kahani Nirali Badi
       Jab Lagi Bhookh Hanumat Machalne Lage
       Phal Samajh Kar Ude Aap Aakash Mein
       Tera Sooraj Ko Khana Gajab Ho Gaya ॥

       Kude Lanka Mein Jab Mach Gayi Khalbali
       Maare Chunchun Kar Asuro Ko Bajrangbali
       Mardaale Achchho Ko Patakkar Wahi
       Tera Lanka Jalana Gajab Ho Gaya ॥

       Aake Shakti Lagi Jo Lakhanlal Ko
       Ram Ji Dekh Roye Lakhanlal Ko
       Leke Sanjeevan Booti Pawan Veg Se
       Poora Parvat Uthana Gajab Ho Gaya ॥

       Jab Vibhishan Sang Baithe the Shri Ram Ji
       Aur Charno Mein Haajir the Hanuman Ji
       Sun Ke Taana Vibhishan Ka Anjani Ke Laal
       Phaad Seena Dikhana Gajab Ho Gaya ॥

       Jai Ho Jai Ho Tumhari Ji Bajrang Bali
       Leke Shiv Roop Aana Gajab Ho Gaya
       Tretayug Mein the Tum Aaye Dwapar Mein Bhi
       Tera Kalayug Mein Aana Gajab Go Gaya ॥
    """.trimIndent()

    private val TUNE_LANKA_JALAI_HI = """
        लांघे सात समंदर ओये क्या बात हो गई,
        तूने लंका जालाई करामात हो गई,
        आये बन के धुरंधर ओये क्या बात हो गई,
        तूने लंका जालाई करामात हो गई.....
        बाग़ उजाड़ा सारा नक्शा बिगाड़ा लंका को बनाया अखाड़ा,
        देख रावण ये नज़ारा हुआ गुस्से में लाल,
        स्वर्ण नगरी का मेरी किया किसने ये हाल,
        आया कहाँ से ये बन्दर ओये क्या बात हो गई,
        तूने लंका जालाई करामात हो गई.....

        मेघनाथ आया के बंदी बनाया दरबार में बजरंग लाया,
        देख कैसा तुझे दंड देते हैं हम,
        पूँछ इसकी जला दो ये सुनाया हुकुम,
        उड़ गए पूँछ जली लेकर ओये क्या बात हो गई,
        तूने लंका जालाई करामात हो गई.....

        लंका जलाई तबाही मचाई बजरंग ने शक्ति दिखाई,
        भागे बयभीत होके राक्षस इधर से उधर,
        रखते पैरों को कुंदन थे बजरंग जी पर,
        छुप गए सारे अंदर ओये क्या बात हो गई,
        तूने लंका जालाई करामात हो गई...
    """.trimIndent()

    private val TUNE_LANKA_JALAI_EN = """
      Langhe Saat Samandar Oye Kya Baat Ho Gai,
      Tune Lanka Jalai Karamat Ho Gai,
      Aaye Ban Ke Dhurandhar Oye Kya Baat Ho Gai,
      Tune Lanka Jalai Karamat Ho Gai.....
      Baag Ujada Saara Naksha Bigda Lanka Ko Banaya Akhada,
      Dekh Ravan Ye Nazara Hua Gusse Mein Laal,
      Swarn Nagri Ka Meri Kiya Kisne Ye Haal,
      Aaya Kahan Se Ye Bandar Oye Kya Baat Ho Gai,
      Tune Lanka Jalai Karamat Ho Gai.....

      Meghnath Aaya Ke Bandi Banaya Darbar Mein Bajrang Laaya,
      Dekh Kaisa Tujhe Dand Dete Hain Ham,
      Punchh Iski Jala Do Ye Sunaya Hukum,
      Ud Gaye Punchh Jali Lekar Oye Kya Baat Ho Gai,
      Tune Lanka Jalai Karamat Ho Gai.....

      Lanka Jalai Tabahi Machai Bajrang Ne Shakti Dikhai,
      Bhage Bayabhit Hoke Rakshas Idhar Se Udhar,
      Rakhte Pairon Ko Kundan the Bajrang Ji Par,
      Chhup Gaye Saare Andar Oye Kya Baat Ho Gai,
      Tune Lanka Jalai Karamat Ho Gai......
    """.trimIndent()

    private val CHHAM_CHHAM_NACHE_HI = """
       छम छम नाचे देखो वीर हनुमाना
       छम छम नाचे देखो वीर हनुमाना
       कहते लोग इसे राम का दिवाना
       छम छम नाचे देखो वीर हनुमाना
       पाँव में घूंघरु बांध के नाचे
       राम जी का नाम इसे प्यारा लागे
       राम ने भी देखो इसे खुब पहचाना
       ॥ छम छम नाचे देखो वीर हनुमाना...॥

       जहाँ जहाँ कीर्तन होता श्रीराम का
       लगता हैं पहरा वहाँ वीर हनुमान का
       राम के चरण में हैं इनका ठिकाना
       ॥ छम छम नाचे देखो वीर हनुमाना...॥

       नाच नाच देखो श्रीराम को रिझाये
       बनवारी देखो नाचता ही जाये
       भक्तों में भक्त बडा दुनियाँ ने माना
       ॥ छम छम नाचे देखो वीर हनुमाना...॥

       छम छम नाचे देखो वीर हनुमाना
       कहते लोग इसे राम का दिवाना
       छम छम नाचे देखो वीर हनुमाना
    """.trimIndent()

    private val CHHAM_CHHAM_NACHE_EN = """
       Cham Cham Nache Dekho Veer Hanumana
       Cham Cham Nache Dekho Veer Hanumana
       Kahate Log Ise Ram Ka Deewana
       Cham Cham Nache Dekho Veer Hanumana
       Paon Mein Ghungroo Baandh Ke Nache
       Ram Ji Ka Naam Ise Pyara Lage
       Ram Ne Bhi Dekho Ise Khub Pahachana
       ॥ Cham Cham Nache Dekho Veer Hanumana… ॥

       Jahan Jahan Keertan Hota Shriram Ka
       Lagta Hain Pahara Wahan Veer Hanuman Ka
       Ram Ke Charan Mein Hain Inka Thikana
       ॥ Cham Cham Nache Dekho Veer Hanumana… ॥

       Nach Nach Dekho Shriram Ko Rijhaye
       Banvari Dekho Nachta Hi Jaye
       Bhakton Mein Bhakt Bada Duniyan Ne Mana
       ॥ Cham Cham Nache Dekho Veer Hanumana… ॥

       Cham Cham Nache Dekho Veer Hanumana
       Kahate Log Ise Ram Ka Deewana
       Cham Cham Nache Dekho Veer Hanumana
    """.trimIndent()

    private val JAI_HANUMAN_GOSAI_HI = """
      बेगी हरो हनुमान महाप्रभु
      जो कछु संकट होय हमारो
      कौन सो संकट मोर गरीब को
      जो तुम से नहीं जात है टारो ।

      जय जय जय हनुमान गोसाई
      कृपा करो महाराज ।
      जय जय जय हनुमान गोसाई
      कृपा करो महाराज ।

      तन में तुम्हरे शक्ति विराजे
      मन भक्ति से भीना
      जो जन तुम्हरी शरण में आये
      जो जन तुम्हरी शरण में आये
      दुख दरद हर लीना हनुमत
      दुख दरद हर लीना

      महावीर प्रभु हम दुखियन के
      तुम हो गरीब निवाज हनुमत
      तुम हो गरीब निवाज हनुमत
      जय जय जय हनुमान गोसाई
      कृपा करो महाराज ।

      जय जय जय हनुमान गोसाई
      कृपा करो महाराज ।

      राम लखन वैदेही तुम पर
      सदा रहे हर्षाये
      हृदय चीर के राम सिया का
      हृदय चीर के राम सिया का
      दर्शन दिया कराए हनुमत
      दर्शन दिया कराए

      दोऊ कर जोड़ अरज हनुमंता
      कहियो प्रभु से आज हनुमत
      कहियो प्रभु से आज
      जय जय जय हनुमान गोसाई
      कृपा करो महाराज ।

      जय जय जय हनुमान गोसाई
      कृपा करो महाराज ।

      राम भजन के तुम हो रसिया
      जाने दुनिया सारी
      वंदन करते तेरा हनुमत
      वंदन करते तेरा हनुमत
      इस जग के नर नारी
      इस जग के नर नारी
      राम नाम जप के हनुमंता
      बने भक्त सरताज हनुमत
      बने भक्त सरताज ।

      जय जय जय हनुमान गोसाई
      कृपा करो महाराज
      जय जय जय हनुमान गोसाई
      कृपा करो महाराज ।
    """.trimIndent()

    private val JAI_HANUMAN_GOSAI_EN = """
        
        begi haro hanuman mahaprabhu
        jo kachhu sankat hoy hamaaro
        kaun so sankat mor gareeb ko
        jo tum se nahin jaat hai taaro

        jai jai jai hanuman gosai
        kripa karo maharaj
        jai jai jai hanuman gosai
        kripa karo maharaj

        tan mein tumhare shakti viraaje
        man bhakti se bheena
        jo jan tumhari sharan mein aaye
        jo jan tumhari sharan mein aaye
        duhkh darad har leena hanumat
        duhkh darad har leena

        mahaaveer prabhu ham dukhiyan ke
        tum ho gareeb nivaaj hanumat
        tum ho gareeb nivaaj
        jai jai jai hanuman gosai
        kripa karo maharaj

        jai jai jai hanuman gosai
        kripa karo maharaj

        raam lakhan vaidehee tum par
        sada rahe harshaaye
        hrday cheer ke raam siya ka
        hrday cheer ke raam siya ka
        darshan diya karae hanumat
        darshan diya karae

        dooo kar jod araj hanumanta
        kahiyo prabhu se aaj hanumat
        kahiyo prabu se aaj
        jai jai jai hanuman gosai
        kripa karo maharaj

        jai jai jai hanuman gosai
        kripa karo maharaj

        raam bhajan ke tum ho rasiya
        jaane duniya saaree
        vandan karate tera hanumat
        vandan karate tera hanumat
        is jag ke nar naaree
        is jag ke nar naaree
        raam naam jap ke hanumanta
        bane bhakt sarataaj hanumat
        bane bhakt sarataaj

        jai jai jai hanuman gosai
        kripa karo maharaj
        jai jai jai hanuman gosai
        kripa karo maharaj
    """.trimIndent()

    private val ANJANI_KA_LALA_HI = """
    अंजनी के लाला लिरिक्स हिंदी में (Anjani Ke Lala Lyrics in Hindi)
    माँ अंजनी के लाला तेरी महिमा बड़ी
    हम सब मिल गावे महिमा तेरी
    माँ अंजनी के लाला तेरी महिमा बड़ी

    तेरे मंदिर की छवि न्यारी बड़ी तेरा नाम जपु मैं घड़ी घड़ी
    माँ अंजनी के लाला तेरी महिमा बड़ी

    बाबा जब से आया मैं तेरी गली
    खुशियाँ की लगा दी तूने झड़ी
    माँ अंजनी के लाला तेरी महिमा बड़ी

    बाबा कलयुग में तेरी खुबे चली
    जो दर तेरे आया तूने झोली भरी ,
    माँ अंजनी के लाला तेरी महिमा बड़ी

    अमित आया दर पे तेरे बलजीत जलावे ज्योत तेरी
    माँ अंजनी के लाला तेरी महिमा बड़ी

    माँ अंजनी के लाला तेरी महिमा बड़ी
    हम सब मिल गावे महिमा तेरी
    माँ अंजनी के लाला तेरी महिमा बड़ी
    """.trimIndent()

    private val ANJANI_KA_LALA_EN = """
       ma anjani ke laala teri mahima badee
       ham sab mil gaave mahima teree
       ma anjani ke laala teri mahima badee

       tere mandir ki chhavi nyaari badi tera naam japu mainghadi ghadee
       ma anjani ke laala teri mahima badee

       baaba jab se aaya mainteri galee
       khushiyaan ki laga di toone jhadee
       ma anjani ke laala teri mahima badee

       baaba kalayug me teri khube chalee
       jo dar tere aaya toone jholi bhari ,
       ma anjani ke laala teri mahima badee

       amit aaya dar pe tere balajeet jalaave jyot teree
       ma anjani ke laala teri mahima badee

       ma anjani ke laala teri mahima badee
       ham sab mil gaave mahima teree
       ma anjani ke laala teri mahima badee


    """.trimIndent()
}
