package com.example.hanumanchalisaapp
import android.view.WindowManager
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.WindowCompat
import com.example.hanumanchalisaapp.databinding.Activity108NaamBinding

class OneZeroEightNaamActivity : AppCompatActivity() {

    private lateinit var binding: Activity108NaamBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. ViewBinding inflate karein
        binding = Activity108NaamBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 2. Status Bar Orange karein
        WindowCompat.setDecorFitsSystemWindows(window, true)
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)

        window.statusBarColor = Color.parseColor("#E65100")
        val decorView = window.decorView
        val windowInsetsController = androidx.core.view.WindowInsetsControllerCompat(window, decorView)
        windowInsetsController.isAppearanceLightStatusBars = false

        // 3. Data list taiyar karein
        val dataList = mutableListOf<NaamData>()
        dataList.add(NaamData("1.", "Om Anjaneyaya Namaha", "ॐ आञ्जनेयाय नमः"))
        dataList.add(NaamData("2.", "Om Mahaveeraya Namaha", "ॐ महावीरय नमः"))
        dataList.add(NaamData("3.", "Om Hanumate Namaha", "ॐ हनुमते नमः"))
        // 4 se 108 tak baaki ke naam
        dataList.add(NaamData("4.", "Om Vayututaya Namaha", "ॐ वायुपुत्राय नमः"))
        dataList.add(NaamData("5.", "Om Mahabalaaya Namaha", "ॐ महाबलाय नमः"))
        dataList.add(NaamData("6.", "Om Rameshwaraya Namaha", "ॐ रामेश्वराय नमः"))
        dataList.add(NaamData("7.", "Om Phalgunasakhaaya Namaha", "ॐ फाल्गुनसखाय नमः"))
        dataList.add(NaamData("8.", "Om Pingakshaaya Namaha", "ॐ पिङ्गाक्षाय नमः"))
        dataList.add(NaamData("9.", "Om Amitavikramaaya Namaha", "ॐ अमितविक्रमाय नमः"))
        dataList.add(NaamData("10.", "Om Uddhikramanaaya Namaha", "ॐ उदधिक्रमणाय नमः"))
        dataList.add(NaamData("11.", "Om Sitashokanivashakaya Namaha", "ॐ सीताशोकविनाशकाय नमः"))
        dataList.add(NaamData("12.", "Om Lakshmanapranadata Namaha", "ॐ लक्ष्मणप्राणदात्रे नमः"))
        dataList.add(NaamData("13.", "Om Dashagrivadarphaya Namaha", "ॐ दशग्रीवदर्पहाय नमः"))
        dataList.add(NaamData("14.", "Om Vanaraya Namaha", "ॐ वानराय नमः"))
        dataList.add(NaamData("15.", "Om Kesarinandanaya Namaha", "ॐ केसरिनन्दनाय नमः"))
        dataList.add(NaamData("16.", "Om Sugrivasachivaya Namaha", "ॐ सुग्रीवसचिवाय नमः"))
        dataList.add(NaamData("17.", "Om Dhiraya Namaha", "ॐ धीराय नमः"))
        dataList.add(NaamData("18.", "Om Shuraya Namaha", "ॐ शूराय नमः"))
        dataList.add(NaamData("19.", "Om Daityakulantakaya Namaha", "ॐ दैत्यकुलान्तकाय नमः"))
        dataList.add(NaamData("20.", "Om Surasarchitaya Namaha", "ॐ सुरार्चिताय नमः"))
        dataList.add(NaamData("21.", "Om Mahatejase Namaha", "ॐ महातेजसे नमः"))
        dataList.add(NaamData("22.", "Om Ramasakhaya Namaha", "ॐ रामसखाय नमः"))
        dataList.add(NaamData("23.", "Om Devarshaye Namaha", "ॐ देवर्षये नमः"))
        dataList.add(NaamData("24.", "Om Mahadevaya Namaha", "ॐ महादेवाय नमः"))
        dataList.add(NaamData("25.", "Om Bhaktavatsalaya Namaha", "ॐ भक्तवत्सलाय नमः"))
        dataList.add(NaamData("26.", "Om Sanjivanapranahartre Namaha", "ॐ सञ्जीवननगहर्त्रे नमः"))
        dataList.add(NaamData("27.", "Om Suchaye Namaha", "ॐ शुचये नमः"))
        dataList.add(NaamData("28.", "Om Vagmine Namaha", "ॐ वाग्मिने नमः"))
        dataList.add(NaamData("29.", "Om Dridhavrataya Namaha", "ॐ दृढव्रताय नमः"))
        dataList.add(NaamData("30.", "Om Kalaneimipramathanaya Namaha", "ॐ कालनेमिप्रमथनाय नमः"))
        dataList.add(NaamData("31.", "Om Hanumate Namaha", "ॐ हनुमते नमः"))
        dataList.add(NaamData("32.", "Om Anjaneyaya Namaha", "ॐ आञ्जनेयाय नमः"))
        dataList.add(NaamData("33.", "Om Mahaviraya Namaha", "ॐ महावीराय नमः"))
        dataList.add(NaamData("34.", "Om Shauraye Namaha", "ॐ शौरये नमः"))
        dataList.add(NaamData("35.", "Om Balabhimaya Namaha", "ॐ बलभीमाय नमः"))
        dataList.add(NaamData("36.", "Om Pingakshaya Namaha", "ॐ पिङ्गाक्षाय नमः"))
        dataList.add(NaamData("37.", "Om Amitavikramaya Namaha", "ॐ अमितविक्रमाय नमः"))
        dataList.add(NaamData("38.", "Om Uddhikramanaya Namaha", "ॐ उदधिक्रमणाय नमः"))
        dataList.add(NaamData("39.", "Om Sitashokanivashakaya Namaha", "ॐ सीताशोकविनाशकाय नमः"))
        dataList.add(NaamData("40.", "Om Lakshmanapranadata Namaha", "ॐ लक्ष्मणप्राणदात्रे नमः"))
        dataList.add(NaamData("41.", "Om Dashagrivadarphaya Namaha", "ॐ दशग्रीवदर्पहाय नमः"))
        dataList.add(NaamData("42.", "Om Vanaraya Namaha", "ॐ वानराय नमः"))
        dataList.add(NaamData("43.", "Om Kesarinandanaya Namaha", "ॐ केसरिनन्दनाय नमः"))
        dataList.add(NaamData("44.", "Om Sugrivasachivaya Namaha", "ॐ सुग्रीवसचिवाय नमः"))
        dataList.add(NaamData("45.", "Om Dhiraya Namaha", "ॐ धीराय नमः"))
        dataList.add(NaamData("46.", "Om Shuraya Namaha", "ॐ शूराय नमः"))
        dataList.add(NaamData("47.", "Om Daityakulantakaya Namaha", "ॐ दैत्यकुलान्तकाय नमः"))
        dataList.add(NaamData("48.", "Om Surasarchitaya Namaha", "ॐ सुरार्चिताय नमः"))
        dataList.add(NaamData("49.", "Om Mahatejase Namaha", "ॐ महातेजसे नमः"))
        dataList.add(NaamData("50.", "Om Ramasakhaya Namaha", "ॐ रामसखाय नमः"))
        dataList.add(NaamData("51.", "Om Devarshaye Namaha", "ॐ देवर्षये नमः"))
        dataList.add(NaamData("52.", "Om Mahadevaya Namaha", "ॐ महादेवाय नमः"))
        dataList.add(NaamData("53.", "Om Bhaktavatsalaya Namaha", "ॐ भक्तवत्सलाय नमः"))
        dataList.add(NaamData("54.", "Om Sanjivanapranahartre Namaha", "ॐ सञ्जीवननगहर्त्रे नमः"))
        dataList.add(NaamData("55.", "Om Suchaye Namaha", "ॐ शुचये नमः"))
        dataList.add(NaamData("56.", "Om Vagmine Namaha", "ॐ वाग्मिने नमः"))
        dataList.add(NaamData("57.", "Om Dridhavrataya Namaha", "ॐ दृढव्रताय नमः"))
        dataList.add(NaamData("58.", "Om Kalaneimipramathanaya Namaha", "ॐ कालनेमिप्रमथनाय नमः"))
        dataList.add(NaamData("59.", "Om Jitendriyaya Namaha", "ॐ जितेन्द्रियाय नमः"))
        dataList.add(NaamData("60.", "Om Akshantakaya Namaha", "ॐ अक्षन्तकाय नमः"))
        dataList.add(NaamData("61.", "Om Kanchanabhaya Namaha", "ॐ काञ्चनाभाय नमः"))
        dataList.add(NaamData("62.", "Om Panchavaktraya Namaha", "ॐ पञ्चवक्त्राय नमः"))
        dataList.add(NaamData("63.", "Om Paratantranivashakaya Namaha", "ॐ परयन्त्रविनाशकाय नमः"))
        dataList.add(NaamData("64.", "Om Pavanaatmajaya Namaha", "ॐ पवनात्मजाय नमः"))
        dataList.add(NaamData("65.", "Om Parthasarthaye Namaha", "ॐ पार्थसारथये नमः"))
        dataList.add(NaamData("66.", "Om Parashatrunivashakaya Namaha", "ॐ परशत्रुविनाशकाय नमः"))
        dataList.add(NaamData("67.", "Om Bhaktavatsalaya Namaha", "ॐ भक्तवत्सलाय नमः"))
        dataList.add(NaamData("68.", "Om Mahatejase Namaha", "ॐ महातेजसे नमः"))
        dataList.add(NaamData("69.", "Om Sarvarogaharaya Namaha", "ॐ सर्वरोगहराय नमः"))
        dataList.add(NaamData("70.", "Om Sarvavidyasampattaye Namaha", "ॐ सर्वविद्यासम्पत्तये नमः"))
        dataList.add(NaamData("71.", "Om Sarvamantraswarupaya Namaha", "ॐ सर्वमन्त्रस्वरूपाय नमः"))
        dataList.add(NaamData("72.", "Om Sarvayantratmakaya Namaha", "ॐ सर्वयन्त्रात्मकाय नमः"))
        dataList.add(NaamData("73.", "Om Sarvatantrarupine Namaha", "ॐ सर्वतन्त्ररूपिणे नमः"))
        dataList.add(NaamData("74.", "Om Sarvavyadhinivashakaya Namaha", "ॐ सर्वव्याधिविनाशकाय नमः"))
        dataList.add(NaamData("75.", "Om Sarvabhavanashakaya Namaha", "ॐ सर्वभयविनाशकाय नमः"))
        dataList.add(NaamData("76.", "Om Sarvashatruvinashakaya Namaha", "ॐ सर्वशत्रुविनाशकाय नमः"))
        dataList.add(NaamData("77.", "Om Sarvakashtaharaya Namaha", "ॐ सर्वकष्टहराय नमः"))
        dataList.add(NaamData("78.", "Om Sarvashreyapradaya Namaha", "ॐ सर्वश्रेयप्रदाय नमः"))
        dataList.add(NaamData("79.", "Om Sarvabhishtapradaya Namaha", "ॐ सर्वाभीष्टप्रदाय नमः"))
        dataList.add(NaamData("80.", "Om Sarvasiddhipradaya Namaha", "ॐ सर्वसिद्धिप्रदाय नमः"))
        dataList.add(NaamData("81.", "Om Sarvashaktipradaya Namaha", "ॐ सर्वशक्तिप्रदाय नमः"))
        dataList.add(NaamData("82.", "Om Sarvavyadhinivashakaya Namaha", "ॐ सर्वव्याधिविनाशकाय नमः"))
        dataList.add(NaamData("83.", "Om Sarvabhavanashakaya Namaha", "ॐ सर्वभयविनाशकाय नमः"))
        dataList.add(NaamData("84.", "Om Sarvashatruvinashakaya Namaha", "ॐ सर्वशत्रुविनाशकाय नमः"))
        dataList.add(NaamData("85.", "Om Sarvakashtaharaya Namaha", "ॐ सर्वकष्टहराय नमः"))
        dataList.add(NaamData("86.", "Om Sarvashreyapradaya Namaha", "ॐ सर्वश्रेयप्रदाय नमः"))
        dataList.add(NaamData("87.", "Om Sarvabhishtapradaya Namaha", "ॐ सर्वाभीष्टप्रदाय नमः"))
        dataList.add(NaamData("88.", "Om Sarvasiddhipradaya Namaha", "ॐ सर्वसिद्धिप्रदाय नमः"))
        dataList.add(NaamData("89.", "Om Sarvashaktipradaya Namaha", "ॐ सर्वशक्तिप्रदाय नमः"))
        dataList.add(NaamData("90.", "Om Bhaktavatsalaya Namaha", "ॐ भक्तवत्सलाय नमः"))
        dataList.add(NaamData("91.", "Om Mahatejase Namaha", "ॐ महातेजसे नमः"))
        dataList.add(NaamData("92.", "Om Sarvarogaharaya Namaha", "ॐ सर्वरोगहराय नमः"))
        dataList.add(NaamData("93.", "Om Sarvavidyasampattaye Namaha", "ॐ सर्वविद्यासम्पत्तये नमः"))
        dataList.add(NaamData("94.", "Om Sarvamantraswarupaya Namaha", "ॐ सर्वमन्त्रस्वरूपाय नमः"))
        dataList.add(NaamData("95.", "Om Sarvayantratmakaya Namaha", "ॐ सर्वयन्त्रात्मकाय नमः"))
        dataList.add(NaamData("96.", "Om Sarvatantrarupine Namaha", "ॐ सर्वतन्त्ररूपिणे नमः"))
        dataList.add(NaamData("97.", "Om Sarvavyadhinivashakaya Namaha", "ॐ सर्वव्याधिविनाशकाय नमः"))
        dataList.add(NaamData("98.", "Om Sarvabhavanashakaya Namaha", "ॐ सर्वभयविनाशकाय नमः"))
        dataList.add(NaamData("99.", "Om Sarvashatruvinashakaya Namaha", "ॐ सर्वशत्रुविनाशकाय नमः"))
        dataList.add(NaamData("100.", "Om Sarvakashtaharaya Namaha", "ॐ सर्वकष्टहराय नमः"))
        dataList.add(NaamData("101.", "Om Sarvashreyapradaya Namaha", "ॐ सर्वश्रेयप्रदाय नमः"))
        dataList.add(NaamData("102.", "Om Sarvabhishtapradaya Namaha", "ॐ सर्वाभीष्टप्रदाय नमः"))
        dataList.add(NaamData("103.", "Om Sarvasiddhipradaya Namaha", "ॐ सर्वसिद्धिप्रदाय नमः"))
        dataList.add(NaamData("104.", "Om Sarvashaktipradaya Namaha", "ॐ सर्वशक्तिप्रदाय नमः"))
        dataList.add(NaamData("105.", "Om Ramaswamye Namaha", "ॐ रामस्वाम्य नमः"))
        dataList.add(NaamData("106.", "Om Mahatapasvaye Namaha", "ॐ महातपस्वये नमः"))
        dataList.add(NaamData("107.", "Om Lankadahaakaaya Namaha", "ॐ लङ्कादहाकाय नमः"))
        dataList.add(NaamData("108.", "Om Bhaktatapatrayahantre Namaha", "ॐ भक्ततापत्रयहन्त्रे नमः"))

        // 4. ViewPager Adapter link karein
        binding.viewPager.adapter = NaamAdapter(dataList)

        // 5. Drawer open button check
        binding.ivMenu.setOnClickListener {
            binding.drawerLayout.openDrawer(GravityCompat.END)
        }
// Language Selector Logic
        binding.tvLanguage.setOnClickListener { view ->
            val popup = android.widget.PopupMenu(this, view)
            popup.menu.add("English")
            popup.menu.add("Hindi")
            popup.setOnMenuItemClickListener { menuItem ->
                val selectedLang = menuItem.title.toString()
                if (selectedLang == "Hindi") {
                    binding.tvLanguage.text = "Hi▼"
                    binding.tvTitle.text = "हनुमान जी के १०८ नाम"
                    // Adapter ko batayein ki Hindi dikhana hai
                    (binding.viewPager.adapter as? NaamAdapter)?.setLanguage("Hindi")
                } else {
                    binding.tvLanguage.text = "En▼"
                    binding.tvTitle.text = "108 Names of Hanuman"
                    // Adapter ko batayein ki English dikhana hai
                    (binding.viewPager.adapter as? NaamAdapter)?.setLanguage("English")
                }
                true
            }
            popup.show()
        }
        setupDrawer()
    }

    private fun setupDrawer() {
        val navView = binding.navigationView
        if (navView.headerCount > 0) {
            val header = navView.getHeaderView(0)

            // Dashboard Click
            header.findViewById<View>(R.id.navDrawerDashboard)?.setOnClickListener {
                startActivity(Intent(this, HanumanChalisaActivity::class.java))

            }

            // Paath Click
            header.findViewById<View>(R.id.navDrawerPaath)?.setOnClickListener {
                startActivity(Intent(this, PaathActivity::class.java))

            }


            header.findViewById<View>(R.id.navDrawer108Naam)?.setOnClickListener {
                binding.drawerLayout.closeDrawers()
            }
            header.findViewById<View>(R.id.navDrawerBhajan)?.setOnClickListener {
                startActivity(Intent(this, HanumanChalisaActivity::class.java))

            }
            header.findViewById<View>(R.id.navDrawerHindiCalander)?.setOnClickListener {
                startActivity(Intent(this, HanumanChalisaActivity::class.java))

            }
            header.findViewById<View>(R.id.navDrawerWallpaper)?.setOnClickListener {
                startActivity(Intent(this, HanumanChalisaActivity::class.java))

            }
            //header.findViewById<View>(R.id.navDrawerSticker)?.setOnClickListener {
            //    startActivity(Intent(this, StickerActivity::class.java))
           // }
        }
    }
}