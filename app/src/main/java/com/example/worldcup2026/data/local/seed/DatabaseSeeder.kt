package com.example.worldcup2026.data.local.seed

import com.example.worldcup2026.data.local.dao.SectionDao
import com.example.worldcup2026.data.local.dao.StickerDao
import com.example.worldcup2026.data.local.dao.TeamDao
import com.example.worldcup2026.data.local.entity.SectionEntity
import com.example.worldcup2026.data.local.entity.SectionType
import com.example.worldcup2026.data.local.entity.StickerEntity
import com.example.worldcup2026.data.local.entity.StickerType
import com.example.worldcup2026.data.local.entity.TeamEntity
import javax.inject.Inject

class DatabaseSeeder @Inject constructor(
    private val sectionDao: SectionDao,
    private val teamDao: TeamDao,
    private val stickerDao: StickerDao
) {
    suspend fun seedIfEmpty() {
        val sectionCount = sectionDao.getCount()
        val stickerCount = stickerDao.getCount()
        if (sectionCount >= 14 && stickerCount >= 992) return
        sectionDao.deleteAll()
        seedAll()
    }

    private suspend fun seedAll() {
        seedFWC()
        seedCocaCola()
        seedGroupA()
        seedGroupB()
        seedGroupC()
        seedGroupD()
        seedGroupE()
        seedGroupF()
        seedGroupG()
        seedGroupH()
        seedGroupI()
        seedGroupJ()
        seedGroupK()
        seedGroupL()
    }

    // ── FWC — Introduction + World Cup History ──────────────────
    private suspend fun seedFWC() {
        val sectionId = insertSection("FWC — Introduction & History", SectionType.INTRO, 0)
        stickerDao.insertAll(listOf(
            s(null, "FWC00",    0,  "Panini Logo",                        StickerType.SPECIAL),
            s(null, "FWC1",  1,  "Official Emblem",                    StickerType.SPECIAL),
            s(null, "FWC2",  2,  "Official Emblem",                    StickerType.SPECIAL),
            s(null, "FWC3",  3,  "Official Mascots",                   StickerType.SPECIAL),
            s(null, "FWC4",  4,  "Official Slogan",                    StickerType.SPECIAL),
            s(null, "FWC5",  5,  "Official Ball",                      StickerType.SPECIAL),
            s(null, "FWC6",  6,  "Canada - Host Countries & Cities",   StickerType.SPECIAL),
            s(null, "FWC7",  7,  "Mexico - Host Countries & Cities",   StickerType.SPECIAL),
            s(null, "FWC8",  8,  "USA - Host Countries & Cities",      StickerType.SPECIAL),
            s(null, "FWC9",  9,  "Italy - World Cup History",          StickerType.SPECIAL),
            s(null, "FWC10", 10, "Brazil - World Cup History",         StickerType.SPECIAL),
            s(null, "FWC11", 11, "Switzerland - World Cup History",    StickerType.SPECIAL),
            s(null, "FWC12", 12, "Chile - World Cup History",          StickerType.SPECIAL),
            s(null, "FWC13", 13, "Germany - World Cup History",        StickerType.SPECIAL),
            s(null, "FWC14", 14, "Mexico - World Cup History",    StickerType.SPECIAL),
            s(null, "FWC15", 15, "USA - World Cup History",            StickerType.SPECIAL),
            s(null, "FWC16", 16, "Korea/Japan - World Cup History",    StickerType.SPECIAL),
            s(null, "FWC17", 17, "Germany - World Cup History",        StickerType.SPECIAL),
            s(null, "FWC18", 18, "Brazil - World Cup History",         StickerType.SPECIAL),
            s(null, "FWC19", 19, "Qatar - World Cup History",          StickerType.SPECIAL),
        ))
    }

    // ── COCA-COLA CC1–CC12 ──────────────────────────────────────
    private suspend fun seedCocaCola() {
        val sectionId = insertSection("Coca-Cola", SectionType.COCA_COLA, 1)
        stickerDao.insertAll(listOf(
            s(null, "CC1",  1,  "Lamine Yamal (Spain)",          StickerType.SPECIAL),
            s(null, "CC2",  2,  "Joshua Kimmich (Germany)",      StickerType.SPECIAL),
            s(null, "CC3",  3,  "Eduardo Camavinga (France)",    StickerType.SPECIAL),
            s(null, "CC4",  4,  "Josko Gvardiol (Croatia)",      StickerType.SPECIAL),
            s(null, "CC5",  5,  "Federico Valverde (Uruguay)",   StickerType.SPECIAL),
            s(null, "CC6",  6,  "Virgil van Dijk (Netherlands)", StickerType.SPECIAL),
            s(null, "CC7",  7,  "Alphonso Davies (Canada)",      StickerType.SPECIAL),
            s(null, "CC8",  8,  "Raul Jimenez (Mexico)",         StickerType.SPECIAL),
            s(null, "CC9",  9,  "William Saliba (France)",       StickerType.SPECIAL),
            s(null, "CC10", 10, "Lautaro Martinez (Argentina)", StickerType.SPECIAL),
            s(null, "CC11", 11, "Harry Kane (England)",          StickerType.SPECIAL),
            s(null, "CC12", 12, "Antonee Robinson (USA)",        StickerType.SPECIAL),
        ))
    }

    // ── GRUPA A: MEX, RSA, KOR, CZE ────────────────────────────
    private suspend fun seedGroupA() {
        val secId = insertSection("Grupa A", SectionType.GROUP, 2)

        insertTeam(secId, "MEX", "Mexico", "🇲🇽", 0, listOf(
            "Luis Malagon","Johan Vasquez","Jorge Sanchez","Cesar Montes",
            "Jesus Gallardo","Israel Reyes","Diego Lainez","Carlos Rodriguez",
            "Edson Alvarez","Orbelin Pineda","Marcel Ruiz",
            "Erick Sanchez","Hirving Lozano","Santiago Gimenez","Raul Jimenez",
            "Alexis Vega","Roberto Alvarado","Cesar Huerta"
        ))
        insertTeam(secId, "RSA", "South Africa", "🇿🇦", 1, listOf(
            "Ronwen Williams","Sipho Chaine","Aubrey Modiba","Samukele Kabini",
            "Mbekezeli Mbokazi","Khulumani Ndamane","Siyabonga Ngezana","Khuliso Mudau",
            "Nkosinathi Sibisi","Teboho Mokoena","Thalente Mbatha",
            "Bathasi Aubaas","Yaya Sithole","Sipho Mbule","Lyle Foster",
            "Iqraam Rayners","Mohau Nkota","Oswin Appollis"
        ))
        insertTeam(secId, "KOR", "South Korea", "🇰🇷", 2, listOf(
            "Hyeonwoo Jo","Seunggyu Kim","Minjae Kim","Yumin Cho",
            "Youngwoo Seol","Hanbeom Lee","Taeseok Lee","Myungjae Lee",
            "Jaesung Lee","Inbeom Hwang","Kangin Lee",
            "Seungho Paik","Jens Castrop","Donggyeong Lee","Guesung Cho",
            "Heungmin Son","Heechan Hwang","Hyeongyu Oh"
        ))
        insertTeam(secId, "CZE", "Czechia", "🇨🇿", 3, listOf(
            "Matej Kovar","Jindrich Stanek","Ladislav Krejci","Vladimir Coufal",
            "Jaroslav Zeleny","Tomas Holes","David Zima","Michal Sadilek",
            "Lukas Provod","Lukas Cerv","Tomas Soucek",
            "Pavel Sulc","Matej Vydra","Vasil Kusej","Tomas Chory",
            "Vaclav Cerny","Adam Hlozek","Patrik Schick"
        ))
    }

    // ── GRUPA B: CAN, BIH, QAT, SUI ────────────────────────────
    private suspend fun seedGroupB() {
        val secId = insertSection("Grupa B", SectionType.GROUP, 3)

        insertTeam(secId, "CAN", "Canada", "🇨🇦", 0, listOf(
            "Dayne St.Clair","Alphonso Davies","Alistair Johnston","Samuel Adekugbe",
            "Richie Laryea","Derek Cornelius","Moise Bombito","Kamal Miller",
            "Stephen Eustaquio","Ismael Kone","Jonathan Osorio",
            "Jacob Shaffelburg","Mathieu Choiniere","Niko Sigur","Tajon Buchanan",
            "Liam Millar","Cyle Larin","Jonathan David"
        ))
        insertTeam(secId, "BIH", "Bosnia and Herzegovina", "🇧🇦", 1, listOf(
            "Nikola Vasilj","Amar Dedic","Sead Kolasinac","Tarik Muharemovic",
            "Nihad Mujakic","Nikola Katic","Amir Hadziahmetovic","Benjamin Tahirovic",
            "Armin Gigovic","Ivan Sunjic","Ivan Basic",
            "Dzenis Burnic","Esmir Bajraktarevic","Amar Memic","Ermedin Demirovic",
            "Edin Dzeko","Samed Bazdar","Haris Tabakovic"
        ))
        insertTeam(secId, "QAT", "Qatar", "🇶🇦", 2, listOf(
            "Meshaal Barsham","Sultan Albrake","Lucas Mendes","Homam Ahmed",
            "Boualem Khoukhi","Pedro Miguel","Tarek Salman","Mohamed Mannai",
            "Karim Boudiaf","Assim Madibo","Ahmed Fatehi",
            "Mohammed Waad","Abdulaziz Hatem","Hassan Al Haydos","Edmilson Junior",
            "Akram Hassan Afif","Ahmed Al Ganehi","Almoez Ali"
        ))
        insertTeam(secId, "SUI", "Switzerland", "🇨🇭", 3, listOf(
            "Gregor Kobel","Yvon Mvogo","Manuel Akanji","Ricardo Rodriguez",
            "Nico Elvedi","Aurele Amenda","Silvan Widmer","Granit Xhaka",
            "Denis Zakaria","Remo Freuler","Fabian Rieder",
            "Ardon Jashari","Johan Manzambi","Michel Aebischer","Breel Embolo",
            "Ruben Vargas","Dan Ndoye","Zeki Amdouni"
        ))
    }

    // ── GRUPA C: BRA, MAR, HAI, SCO ────────────────────────────
    private suspend fun seedGroupC() {
        val secId = insertSection("Grupa C", SectionType.GROUP, 4)

        insertTeam(secId, "BRA", "Brazil", "🇧🇷", 0, listOf(
            "Alisson","Bento","Marquinhos","Eder Militao",
            "Gabriel Magalhaes","Danilo","Wesley","Lucas Paqueta",
            "Casemiro","Bruno Guimaraes","Luiz Henrique",
            "Vinicius Junior","Rodrygo","Joao Pedro","Matheus Cunha",
            "Gabriel Martinelli","Raphinha","Estevao"
        ))
        insertTeam(secId, "MAR", "Morocco", "🇲🇦", 1, listOf(
            "Yassine Bounou","Munir El Kajoui","Achraf Hakimi","Noussair Mazraoui",
            "Nayef Aguerd","Roman Saiss","Jawad El Yamio","Adam Masina",
            "Sofyan Amrabat","Azzedine Ounahi","Eliesse Ben Seghir",
            "Bilal El Khannouss","Ismael Saibari","Youssef En Nesyri","Abde Ezzalzouli",
            "Soufiane Rahimi","Brahim Diaz","Ayoub El Kaabi"
        ))
        insertTeam(secId, "HAI", "Haiti", "🇭🇹", 2, listOf(
            "Johny Placide","Carlens Arcus","Martin Experience","Jean Kevin Duverne",
            "Ricardo Adé","Duke Lacroix","Garven Metusala","Hannes Delcroix",
            "Leverton Pierre","Danley Jean Jacques","Jean Ricner Bellegarde",
            "Christopher Attys","Derrick Etienne Jr","Josue Casimir","Ruben Providence",
            "Duckens Nazon","Louicius Deedson","Frantzdy Pierrot"
        ))
        insertTeam(secId, "SCO", "Scotland", "🏴󠁧󠁢󠁳󠁣󠁴󠁿", 3, listOf(
            "Angus Gunn","Jack Hendry","Kieran Tierney","Aaron Hickey",
            "Andrew Robertson","Scott McKenna","John Souttar","Anthony Ralston",
            "Grant Hanley","Scott McTominay","Billy Gilmour",
            "Lewis Ferguson","Ryan Christie","Kenny McLean","John McGinn",
            "Lyndon Dykes","Che Adams","Ben Gannon Doak"
        ))
    }

    // ── GRUPA D: USA, PAR, AUS, TUR ────────────────────────────
    private suspend fun seedGroupD() {
        val secId = insertSection("Grupa D", SectionType.GROUP, 5)

        insertTeam(secId, "USA", "USA", "🇺🇸", 0, listOf(
            "Math Freese","Chris Richards","Tim Ream","Mark McKenzie",
            "Alex Freeman","Antonee Robinson","Tyler Adams","Tanner Tessmann",
            "Weston McKennie","Christian Roldan","Timothy Weah",
            "Diego Luna","Malik Tillman","Christian Pulisic","Brenden Aaronson",
            "Ricardo Pepi","Haji Wright","Folarin Balogun"
        ))
        insertTeam(secId, "PAR", "Paraguay", "🇵🇾", 1, listOf(
            "Roberto Fernandez","Orlando Gill","Gustavo Gomez","Fabian Balbuena",
            "Juan Jose Caceres","Omar Alderete","Junior Alonso","Mathias Villasanti",
            "Diego Gomez","Damian Bobadilla","Andres Cubas",
            "Matias Galarza Fonda","Julio Enciso","Alejandro Romero Gamarra","Miguel Almiron",
            "Ramon Sosa","Angel Romero","Antonio Sanabria"
        ))
        insertTeam(secId, "AUS", "Australia", "🇦🇺", 2, listOf(
            "Mathew Ryan","Joe Gauci","Harry Souttar","Alessandro Circati",
            "Jordan Bos","Aziz Behich","Cameron Burgess","Lewis Miller",
            "Milos Degenek","Jackson Irvine","Riley McGree",
            "Aiden O'Neill","Connor Metcalfe","Patrick Yazbek","Craig Goodwin",
            "Kusini Yengi","Nestory Irankunda","Mohamed Toure"
        ))
        insertTeam(secId, "TUR", "Türkiye", "🇹🇷", 3, listOf(
            "Ugurcan Cakir","Mert Muldur","Zeki Celik","Abdulkerim Bardakci",
            "Caglar Soyuncu","Merih Demiral","Ferdi Kadioglu","Kaan Ayhan",
            "Ismail Yuksek","Hakan Calhanoglu","Orkun Kokcu",
            "Arda Guler","Irfan Can Kahveci","Yunus Akgun","Can Uzun",
            "Baris Alper Yilmaz","Kerem Akturkoglu","Kenan Yildiz"
        ))
    }

    // ── GRUPA E: GER, CUW, CIV, ECU ────────────────────────────
    private suspend fun seedGroupE() {
        val secId = insertSection("Grupa E", SectionType.GROUP, 6)

        insertTeam(secId, "GER", "Germany", "🇩🇪", 0, listOf(
            "Marc Andre ter Stegen","Jonathan Tah","David Raum","Nico Schlotterbeck",
            "Antonio Rudiger","Waldemar Anton","Ridle Baku","Maximilian Mittelstadt",
            "Joshua Kimmich","Florian Wirtz","Felix Nmecha",
            "Leon Goretzka","Jamal Musiala","Serge Gnabry","Kai Havertz",
            "Leroy Sane","Karim Adeyemi","Nick Woltemade"
        ))
        insertTeam(secId, "CUW", "Curaçao", "🇨🇼", 1, listOf(
            "Eloy Room","Armando Obispo","Sherel Floranus","Jurien Gaari",
            "Joshua Brenet","Roshon Van Eijma","Shurandy Sambo","Livano Comenencia",
            "Godfried Roemeratoe","Juninho Bacuna","Leandro Bacuna",
            "Tahith Chong","Kenji Gorre","Jearl Margaritha","Jurgen Locadia",
            "Jeremy Antonisse","Gervane Kastaneer","Sontje Hansen"
        ))
        insertTeam(secId, "CIV", "Ivory Coast", "🇨🇮", 2, listOf(
            "Yahia Fofana","Ghislain Konan","Wilfried Singo","Odilon Kossounou",
            "Evan Ndicka","Willy Boly","Emmanuel Agbadou","Ousmane Diomande",
            "Franck Kessie","Seko Fofana","Ibrahim Sangare",
            "Jean Philippe Gbamin","Amad Diallo","Sebastien Haller","Simon Adingra",
            "Yan Diomande","Evann Guessand","Oumar Diakite"
        ))
        insertTeam(secId, "ECU", "Ecuador", "🇪🇨", 3, listOf(
            "Hernan Galindez","Gonzalo Valle","Piero Hincapie","Pervis Estupinan",
            "Willian Pacho","Angelo Preciado","Joel Ordonez","Moises Caicedo",
            "Alan Franco","Kendry Paez","Pedro Vite",
            "John Veboah","Leonardo Campana","Gonzalo Plata","Nilson Angulo",
            "Alan Minda","Kevin Rodriguez","Enner Valencia"
        ))
    }

    // ── GRUPA F: NED, JPN, SWE, TUN ────────────────────────────
    private suspend fun seedGroupF() {
        val secId = insertSection("Grupa F", SectionType.GROUP, 7)

        insertTeam(secId, "NED", "Netherlands", "🇳🇱", 0, listOf(
            "Bart Verbruggen","Virgil van Dijk","Micky van de Ven","Jurrien Timber",
            "Denzel Dumfries","Nathan Ake","Jeremie Frimpong","Jan Paul van Hecke",
            "Tijjani Reijnders","Ryan Gravenberch","Teun Koopmeiners",
            "Frenkie de Jong","Xavi Simons","Justin Kluivert","Memphis Depay",
            "Donyell Malen","Wout Weghorst","Cody Gakpo"
        ))
        insertTeam(secId, "JPN", "Japan", "🇯🇵", 1, listOf(
            "Zion Suzuki","Henry Heroki Mochizuki","Ayumu Seko","Junnosuke Suzuki",
            "Shogo Taniguchi","Tsuyoshi Watanabe","Kaishu Sano","Yuki Soma",
            "Ao Tanaka","Daichi Kamada","Takefusa Kubo",
            "Ritsu Doan","Keito Nakamura","Takumi Minamino","Shuto Machino",
            "Junya Ito","Koki Ogawa","Ayase Ueda"
        ))
        insertTeam(secId, "SWE", "Sweden", "🇸🇪", 2, listOf(
            "Victor Johansson","Isak Hien","Gabriel Gudmundsson","Emil Holm",
            "Victor Nilsson Lindelof","Gustaf Lagerbielke","Lucas Bergvall","Hugo Larsson",
            "Jesper Karlstrom","Yasin Ayari","Mattias Svanberg",
            "Daniel Svensson","Ken Sema","Roony Bardghji","Dejan Kulusevski",
            "Anthony Elanga","Alexander Isak","Viktor Gyokeres"
        ))
        insertTeam(secId, "TUN", "Tunisia", "🇹🇳", 3, listOf(
            "Bechir Ben Said","Aymen Dahmen","Yan Valery","Montassar Talbi",
            "Yassine Meriah","Ali Abdi","Dylan Bronn","Ellyes Skhiri",
            "Aissa Laidouni","Ferjani Sassi","Mohamed Ali Ben Romdhane",
            "Hannibal Mejbri","Elias Achouri","Elias Saad","Hazem Mastouri",
            "Ismael Gharbi","Sayfallah Ltaief","Naim Sliti"
        ))
    }

    // ── GRUPA G: BEL, EGY, IRN, NZL ────────────────────────────
    private suspend fun seedGroupG() {
        val secId = insertSection("Grupa G", SectionType.GROUP, 8)

        insertTeam(secId, "BEL", "Belgium", "🇧🇪", 0, listOf(
            "Thibaut Courtois","Arthur Theate","Timothy Castagne","Zeno Debast",
            "Brandon Mechele","Maxim De Cuyper","Thomas Meunier","Youri Tielemans",
            "Amadou Onana","Nicolas Raskin","Alexis Saelemaekers",
            "Hans Vanaken","Kevin De Bruyne","Jeremy Doku","Charles De Ketelaere",
            "Leandro Trossard","Lois Openda","Romelu Lukaku"
        ))
        insertTeam(secId, "EGY", "Egypt", "🇪🇬", 1, listOf(
            "Mohamed El Shenawy","Mohamed Hany","Mohamed Hamdy","Yasser Ibrahim",
            "Khaled Sobhi","Ramy Rabia","Hossam Abdelmaguid","Ahmed Fatouh",
            "Marwan Attia","Zizo","Hamdy Fathy",
            "Mohamed Lasheen","Emam Ashour","Osama Faisal","Mohamed Salah",
            "Mostafa Mohamed","Trezeguet","Omar Marmoush"
        ))
        insertTeam(secId, "IRN", "Iran", "🇮🇷", 2, listOf(
            "Alireza Beiranvand","Morteza Pouraliganji","Ehsan Hajsafi","Milad Mohammadi",
            "Shojae Khalilzadeh","Ramin Rezaeian","Hossein Kanaani","Sadegh Moharrami",
            "Saleh Hardani","Saeed Ezatolahi","Saman Ghoddos",
            "Omid Noorafkan","Roozbeh Cheshmi","Mohammad Mohebi","Sardar Azmoun",
            "Mehdi Taremi","Alireza Jahanbakhsh","Ali Gholizadeh"
        ))
        insertTeam(secId, "NZL", "New Zealand", "🇳🇿", 3, listOf(
            "Max Crocombe","Alex Paulsen","Michael Boxall","Liberato Cacace",
            "Tim Payne","Tyler Bindon","Francis de Vries","Finn Surman",
            "Joe Bell","Sarpreet Singh","Ryan Thomas",
            "Matthew Garbett","Marko Stamenic","Ben Old","Chris Wood",
            "Elijah Just","Callum McCowatt","Kosta Barbarouses"
        ))
    }

    // ── GRUPA H: ESP, CPV, KSA, URU ────────────────────────────
    private suspend fun seedGroupH() {
        val secId = insertSection("Grupa H", SectionType.GROUP, 9)

        insertTeam(secId, "ESP", "Spain", "🇪🇸", 0, listOf(
            "Unai Simon","Robin Le Normand","Aymeric Laporte","Dean Huijsen",
            "Pedro Porro","Dani Carvajal","Marc Cucurella","Martín Zubimendi",
            "Rodri","Pedri","Fabian Ruiz",
            "Mikel Merino","Lamine Yamal","Dani Olmo","Nico Williams",
            "Ferran Torres","Alvaro Morata","Mikel Oyarzabal"
        ))
        insertTeam(secId, "CPV", "Cape Verde", "🇨🇻", 1, listOf(
            "Vozinha","Logan Costa","Pico","Diney",
            "Steven Moreira","Wagner Pina","Joao Paulo","Yannick Semedo",
            "Kevin Pina","Patrick Andrade","Jamiro Monteiro",
            "Deroy Duarte","Garry Rodrigues","Jovane Cabral","Ryan Mendes",
            "Dailon Livramento","Willy Semedo","Bebe"
        ))
        insertTeam(secId, "KSA", "Saudi Arabia", "🇸🇦", 2, listOf(
            "Nawaf Alaqidi","Abdulrahman Alsanbi","Saud Abdulhamid","Nawaf Bouwashl",
            "Jehad Thikri","Moteb Alharbi","Hassan Altambakti","Musab Aljuwayr",
            "Ziyad Aljohani","Abdullah Alkhaibari","Nasser Aldawsari",
            "Saleh Abu Alshamat","Marwan Alsahafi","Salem Aldawsari","Abdulrahman Alobud",
            "Feras Akbrikan","Saleh Alshehri","Abdullah Alhamdan"
        ))
        insertTeam(secId, "URU", "Uruguay", "🇺🇾", 3, listOf(
            "Sergio Rochet","Santiago Mele","Ronald Araujo","Jose María Gimenez",
            "Sebastian Caceres","Mathias Olivera","Guillermo Varela","Nahitan Nandez",
            "Federico Valverde","Giorgian De Arrascaeta","Rodrigo Bentancur",
            "Manuel Ugarte","Nicolás de la Cruz","Maxi Araujo","Darwin Nunez",
            "Federico Vinas","Rodrigo Aguirre","Facundo Pellistri"
        ))
    }

    // ── GRUPA I: FRA, SEN, IRQ, NOR ────────────────────────────
    private suspend fun seedGroupI() {
        val secId = insertSection("Grupa I", SectionType.GROUP, 10)

        insertTeam(secId, "FRA", "France", "🇫🇷", 0, listOf(
            "Mike Maignan","Theo Hernandez","William Saliba","Jules Kounde",
            "Ibrahima Konate","Dayot Upamecano","Lucas Digne","Aurelien Tchouameni",
            "Eduardo Camavinga","Manu Kone","Adrien Rabiot",
            "Michael Olise","Ousmane Dembele","Bradley Barcola","Desire Doue",
            "Kingsley Coman","Hugo Ekitike","Kylian Mbappe"
        ))
        insertTeam(secId, "SEN", "Senegal", "🇸🇳", 1, listOf(
            "Edouard Mendy","Yehvann Diouf","Moussa Niakhate","Abdoulaye Seck",
            "Ismail Jakobs","El Hadji Malick Diouf","Kalidou Koulibaly","Idrissa Gana Gueye",
            "Pape Matar Sarr","Pape Gueye","Habib Diarra",
            "Lamine Camara","Sadio Mane","Ismaila Sarr","Boulaye Dia",
            "Iliman Ndiaye","Nicolas Jackson","Krepin Diatta"
        ))
        insertTeam(secId, "IRQ", "Iraq", "🇮🇶", 2, listOf(
            "Jalal Hassan","Rebin Sulaka","Hussein Ali","Akam Hashem",
            "Merchas Doski","Zaid Tahseen","Manaf Younis","Zidane Iqbal",
            "Amir Al Ammari","Ibrahim Bayesh","Ali Jasim",
            "Youssef Amyn","Aimar Sher","Marko Farji","Osama Rashid",
            "Ali Al Hamadi","Aymen Hussein","Mohanad Ali"
        ))
        insertTeam(secId, "NOR", "Norway", "🇳🇴", 3, listOf(
            "Orjan Nyland","Julian Ryerson","Leo Ostigard","Kristoffer Vassbakk Ajer",
            "Marcus Holmgren Pedersen","David Moller Wolfe","Torbjorn Heggem","Morten Thorsby",
            "Martin Odegaard","Sander Berge","Andreas Schjelderup",
            "Patrick Berg","Erling Haaland","Alexander Sorloth","Aron Donnum",
            "Jorgen Strand Larsen","Antonio Nusa","Oscar Bobb"
        ))
    }

    // ── GRUPA J: ARG, ALG, AUT, JOR ────────────────────────────
    private suspend fun seedGroupJ() {
        val secId = insertSection("Grupa J", SectionType.GROUP, 11)

        insertTeam(secId, "ARG", "Argentina", "🇦🇷", 0, listOf(
            "Emiliano Martinez","Nahuel Molina","Cristian Romero","Nicolas Otamendi",
            "Nicolas Tagliafico","Leonardo Balerdi","Enzo Fernandez","Alexis Mac Allister",
            "Rodrigo De Paul","Exequiel Palacios","Leandro Paredes",
            "Nico Paz","Franco Mastantuono","Nico Gonzalez","Lionel Messi",
            "Lautaro Martinez","Julian Alvarez","Giuliano Simeone"
        ))
        insertTeam(secId, "ALG", "Algeria", "🇩🇿", 1, listOf(
            "Alexis Guendouz","Ramy Bensebaini","Youcef Atal","Rayan Ait Nouri",
            "Mohamed Amine Tougai","Aissa Mandi","Ismael Bennacer","Houssem Aquar",
            "Hicham Boudaoui","Ramiz Zerrouki","Nabil Bentaleb",
            "Fares Chaibi","Riyad Mahrez","Said Benrahma","Anis Hadj Moussa",
            "Amine Gouiri","Baghdad Bounedjah","Mohammed Amoura"
        ))
        insertTeam(secId, "AUT", "Austria", "🇦🇹", 2, listOf(
            "Alexander Schlager","Patrick Pentz","David Alaba","Kevin Danso",
            "Philipp Lienhart","Stefan Posch","Phillipp Mwene","Alexander Prass",
            "Xaver Schlager","Marcel Sabitzer","Konrad Laimer",
            "Florian Grillitsch","Nicolas Seiwald","Romano Schmid","Patrick Wimmer",
            "Christoph Baumgartner","Michael Gregoritsch","Marko Arnautovic"
        ))
        insertTeam(secId, "JOR", "Jordan", "🇯🇴", 3, listOf(
            "Yazeed Abulaila","Ihsan Haddad","Mohammad Abu Hashish","Yazan Al Arab",
            "Abdallah Nasib","Saleem Obaid","Mohammad Abualnadi","Ibrahim Saadeh",
            "Nizar Al Rashdan","Noor Al Rawabdeh","Mohannad Abu Taha",
            "Amer Jamous","Mousa Al Taamari","Yazan Al Naimat","Mahmoud Al Mardi",
            "Ali Olwan","Mohammad Abu Zrayq","Ibrahim Sabra"
        ))
    }

    // ── GRUPA K: POR, COD, UZB, COL ────────────────────────────
    private suspend fun seedGroupK() {
        val secId = insertSection("Grupa K", SectionType.GROUP, 12)

        insertTeam(secId, "POR", "Portugal", "🇵🇹", 0, listOf(
            "Diogo Costa","Jose Sa","Ruben Dias","Joao Cancelo",
            "Diogo Dalot","Nuno Mendes","Goncalo Inacio","Bernardo Silva",
            "Bruno Fernandes","Ruben Neves","Vitinha",
            "Joao Neves","Cristiano Ronaldo","Francisco Trincao","Joao Felix",
            "Goncalo Ramos","Pedro Neto","Rafael Leao"
        ))
        insertTeam(secId, "COD", "Congo DR", "🇨🇩", 1, listOf(
            "Lionel Mpasi","Aaron Wan Bissaka","Axel Tuanzebe","Arthur Masuaku",
            "Chancel Mbemba","Joris Kayembe","Charles Pickel","Ngal'ayel Mukau",
            "Edo Kayembe","Samuel Moutoussamy","Noah Sadiki",
            "Theo Bongonda","Meschak Elia","Yoane Wissa","Brian Cipenga",
            "Fiston Mayele","Cedric Bakambu","Nathanael Mbuku"
        ))
        insertTeam(secId, "UZB", "Uzbekistan", "🇺🇿", 2, listOf(
            "Utkir Yusupov","Farrukh Sayfiev","Sherzod Nasrullaev","Umar Eshmurodov",
            "Husniddin Aliqulov","Rustam Ashurmatov","Khojiakbar Alijonov","Abdukodir Khusanov",
            "Odiljon Hamrobekov","Otabek Shukurov","Jamshid Iskanderov",
            "Azizbek Turgunboev","Khojimat Erkinov","Eldor Shomurodov","Oston Urunov",
            "Jaloliddin Masharipov","Igor Sergeev","Abbosbek Fayzullaev"
        ))
        insertTeam(secId, "COL", "Colombia", "🇨🇴", 3, listOf(
            "Camilo Vargas","David Ospina","Davinson Sanchez","Yerry Mina",
            "Daniel Munoz","Johan Mojica","Jhon Lucumi","Santiago Arias",
            "Jefferson Lerma","Kevin Castano","Richard Rios",
            "James Rodriguez","Juan Fernando Quintero","Jorge Carrascal","Jhon Arias",
            "Jhon Cordoba","Luis Suarez","Luis Diaz"
        ))
    }

    // ── GRUPA L: ENG, CRO, GHA, PAN ────────────────────────────
    private suspend fun seedGroupL() {
        val secId = insertSection("Grupa L", SectionType.GROUP, 13)

        insertTeam(secId, "ENG", "England", "🏴󠁧󠁢󠁥󠁮󠁧󠁿", 0, listOf(
            "Jordan Pickford","John Stones","Marc Guehi","Ezri Konsa",
            "Trent Alexander Arnold","Reece James","Dan Burn","Jordan Henderson",
            "Declan Rice","Jude Bellingham","Cole Palmer",
            "Morgan Rogers","Anthony Gordon","Phil Foden","Bukayo Saka",
            "Harry Kane","Marcus Rashford","Ollie Watkins"
        ))
        insertTeam(secId, "CRO", "Croatia", "🇭🇷", 1, listOf(
            "Dominik Livakovic","Duje Caleta Car","Josko Gvardiol","Josip Stanisic",
            "Luka Vuskovic","Josip Sutalo","Kristijan Jakic","Luka Modric",
            "Mateo Kovacic","Martin Baturina","Lovro Majer",
            "Mario Pasalic","Petar Sucic","Ivan Perisic","Marco Pasalic",
            "Ante Budimir","Andrej Kramaric","Franjo Ivanovic"
        ))
        insertTeam(secId, "GHA", "Ghana", "🇬🇭", 2, listOf(
            "Lawrence Ati Zigi","Tariq Lamptey","Mohammed Salisu","Alidu Seidu",
            "Alexander Djiku","Gideon Mensah","Caleb Yirenkyi","Abdul Issahaku Fatawu",
            "Thomas Partey","Salis Abdul Samed","Kamaldeen Sulemana",
            "Mohammed Kudus","Inaki Williams","Jordan Ayew","Andre Ayew",
            "Joseph Paintsil","Osman Bukari","Antoine Semenyo"
        ))
        insertTeam(secId, "PAN", "Panama", "🇵🇦", 3, listOf(
            "Orlando Mosquera","Luis Mejia","Fidel Escobar","Andres Andrade",
            "Michael Amir Murillo","Eric Davis","Jose Cordoba","Cesar Blackman",
            "Cristian Martinez","Anibal Godoy","Adalberto Carrasquilla",
            "Edgar Barcenas","Carlos Harvey","Ismael Diaz","Jose Fajardo",
            "Cecilio Waterman","Jose Luiz Rodriguez","Alberto Quintero"
        ))
    }

    // ── HELPER FUNKCIJE ─────────────────────────────────────────
    private suspend fun insertSection(name: String, type: SectionType, order: Int): Long {
        val ids = sectionDao.insertAll(listOf(SectionEntity(name = name, type = type, orderIndex = order)))
        return ids.first()
    }

    private suspend fun insertTeam(
        sectionId: Long,
        code: String,
        name: String,
        flag: String,
        orderIndex: Int,
        players: List<String>
    ) {
        val teamId = teamDao.insertAll(listOf(
            TeamEntity(sectionId = sectionId, name = name, flagEmoji = flag, groupName = code, orderIndex = orderIndex)
        )).first()

        val stickers = mutableListOf<StickerEntity>()
        stickers.add(s(teamId, "${code}1",  1,  "Team Logo - $name", StickerType.BADGE))
        players.take(11).forEachIndexed { i, p ->
            stickers.add(s(teamId, "${code}${i + 2}", i + 2, p, StickerType.PLAYER))
        }
        stickers.add(s(teamId, "${code}13", 13, "Team Photo - $name", StickerType.PHOTO))
        players.drop(11).forEachIndexed { i, p ->
            stickers.add(s(teamId, "${code}${i + 14}", i + 14, p, StickerType.PLAYER))
        }
        stickerDao.insertAll(stickers)
    }

    private fun s(teamId: Long?, code: String, number: Int, name: String, type: StickerType) =
        StickerEntity(teamId = teamId, code = code, number = number, name = name, type = type)
}