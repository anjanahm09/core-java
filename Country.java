class Country {

    public static String[] findStatesByCountry(String countryName) {

        if (countryName == "India") {
            String[] states = {
                "Andhra Pradesh","Arunachal Pradesh","Assam","Bihar","Chhattisgarh",
                "Goa","Gujarat","Haryana","Himachal Pradesh","Jharkhand",
                "Karnataka","Kerala","Madhya Pradesh","Maharashtra","Manipur",
                "Meghalaya","Mizoram","Nagaland","Odisha","Punjab",
                "Rajasthan","Sikkim","Tamil Nadu","Telangana","Tripura",
                "Uttar Pradesh","Uttarakhand","West Bengal",
                "Andaman and Nicobar Islands","Chandigarh",
                "Dadra and Nagar Haveli and Daman and Diu",
                "Delhi","Jammu and Kashmir","Ladakh",
                "Lakshadweep","Puducherry"
            };
            return states;
        }

        else if (countryName == "United States") {
            String[] states = {
                "Alabama","Alaska","Arizona","Arkansas","California","Colorado",
                "Connecticut","Delaware","Florida","Georgia","Hawaii","Idaho",
                "Illinois","Indiana","Iowa","Kansas","Kentucky","Louisiana",
                "Maine","Maryland","Massachusetts","Michigan","Minnesota",
                "Mississippi","Missouri","Montana","Nebraska","Nevada",
                "New Hampshire","New Jersey","New Mexico","New York",
                "North Carolina","North Dakota","Ohio","Oklahoma","Oregon",
                "Pennsylvania","Rhode Island","South Carolina","South Dakota",
                "Tennessee","Texas","Utah","Vermont","Virginia","Washington",
                "West Virginia","Wisconsin","Wyoming"
            };
            return states;
        }

        else if (countryName == "China") {
            String[] states = {
                "Anhui","Fujian","Gansu","Guangdong","Guangxi","Guizhou",
                "Hainan","Hebei","Heilongjiang","Henan","Hubei","Hunan",
                "Jiangsu","Jiangxi","Jilin","Liaoning","Qinghai","Shaanxi",
                "Shandong","Shanxi","Sichuan","Yunnan","Zhejiang"
            };
            return states;
        }

        else if (countryName == "Japan") {
            String[] states = {
                "Hokkaido","Aomori","Iwate","Miyagi","Akita","Yamagata",
                "Fukushima","Tokyo","Kanagawa","Osaka","Kyoto",
                "Hiroshima","Fukuoka"
            };
            return states;
        }

        else if (countryName == "Australia") {
            String[] states = {
                "New South Wales","Victoria","Queensland","Western Australia",
                "South Australia","Tasmania","Northern Territory",
                "Australian Capital Territory"
            };
            return states;
        }

        else if (countryName == "Canada") {
            String[] states = {
                "Ontario","Quebec","British Columbia","Alberta","Manitoba",
                "Saskatchewan","Nova Scotia","New Brunswick",
                "Newfoundland and Labrador","Prince Edward Island",
                "Northwest Territories","Yukon","Nunavut"
            };
            return states;
        }

        else if (countryName == "Brazil") {
            String[] states = {
                "Acre","Alagoas","Amapa","Amazonas","Bahia","Ceara",
                "Distrito Federal","Espirito Santo","Goias","Maranhao",
                "Mato Grosso","Mato Grosso do Sul","Minas Gerais","Para",
                "Paraiba","Parana","Pernambuco","Piaui","Rio de Janeiro",
                "Rio Grande do Norte","Rio Grande do Sul","Rondonia",
                "Roraima","Santa Catarina","Sao Paulo","Sergipe","Tocantins"
            };
            return states;
        }

        else if (countryName == "Germany") {
            String[] states = {
                "Bavaria","Baden-Wurttemberg","Berlin","Brandenburg","Bremen",
                "Hamburg","Hesse","Lower Saxony","Mecklenburg-Vorpommern",
                "North Rhine-Westphalia","Rhineland-Palatinate","Saarland",
                "Saxony","Saxony-Anhalt","Schleswig-Holstein","Thuringia"
            };
            return states;
        }

        else if (countryName == "Spain") {
            String[] states = {
                "Andalusia","Aragon","Asturias","Balearic Islands","Basque Country",
                "Canary Islands","Cantabria","Castile and Leon","Castile-La Mancha",
                "Catalonia","Extremadura","Galicia","La Rioja","Madrid",
                "Murcia","Navarre","Valencia"
            };
            return states;
        }

        else if (countryName == "Turkey") {
            String[] states = {
                "Adana","Ankara","Antalya","Bursa","Gaziantep",
                "Istanbul","Izmir","Konya","Mersin","Trabzon"
            };
            return states;
        }

        else if (countryName == "Pakistan") {
            String[] states = {
                "Punjab","Sindh","Khyber Pakhtunkhwa","Balochistan",
                "Gilgit-Baltistan","Azad Kashmir","Islamabad"
            };
            return states;
        }

        else if (countryName == "Bangladesh") {
            String[] states = {
                "Dhaka","Chittagong","Khulna","Rajshahi",
                "Barisal","Sylhet","Rangpur","Mymensingh"
            };
            return states;
        }

        else if (countryName == "Nepal") {
            String[] states = {
                "Koshi","Madhesh","Bagmati","Gandaki",
                "Lumbini","Karnali","Sudurpashchim"
            };
            return states;
        }

        else if (countryName == "Sri Lanka") {
            String[] states = {
                "Central","Eastern","Northern","North Central",
                "North Western","Sabaragamuwa","Southern",
                "Uva","Western"
            };
            return states;
        }

        else if (countryName == "Malaysia") {
            String[] states = {
                "Johor","Kedah","Kelantan","Malacca","Negeri Sembilan",
                "Pahang","Penang","Perak","Perlis",
                "Sabah","Sarawak","Selangor",
                "Kuala Lumpur","Labuan","Putrajaya"
            };
            return states;
        }

        else if (countryName == "Thailand") {
            String[] states = {
                "Bangkok","Chiang Mai","Phuket","Krabi",
                "Chonburi","Nakhon Ratchasima"
            };
            return states;
        }

        else if (countryName == "Vietnam") {
            String[] states = {
                "Hanoi","Ho Chi Minh City","Da Nang",
                "Hai Phong","Can Tho"
            };
            return states;
        }

        else if (countryName == "Philippines") {
            String[] states = {
                "Ilocos","Cordillera","Central Luzon","Calabarzon",
                "Bicol","Western Visayas","Central Visayas",
                "Eastern Visayas","Northern Mindanao",
                "Davao","Caraga","Bangsamoro"
            };
            return states;
        }
		
		        else if (countryName == "Afghanistan") {
            String[] states = {"Kabul","Kandahar","Herat","Balkh","Nangarhar"};
            return states;
        }

        else if (countryName == "Albania") {
            String[] states = {"Tirana","Durres","Shkoder","Fier","Vlore"};
            return states;
        }

        else if (countryName == "Algeria") {
            String[] states = {"Algiers","Oran","Constantine","Annaba","Blida"};
            return states;
        }

        else if (countryName == "Andorra") {
            String[] states = {"Andorra la Vella","Encamp","La Massana"};
            return states;
        }

        else if (countryName == "Angola") {
            String[] states = {"Luanda","Benguela","Huambo","Huila"};
            return states;
        }

        else if (countryName == "Antigua and Barbuda") {
            String[] states = {"Saint George","Saint John","Saint Mary"};
            return states;
        }

        else if (countryName == "Armenia") {
            String[] states = {"Yerevan","Shirak","Lori","Kotayk"};
            return states;
        }

        else if (countryName == "Austria") {
            String[] states = {"Vienna","Salzburg","Tyrol","Styria"};
            return states;
        }

        else if (countryName == "Azerbaijan") {
            String[] states = {"Baku","Ganja","Sumqayit"};
            return states;
        }

        else if (countryName == "Bahamas") {
            String[] states = {"New Providence","Grand Bahama","Abaco"};
            return states;
        }

        else if (countryName == "Bahrain") {
            String[] states = {"Capital","Muharraq","Northern","Southern"};
            return states;
        }

        else if (countryName == "Barbados") {
            String[] states = {"Christ Church","Saint James","Saint Michael"};
            return states;
        }

        else if (countryName == "Belarus") {
            String[] states = {"Minsk","Gomel","Brest","Vitebsk"};
            return states;
        }

        else if (countryName == "Belgium") {
            String[] states = {"Flanders","Wallonia","Brussels"};
            return states;
        }

        else if (countryName == "Belize") {
            String[] states = {"Belize","Cayo","Corozal"};
            return states;
        }

        else if (countryName == "Benin") {
            String[] states = {"Atlantique","Borgou","Mono"};
            return states;
        }

        else if (countryName == "Bhutan") {
            String[] states = {"Thimphu","Paro","Punakha"};
            return states;
        }

        else if (countryName == "Bolivia") {
            String[] states = {"La Paz","Cochabamba","Santa Cruz"};
            return states;
        }

        else if (countryName == "Bosnia and Herzegovina") {
            String[] states = {"Federation of Bosnia","Republika Srpska","Brcko"};
            return states;
        }

        else if (countryName == "Botswana") {
            String[] states = {"Gaborone","Francistown","Central"};
            return states;
        }

        else if (countryName == "Brunei") {
            String[] states = {"Brunei-Muara","Belait","Tutong"};
            return states;
        }

        else if (countryName == "Bulgaria") {
            String[] states = {"Sofia","Plovdiv","Varna"};
            return states;
        }

        else if (countryName == "Burkina Faso") {
            String[] states = {"Centre","Hauts-Bassins","Sahel"};
            return states;
        }

        else if (countryName == "Burundi") {
            String[] states = {"Bujumbura","Gitega","Ngozi"};
            return states;
        }

        else if (countryName == "Cambodia") {
            String[] states = {"Phnom Penh","Siem Reap","Battambang"};
            return states;
        }

        else if (countryName == "Cameroon") {
            String[] states = {"Centre","Littoral","Northwest"};
            return states;
        }

        else if (countryName == "Cape Verde") {
            String[] states = {"Santiago","Sao Vicente"};
            return states;
        }

        else if (countryName == "Central African Republic") {
            String[] states = {"Bangui","Ombella-Mpoko"};
            return states;
        }

        else if (countryName == "Chad") {
            String[] states = {"N'Djamena","Logone","Mayo-Kebbi"};
            return states;
        }

        else if (countryName == "Chile") {
            String[] states = {"Santiago","Valparaiso","Biobio"};
            return states;
        }

        else if (countryName == "Colombia") {
            String[] states = {"Bogota","Antioquia","Valle del Cauca"};
            return states;
        }

        else if (countryName == "Comoros") {
            String[] states = {"Grande Comore","Anjouan","Moheli"};
            return states;
        }

        else if (countryName == "Congo") {
            String[] states = {"Brazzaville","Pointe-Noire"};
            return states;
        }

        else if (countryName == "Costa Rica") {
            String[] states = {"San Jose","Alajuela","Heredia"};
            return states;
        }

        else if (countryName == "Croatia") {
            String[] states = {"Zagreb","Split","Rijeka"};
            return states;
        }

        else if (countryName == "Cuba") {
            String[] states = {"Havana","Santiago de Cuba","Matanzas"};
            return states;
        }

        else if (countryName == "Cyprus") {
            String[] states = {"Nicosia","Limassol","Larnaca"};
            return states;
        }

        else if (countryName == "Czech Republic") {
            String[] states = {"Prague","Brno","Ostrava"};
            return states;
        }

        else if (countryName == "Denmark") {
            String[] states = {"Capital Region","Zealand","Jutland"};
            return states;
        }

        else if (countryName == "Djibouti") {
            String[] states = {"Djibouti","Ali Sabieh"};
            return states;
        }

        else if (countryName == "Dominica") {
            String[] states = {"Saint George","Saint Andrew"};
            return states;
        }

        else if (countryName == "Dominican Republic") {
            String[] states = {"Santo Domingo","Santiago","La Vega"};
            return states;
        }

        else if (countryName == "Ecuador") {
            String[] states = {"Pichincha","Guayas","Azuay"};
            return states;
        }

        else if (countryName == "Egypt") {
            String[] states = {"Cairo","Alexandria","Giza"};
            return states;
        }

        else if (countryName == "El Salvador") {
            String[] states = {"San Salvador","La Libertad"};
            return states;
        }

        else if (countryName == "Equatorial Guinea") {
            String[] states = {"Bioko Norte","Litoral"};
            return states;
        }

        else if (countryName == "Eritrea") {
            String[] states = {"Maekel","Debub"};
            return states;
        }

        else if (countryName == "Estonia") {
            String[] states = {"Harju","Tartu"};
            return states;
        }

        else if (countryName == "Eswatini") {
            String[] states = {"Hhohho","Manzini"};
            return states;
        }

        else if (countryName == "Ethiopia") {
            String[] states = {"Addis Ababa","Oromia","Amhara"};
            return states;
        }
		
		        else if (countryName == "Finland") {
            String[] states = {"Uusimaa","Pirkanmaa","Lapland"};
            return states;
        }

        else if (countryName == "Gabon") {
            String[] states = {"Estuaire","Haut-Ogooue"};
            return states;
        }

        else if (countryName == "Gambia") {
            String[] states = {"Banjul","West Coast"};
            return states;
        }

        else if (countryName == "Georgia") {
            String[] states = {"Tbilisi","Imereti","Kakheti"};
            return states;
        }

        else if (countryName == "Ghana") {
            String[] states = {"Greater Accra","Ashanti","Northern"};
            return states;
        }

        else if (countryName == "Greece") {
            String[] states = {"Attica","Central Macedonia","Crete"};
            return states;
        }

        else if (countryName == "Grenada") {
            String[] states = {"Saint George","Saint Andrew"};
            return states;
        }

        else if (countryName == "Guatemala") {
            String[] states = {"Guatemala","Alta Verapaz","Petén"};
            return states;
        }

        else if (countryName == "Guinea") {
            String[] states = {"Conakry","Kankan","Nzerekore"};
            return states;
        }

        else if (countryName == "Guinea-Bissau") {
            String[] states = {"Bissau","Cacheu"};
            return states;
        }

        else if (countryName == "Guyana") {
            String[] states = {"Demerara-Mahaica","Berbice"};
            return states;
        }

        else if (countryName == "Haiti") {
            String[] states = {"Ouest","Nord","Sud"};
            return states;
        }

        else if (countryName == "Honduras") {
            String[] states = {"Cortes","Francisco Morazan"};
            return states;
        }

        else if (countryName == "Hungary") {
            String[] states = {"Budapest","Pest","Debrecen"};
            return states;
        }

        else if (countryName == "Iceland") {
            String[] states = {"Capital Region","Southern Peninsula"};
            return states;
        }

        else if (countryName == "Iran") {
            String[] states = {"Tehran","Isfahan","Fars"};
            return states;
        }

        else if (countryName == "Iraq") {
            String[] states = {"Baghdad","Basra","Erbil"};
            return states;
        }

        else if (countryName == "Ireland") {
            String[] states = {"Leinster","Munster","Connacht","Ulster"};
            return states;
        }

        else if (countryName == "Israel") {
            String[] states = {"Jerusalem","Tel Aviv","Haifa"};
            return states;
        }

        else if (countryName == "Jamaica") {
            String[] states = {"Kingston","Saint Andrew","Saint James"};
            return states;
        }

        else if (countryName == "Jordan") {
            String[] states = {"Amman","Irbid","Zarqa"};
            return states;
        }

        else if (countryName == "Kazakhstan") {
            String[] states = {"Almaty","Astana","Karaganda"};
            return states;
        }

        else if (countryName == "Kenya") {
            String[] states = {"Nairobi","Mombasa","Kisumu"};
            return states;
        }

        else if (countryName == "Kiribati") {
            String[] states = {"Gilbert Islands","Line Islands"};
            return states;
        }

        else if (countryName == "Kuwait") {
            String[] states = {"Al Asimah","Hawalli","Farwaniya"};
            return states;
        }

        else if (countryName == "Kyrgyzstan") {
            String[] states = {"Bishkek","Osh","Jalal-Abad"};
            return states;
        }

        else if (countryName == "Laos") {
            String[] states = {"Vientiane","Luang Prabang"};
            return states;
        }

        else if (countryName == "Latvia") {
            String[] states = {"Riga","Kurzeme","Latgale"};
            return states;
        }

        else if (countryName == "Lebanon") {
            String[] states = {"Beirut","Mount Lebanon","North"};
            return states;
        }

        else if (countryName == "Lesotho") {
            String[] states = {"Maseru","Leribe"};
            return states;
        }

        else if (countryName == "Liberia") {
            String[] states = {"Montserrado","Nimba"};
            return states;
        }

        else if (countryName == "Libya") {
            String[] states = {"Tripoli","Benghazi","Misrata"};
            return states;
        }

        else if (countryName == "Liechtenstein") {
            String[] states = {"Vaduz","Schaan"};
            return states;
        }

        else if (countryName == "Lithuania") {
            String[] states = {"Vilnius","Kaunas","Klaipeda"};
            return states;
        }

        else if (countryName == "Luxembourg") {
            String[] states = {"Luxembourg","Esch-sur-Alzette"};
            return states;
        }

        else if (countryName == "Madagascar") {
            String[] states = {"Antananarivo","Toamasina","Fianarantsoa"};
            return states;
        }

        else if (countryName == "Malawi") {
            String[] states = {"Lilongwe","Blantyre","Mzuzu"};
            return states;
        }

        else if (countryName == "Maldives") {
            String[] states = {"Male","Addu"};
            return states;
        }

        else if (countryName == "Mali") {
            String[] states = {"Bamako","Sikasso","Mopti"};
            return states;
        }

        else if (countryName == "Malta") {
            String[] states = {"Valletta","Gozo"};
            return states;
        }

        else if (countryName == "Marshall Islands") {
            String[] states = {"Majuro","Kwajalein"};
            return states;
        }

        else if (countryName == "Mauritania") {
            String[] states = {"Nouakchott","Adrar"};
            return states;
        }

        else if (countryName == "Mauritius") {
            String[] states = {"Port Louis","Plaines Wilhems"};
            return states;
        }

        else if (countryName == "Micronesia") {
            String[] states = {"Yap","Chuuk","Pohnpei","Kosrae"};
            return states;
        }

        else if (countryName == "Moldova") {
            String[] states = {"Chisinau","Balti"};
            return states;
        }

        else if (countryName == "Monaco") {
            String[] states = {"Monte Carlo"};
            return states;
        }

        else if (countryName == "Mongolia") {
            String[] states = {"Ulaanbaatar","Orkhon"};
            return states;
        }

        else if (countryName == "Montenegro") {
            String[] states = {"Podgorica","Niksic"};
            return states;
        }

        else if (countryName == "Morocco") {
            String[] states = {"Casablanca","Rabat","Marrakesh"};
            return states;
        }

        else if (countryName == "Mozambique") {
            String[] states = {"Maputo","Nampula","Beira"};
            return states;
        }

        else if (countryName == "Myanmar") {
            String[] states = {"Yangon","Mandalay","Shan"};
            return states;
        }

        else if (countryName == "Namibia") {
            String[] states = {"Khomas","Erongo"};
            return states;
        }

        else if (countryName == "Nauru") {
            String[] states = {"Yaren"};
            return states;
        }

        else if (countryName == "Netherlands") {
            String[] states = {"North Holland","South Holland","Utrecht"};
            return states;
        }

        else if (countryName == "New Zealand") {
            String[] states = {"Auckland","Wellington","Canterbury"};
            return states;
        }
		
		        else if (countryName == "Nicaragua") {
            String[] states = {"Managua","Leon","Granada"};
            return states;
        }

        else if (countryName == "Niger") {
            String[] states = {"Niamey","Agadez","Zinder"};
            return states;
        }

        else if (countryName == "North Korea") {
            String[] states = {"Pyongyang","North Pyongan","South Hamgyong"};
            return states;
        }

        else if (countryName == "North Macedonia") {
            String[] states = {"Skopje","Bitola","Tetovo"};
            return states;
        }

        else if (countryName == "Norway") {
            String[] states = {"Oslo","Vestland","Nordland"};
            return states;
        }

        else if (countryName == "Oman") {
            String[] states = {"Muscat","Dhofar","Al Batinah"};
            return states;
        }

        else if (countryName == "Palau") {
            String[] states = {"Koror","Melekeok"};
            return states;
        }

        else if (countryName == "Panama") {
            String[] states = {"Panama","Colon","Chiriqui"};
            return states;
        }

        else if (countryName == "Papua New Guinea") {
            String[] states = {"Port Moresby","Morobe","Highlands"};
            return states;
        }

        else if (countryName == "Paraguay") {
            String[] states = {"Asuncion","Central","Alto Parana"};
            return states;
        }

        else if (countryName == "Peru") {
            String[] states = {"Lima","Cusco","Arequipa"};
            return states;
        }

        else if (countryName == "Poland") {
            String[] states = {"Mazovia","Silesia","Lesser Poland"};
            return states;
        }

        else if (countryName == "Portugal") {
            String[] states = {"Lisbon","Porto","Algarve"};
            return states;
        }

        else if (countryName == "Qatar") {
            String[] states = {"Doha","Al Rayyan"};
            return states;
        }

        else if (countryName == "Romania") {
            String[] states = {"Bucharest","Cluj","Timis"};
            return states;
        }

        else if (countryName == "Rwanda") {
            String[] states = {"Kigali","Northern","Southern"};
            return states;
        }

        else if (countryName == "Saint Kitts and Nevis") {
            String[] states = {"Saint Kitts","Nevis"};
            return states;
        }

        else if (countryName == "Saint Lucia") {
            String[] states = {"Castries","Soufriere"};
            return states;
        }

        else if (countryName == "Saint Vincent and the Grenadines") {
            String[] states = {"Kingstown","Grenadines"};
            return states;
        }

        else if (countryName == "Samoa") {
            String[] states = {"Apia","Upolu","Savai'i"};
            return states;
        }

        else if (countryName == "San Marino") {
            String[] states = {"San Marino"};
            return states;
        }

        else if (countryName == "Sao Tome and Principe") {
            String[] states = {"Sao Tome","Principe"};
            return states;
        }

        else if (countryName == "Senegal") {
            String[] states = {"Dakar","Thies","Saint-Louis"};
            return states;
        }

        else if (countryName == "Serbia") {
            String[] states = {"Belgrade","Vojvodina","Nis"};
            return states;
        }

        else if (countryName == "Seychelles") {
            String[] states = {"Mahé","Praslin"};
            return states;
        }

        else if (countryName == "Sierra Leone") {
            String[] states = {"Freetown","Northern","Southern"};
            return states;
        }

        else if (countryName == "Singapore") {
            String[] states = {"Central","East","North","West"};
            return states;
        }

        else if (countryName == "Slovakia") {
            String[] states = {"Bratislava","Kosice","Presov"};
            return states;
        }

        else if (countryName == "Slovenia") {
            String[] states = {"Ljubljana","Maribor"};
            return states;
        }

        else if (countryName == "Solomon Islands") {
            String[] states = {"Guadalcanal","Malaita"};
            return states;
        }

        else if (countryName == "Somalia") {
            String[] states = {"Mogadishu","Puntland","Somaliland"};
            return states;
        }

        else if (countryName == "South Korea") {
            String[] states = {"Seoul","Busan","Gyeonggi"};
            return states;
        }

        else if (countryName == "South Sudan") {
            String[] states = {"Juba","Central Equatoria"};
            return states;
        }

        else if (countryName == "Sudan") {
            String[] states = {"Khartoum","Darfur"};
            return states;
        }

        else if (countryName == "Suriname") {
            String[] states = {"Paramaribo","Wanica"};
            return states;
        }

        else if (countryName == "Sweden") {
            String[] states = {"Stockholm","Skane","Vastra Gotaland"};
            return states;
        }

        else if (countryName == "Switzerland") {
            String[] states = {"Zurich","Geneva","Bern"};
            return states;
        }

        else if (countryName == "Syria") {
            String[] states = {"Damascus","Aleppo","Homs"};
            return states;
        }

        else if (countryName == "Tajikistan") {
            String[] states = {"Dushanbe","Sughd"};
            return states;
        }

        else if (countryName == "Tanzania") {
            String[] states = {"Dar es Salaam","Arusha","Dodoma"};
            return states;
        }

        else if (countryName == "Timor-Leste") {
            String[] states = {"Dili","Baucau"};
            return states;
        }

        else if (countryName == "Togo") {
            String[] states = {"Lome","Kara"};
            return states;
        }

        else if (countryName == "Tonga") {
            String[] states = {"Tongatapu","Vava'u"};
            return states;
        }

        else if (countryName == "Trinidad and Tobago") {
            String[] states = {"Port of Spain","San Fernando"};
            return states;
        }

        else if (countryName == "Tunisia") {
            String[] states = {"Tunis","Sfax","Sousse"};
            return states;
        }

        else if (countryName == "Turkmenistan") {
            String[] states = {"Ashgabat","Balkan"};
            return states;
        }

        else if (countryName == "Tuvalu") {
            String[] states = {"Funafuti"};
            return states;
        }

        else if (countryName == "Uganda") {
            String[] states = {"Kampala","Central","Western"};
            return states;
        }

        else if (countryName == "Ukraine") {
            String[] states = {"Kyiv","Lviv","Odessa"};
            return states;
        }

        else if (countryName == "United Arab Emirates") {
            String[] states = {"Abu Dhabi","Dubai","Sharjah"};
            return states;
        }

        else if (countryName == "Uruguay") {
            String[] states = {"Montevideo","Canelones"};
            return states;
        }

        else if (countryName == "Uzbekistan") {
            String[] states = {"Tashkent","Samarkand","Bukhara"};
            return states;
        }

        else if (countryName == "Vanuatu") {
            String[] states = {"Port Vila","Sanma"};
            return states;
        }

        else if (countryName == "Vatican City") {
            String[] states = {"Vatican"};
            return states;
        }

        else if (countryName == "Venezuela") {
            String[] states = {"Caracas","Zulia","Miranda"};
            return states;
        }

        else if (countryName == "Yemen") {
            String[] states = {"Sanaa","Aden","Hadramaut"};
            return states;
        }

        else if (countryName == "Zambia") {
            String[] states = {"Lusaka","Copperbelt","Southern"};
            return states;
        }

        else if (countryName == "Zimbabwe") {
            String[] states = {"Harare","Bulawayo","Manicaland"};
            return states;
        }

        else {
    System.out.println(countryName + " not found here");
	}
return null;

    public static void getStates(String[] states) {
        System.out.println("--------------------------------");
        for (String state : states) {
            System.out.println(state);
        }
        System.out.println("--------------------------------");
    }
}