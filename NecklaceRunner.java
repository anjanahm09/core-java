class NecklaceRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor Necklaces-----------\n");

        Necklace goldNecklace = new Necklace();
        goldNecklace.brand = "Tanishq";
        goldNecklace.material = "Gold";
        goldNecklace.color = "Golden";
        goldNecklace.length = 20;
        goldNecklace.price = 55000;
        goldNecklace.type = "Luxury";
        goldNecklace.design = "Traditional";
        goldNecklace.isAdjustable = true;
        goldNecklace.origin = "India";
        goldNecklace.plating = "Gold";
        goldNecklace.isHandmade = true;
        goldNecklace.warranty = 2;
        goldNecklace.stoneType = "Diamond";
        goldNecklace.claspType = "Hook";
        goldNecklace.isWaterProof = false;
        goldNecklace.gender = "Women";
        goldNecklace.rating = 5;
        goldNecklace.shape = "Round";
        goldNecklace.isLimitedEdition = false;

        System.out.println("Brand: " + goldNecklace.brand);
        System.out.println("Material: " + goldNecklace.material);
        System.out.println("Color: " + goldNecklace.color);
        System.out.println("Length: " + goldNecklace.length);
        System.out.println("Price: " + goldNecklace.price);

        Necklace silverNecklace = new Necklace();
        silverNecklace.brand = "Giva";
        silverNecklace.material = "Silver";
        silverNecklace.color = "Silver";
        silverNecklace.length = 18;
        silverNecklace.price = 4500;
        silverNecklace.type = "Casual";
        silverNecklace.design = "Modern";
        silverNecklace.isAdjustable = true;
        silverNecklace.origin = "India";
        silverNecklace.plating = "Silver";
        silverNecklace.isHandmade = false;
        silverNecklace.warranty = 1;
        silverNecklace.stoneType = "None";
        silverNecklace.claspType = "Clip";
        silverNecklace.isWaterProof = true;
        silverNecklace.gender = "Women";
        silverNecklace.rating = 4;
        silverNecklace.shape = "Oval";
        silverNecklace.isLimitedEdition = false;

        System.out.println("Brand: " + silverNecklace.brand);
        System.out.println("Material: " + silverNecklace.material);
        System.out.println("Color: " + silverNecklace.color);
        System.out.println("Length: " + silverNecklace.length);
        System.out.println("Price: " + silverNecklace.price);

        Necklace diamondNecklace = new Necklace();
        diamondNecklace.brand = "Malabar";
        diamondNecklace.material = "Gold";
        diamondNecklace.color = "Gold";
        diamondNecklace.length = 22;
        diamondNecklace.price = 120000;
        diamondNecklace.type = "Premium";
        diamondNecklace.design = "Royal";
        diamondNecklace.isAdjustable = false;
        diamondNecklace.origin = "Dubai";
        diamondNecklace.plating = "Gold";
        diamondNecklace.isHandmade = true;
        diamondNecklace.warranty = 3;
        diamondNecklace.stoneType = "Diamond";
        diamondNecklace.claspType = "Lock";
        diamondNecklace.isWaterProof = true;
        diamondNecklace.gender = "Women";
        diamondNecklace.rating = 5;
        diamondNecklace.shape = "Round";
        diamondNecklace.isLimitedEdition = true;

        System.out.println("Brand: " + diamondNecklace.brand);
        System.out.println("Material: " + diamondNecklace.material);
        System.out.println("Color: " + diamondNecklace.color);
        System.out.println("Length: " + diamondNecklace.length);
        System.out.println("Price: " + diamondNecklace.price);
		
		        Necklace pearlNecklace = new Necklace();
        pearlNecklace.brand = "Kalyan";
        pearlNecklace.material = "Pearl";
        pearlNecklace.color = "White";
        pearlNecklace.length = 19;
        pearlNecklace.price = 8000;
        pearlNecklace.type = "Classic";
        pearlNecklace.design = "PearlChain";
        pearlNecklace.isAdjustable = true;
        pearlNecklace.origin = "India";
        pearlNecklace.plating = "None";
        pearlNecklace.isHandmade = true;
        pearlNecklace.warranty = 1;
        pearlNecklace.stoneType = "Pearl";
        pearlNecklace.claspType = "Hook";
        pearlNecklace.isWaterProof = false;
        pearlNecklace.gender = "Women";
        pearlNecklace.rating = 4;
        pearlNecklace.shape = "Round";
        pearlNecklace.isLimitedEdition = false;

        System.out.println("Brand: " + pearlNecklace.brand);
        System.out.println("Material: " + pearlNecklace.material);
        System.out.println("Color: " + pearlNecklace.color);
        System.out.println("Length: " + pearlNecklace.length);
        System.out.println("Price: " + pearlNecklace.price);

        Necklace rubyNecklace = new Necklace();
        rubyNecklace.brand = "Tanishq";
        rubyNecklace.material = "Gold";
        rubyNecklace.color = "Red";
        rubyNecklace.length = 21;
        rubyNecklace.price = 65000;
        rubyNecklace.type = "Luxury";
        rubyNecklace.design = "RubyStudded";
        rubyNecklace.isAdjustable = false;
        rubyNecklace.origin = "India";
        rubyNecklace.plating = "Gold";
        rubyNecklace.isHandmade = true;
        rubyNecklace.warranty = 2;
        rubyNecklace.stoneType = "Ruby";
        rubyNecklace.claspType = "Lock";
        rubyNecklace.isWaterProof = true;
        rubyNecklace.gender = "Women";
        rubyNecklace.rating = 5;
        rubyNecklace.shape = "Round";
        rubyNecklace.isLimitedEdition = true;

        System.out.println("Brand: " + rubyNecklace.brand);
        System.out.println("Material: " + rubyNecklace.material);
        System.out.println("Color: " + rubyNecklace.color);
        System.out.println("Length: " + rubyNecklace.length);
        System.out.println("Price: " + rubyNecklace.price);

        Necklace emeraldNecklace = new Necklace();
        emeraldNecklace.brand = "Malabar";
        emeraldNecklace.material = "Gold";
        emeraldNecklace.color = "Green";
        emeraldNecklace.length = 22;
        emeraldNecklace.price = 70000;
        emeraldNecklace.type = "Premium";
        emeraldNecklace.design = "EmeraldDesign";
        emeraldNecklace.isAdjustable = false;
        emeraldNecklace.origin = "Dubai";
        emeraldNecklace.plating = "Gold";
        emeraldNecklace.isHandmade = true;
        emeraldNecklace.warranty = 3;
        emeraldNecklace.stoneType = "Emerald";
        emeraldNecklace.claspType = "Lock";
        emeraldNecklace.isWaterProof = true;
        emeraldNecklace.gender = "Women";
        emeraldNecklace.rating = 5;
        emeraldNecklace.shape = "Oval";
        emeraldNecklace.isLimitedEdition = true;

        System.out.println("Brand: " + emeraldNecklace.brand);
        System.out.println("Material: " + emeraldNecklace.material);
        System.out.println("Color: " + emeraldNecklace.color);
        System.out.println("Length: " + emeraldNecklace.length);
        System.out.println("Price: " + emeraldNecklace.price);

        Necklace platinumNecklace = new Necklace();
        platinumNecklace.brand = "CaratLane";
        platinumNecklace.material = "Platinum";
        platinumNecklace.color = "Silver";
        platinumNecklace.length = 20;
        platinumNecklace.price = 90000;
        platinumNecklace.type = "Luxury";
        platinumNecklace.design = "Modern";
        platinumNecklace.isAdjustable = false;
        platinumNecklace.origin = "USA";
        platinumNecklace.plating = "Platinum";
        platinumNecklace.isHandmade = false;
        platinumNecklace.warranty = 4;
        platinumNecklace.stoneType = "Diamond";
        platinumNecklace.claspType = "Clip";
        platinumNecklace.isWaterProof = true;
        platinumNecklace.gender = "Women";
        platinumNecklace.rating = 5;
        platinumNecklace.shape = "Round";
        platinumNecklace.isLimitedEdition = true;

        System.out.println("Brand: " + platinumNecklace.brand);
        System.out.println("Material: " + platinumNecklace.material);
        System.out.println("Color: " + platinumNecklace.color);
        System.out.println("Length: " + platinumNecklace.length);
        System.out.println("Price: " + platinumNecklace.price);

        Necklace antiqueNecklace = new Necklace();
        antiqueNecklace.brand = "HeritageJewels";
        antiqueNecklace.material = "Gold";
        antiqueNecklace.color = "AntiqueGold";
        antiqueNecklace.length = 23;
        antiqueNecklace.price = 85000;
        antiqueNecklace.type = "Traditional";
        antiqueNecklace.design = "TempleDesign";
        antiqueNecklace.isAdjustable = false;
        antiqueNecklace.origin = "India";
        antiqueNecklace.plating = "Gold";
        antiqueNecklace.isHandmade = true;
        antiqueNecklace.warranty = 2;
        antiqueNecklace.stoneType = "Ruby";
        antiqueNecklace.claspType = "Lock";
        antiqueNecklace.isWaterProof = false;
        antiqueNecklace.gender = "Women";
        antiqueNecklace.rating = 5;
        antiqueNecklace.shape = "Round";
        antiqueNecklace.isLimitedEdition = true;

        System.out.println("Brand: " + antiqueNecklace.brand);
        System.out.println("Material: " + antiqueNecklace.material);
        System.out.println("Color: " + antiqueNecklace.color);
        System.out.println("Length: " + antiqueNecklace.length);
        System.out.println("Price: " + antiqueNecklace.price);

        Necklace designerNecklace = new Necklace();
        designerNecklace.brand = "Gucci";
        designerNecklace.material = "Steel";
        designerNecklace.color = "Black";
        designerNecklace.length = 15;
        designerNecklace.price = 15000;
        designerNecklace.type = "Fashion";
        designerNecklace.design = "DesignerStyle";
        designerNecklace.isAdjustable = true;
        designerNecklace.origin = "Italy";
        designerNecklace.plating = "Steel";
        designerNecklace.isHandmade = false;
        designerNecklace.warranty = 1;
        designerNecklace.stoneType = "None";
        designerNecklace.claspType = "Clip";
        designerNecklace.isWaterProof = true;
        designerNecklace.gender = "Unisex";
        designerNecklace.rating = 4;
        designerNecklace.shape = "Oval";
        designerNecklace.isLimitedEdition = false;

        System.out.println("Brand: " + designerNecklace.brand);
        System.out.println("Material: " + designerNecklace.material);
        System.out.println("Color: " + designerNecklace.color);
        System.out.println("Length: " + designerNecklace.length);
        System.out.println("Price: " + designerNecklace.price);

        Necklace vintageNecklace = new Necklace();
        vintageNecklace.brand = "VintageJewels";
        vintageNecklace.material = "Gold";
        vintageNecklace.color = "AntiqueGold";
        vintageNecklace.length = 21;
        vintageNecklace.price = 72000;
        vintageNecklace.type = "Traditional";
        vintageNecklace.design = "VintageStyle";
        vintageNecklace.isAdjustable = false;
        vintageNecklace.origin = "India";
        vintageNecklace.plating = "Gold";
        vintageNecklace.isHandmade = true;
        vintageNecklace.warranty = 2;
        vintageNecklace.stoneType = "Ruby";
        vintageNecklace.claspType = "Hook";
        vintageNecklace.isWaterProof = false;
        vintageNecklace.gender = "Women";
        vintageNecklace.rating = 4;
        vintageNecklace.shape = "Round";
        vintageNecklace.isLimitedEdition = true;

        System.out.println("Brand: " + vintageNecklace.brand);
        System.out.println("Material: " + vintageNecklace.material);
        System.out.println("Color: " + vintageNecklace.color);
        System.out.println("Length: " + vintageNecklace.length);
        System.out.println("Price: " + vintageNecklace.price);
		
		        Necklace modernNecklace = new Necklace();
        modernNecklace.brand = "Fastrack";
        modernNecklace.material = "Steel";
        modernNecklace.color = "Silver";
        modernNecklace.length = 14;
        modernNecklace.price = 2500;
        modernNecklace.type = "Casual";
        modernNecklace.design = "ModernStyle";
        modernNecklace.isAdjustable = true;
        modernNecklace.origin = "India";
        modernNecklace.plating = "Steel";
        modernNecklace.isHandmade = false;
        modernNecklace.warranty = 1;
        modernNecklace.stoneType = "None";
        modernNecklace.claspType = "Clip";
        modernNecklace.isWaterProof = true;
        modernNecklace.gender = "Unisex";
        modernNecklace.rating = 4;
        modernNecklace.shape = "Oval";
        modernNecklace.isLimitedEdition = false;

        System.out.println("Brand: " + modernNecklace.brand);
        System.out.println("Material: " + modernNecklace.material);
        System.out.println("Color: " + modernNecklace.color);
        System.out.println("Length: " + modernNecklace.length);
        System.out.println("Price: " + modernNecklace.price);

        Necklace copperNecklace = new Necklace();
        copperNecklace.brand = "AyurBand";
        copperNecklace.material = "Copper";
        copperNecklace.color = "Copper";
        copperNecklace.length = 16;
        copperNecklace.price = 900;
        copperNecklace.type = "Health";
        copperNecklace.design = "Plain";
        copperNecklace.isAdjustable = true;
        copperNecklace.origin = "India";
        copperNecklace.plating = "None";
        copperNecklace.isHandmade = true;
        copperNecklace.warranty = 1;
        copperNecklace.stoneType = "None";
        copperNecklace.claspType = "Open";
        copperNecklace.isWaterProof = true;
        copperNecklace.gender = "Men";
        copperNecklace.rating = 3;
        copperNecklace.shape = "Round";
        copperNecklace.isLimitedEdition = false;

        System.out.println("Brand: " + copperNecklace.brand);
        System.out.println("Material: " + copperNecklace.material);
        System.out.println("Color: " + copperNecklace.color);
        System.out.println("Length: " + copperNecklace.length);
        System.out.println("Price: " + copperNecklace.price);

        Necklace leatherNecklace = new Necklace();
        leatherNecklace.brand = "Wildcraft";
        leatherNecklace.material = "Leather";
        leatherNecklace.color = "Brown";
        leatherNecklace.length = 12;
        leatherNecklace.price = 1800;
        leatherNecklace.type = "Fashion";
        leatherNecklace.design = "Braided";
        leatherNecklace.isAdjustable = true;
        leatherNecklace.origin = "USA";
        leatherNecklace.plating = "None";
        leatherNecklace.isHandmade = false;
        leatherNecklace.warranty = 1;
        leatherNecklace.stoneType = "None";
        leatherNecklace.claspType = "Magnet";
        leatherNecklace.isWaterProof = false;
        leatherNecklace.gender = "Men";
        leatherNecklace.rating = 4;
        leatherNecklace.shape = "Oval";
        leatherNecklace.isLimitedEdition = false;

        System.out.println("Brand: " + leatherNecklace.brand);
        System.out.println("Material: " + leatherNecklace.material);
        System.out.println("Color: " + leatherNecklace.color);
        System.out.println("Length: " + leatherNecklace.length);
        System.out.println("Price: " + leatherNecklace.price);

        Necklace charmNecklace = new Necklace();
        charmNecklace.brand = "Pandora";
        charmNecklace.material = "Silver";
        charmNecklace.color = "Silver";
        charmNecklace.length = 13;
        charmNecklace.price = 7000;
        charmNecklace.type = "Charm";
        charmNecklace.design = "CharmStyle";
        charmNecklace.isAdjustable = true;
        charmNecklace.origin = "Denmark";
        charmNecklace.plating = "Silver";
        charmNecklace.isHandmade = false;
        charmNecklace.warranty = 2;
        charmNecklace.stoneType = "Crystal";
        charmNecklace.claspType = "Lock";
        charmNecklace.isWaterProof = false;
        charmNecklace.gender = "Women";
        charmNecklace.rating = 5;
        charmNecklace.shape = "Round";
        charmNecklace.isLimitedEdition = false;

        System.out.println("Brand: " + charmNecklace.brand);
        System.out.println("Material: " + charmNecklace.material);
        System.out.println("Color: " + charmNecklace.color);
        System.out.println("Length: " + charmNecklace.length);
        System.out.println("Price: " + charmNecklace.price);

        Necklace beadNecklace = new Necklace();
        beadNecklace.brand = "HandCraft";
        beadNecklace.material = "Beads";
        beadNecklace.color = "Multicolor";
        beadNecklace.length = 11;
        beadNecklace.price = 600;
        beadNecklace.type = "Casual";
        beadNecklace.design = "Beaded";
        beadNecklace.isAdjustable = true;
        beadNecklace.origin = "India";
        beadNecklace.plating = "None";
        beadNecklace.isHandmade = true;
        beadNecklace.warranty = 0;
        beadNecklace.stoneType = "None";
        beadNecklace.claspType = "Elastic";
        beadNecklace.isWaterProof = false;
        beadNecklace.gender = "Unisex";
        beadNecklace.rating = 3;
        beadNecklace.shape = "Round";
        beadNecklace.isLimitedEdition = false;

        System.out.println("Brand: " + beadNecklace.brand);
        System.out.println("Material: " + beadNecklace.material);
        System.out.println("Color: " + beadNecklace.color);
        System.out.println("Length: " + beadNecklace.length);
        System.out.println("Price: " + beadNecklace.price);

        Necklace steelNecklace = new Necklace();
        steelNecklace.brand = "Titan";
        steelNecklace.material = "Steel";
        steelNecklace.color = "Grey";
        steelNecklace.length = 16;
        steelNecklace.price = 3200;
        steelNecklace.type = "Casual";
        steelNecklace.design = "Chain";
        steelNecklace.isAdjustable = true;
        steelNecklace.origin = "India";
        steelNecklace.plating = "Steel";
        steelNecklace.isHandmade = false;
        steelNecklace.warranty = 2;
        steelNecklace.stoneType = "None";
        steelNecklace.claspType = "Clip";
        steelNecklace.isWaterProof = true;
        steelNecklace.gender = "Men";
        steelNecklace.rating = 4;
        steelNecklace.shape = "Oval";
        steelNecklace.isLimitedEdition = false;

        System.out.println("Brand: " + steelNecklace.brand);
        System.out.println("Material: " + steelNecklace.material);
        System.out.println("Color: " + steelNecklace.color);
        System.out.println("Length: " + steelNecklace.length);
        System.out.println("Price: " + steelNecklace.price);

        Necklace platinumNecklace2 = new Necklace();
        platinumNecklace2.brand = "Cartier";
        platinumNecklace2.material = "Platinum";
        platinumNecklace2.color = "Silver";
        platinumNecklace2.length = 25;
        platinumNecklace2.price = 150000;
        platinumNecklace2.type = "Luxury";
        platinumNecklace2.design = "Elegant";
        platinumNecklace2.isAdjustable = false;
        platinumNecklace2.origin = "France";
        platinumNecklace2.plating = "Platinum";
        platinumNecklace2.isHandmade = true;
        platinumNecklace2.warranty = 5;
        platinumNecklace2.stoneType = "Diamond";
        platinumNecklace2.claspType = "Lock";
        platinumNecklace2.isWaterProof = true;
        platinumNecklace2.gender = "Women";
        platinumNecklace2.rating = 5;
        platinumNecklace2.shape = "Round";
        platinumNecklace2.isLimitedEdition = true;

        System.out.println("Brand: " + platinumNecklace2.brand);
        System.out.println("Material: " + platinumNecklace2.material);
        System.out.println("Color: " + platinumNecklace2.color);
        System.out.println("Length: " + platinumNecklace2.length);
        System.out.println("Price: " + platinumNecklace2.price);
		
		        System.out.println("\n-----------Parameterized Constructor Necklaces-----------\n");

        Necklace goldNecklace1 = new Necklace("Tanishq","Gold","Golden",20,55000,"Luxury","Traditional",true,"India","Gold",true,2,"Diamond","Hook",false,"Women",5,"Round",false);
        System.out.println("Brand: " + goldNecklace1.brand);
        System.out.println("Material: " + goldNecklace1.material);
        System.out.println("Color: " + goldNecklace1.color);
        System.out.println("Length: " + goldNecklace1.length);
        System.out.println("Price: " + goldNecklace1.price);

        Necklace silverNecklace1 = new Necklace("Giva","Silver","Silver",18,4500,"Casual","Modern",true,"India","Silver",false,1,"None","Clip",true,"Women",4,"Oval",false);
        System.out.println("Brand: " + silverNecklace1.brand);
        System.out.println("Material: " + silverNecklace1.material);
        System.out.println("Color: " + silverNecklace1.color);
        System.out.println("Length: " + silverNecklace1.length);
        System.out.println("Price: " + silverNecklace1.price);

        Necklace diamondNecklace1 = new Necklace("Malabar","Gold","Gold",22,120000,"Premium","Royal",false,"Dubai","Gold",true,3,"Diamond","Lock",true,"Women",5,"Round",true);
        System.out.println("Brand: " + diamondNecklace1.brand);
        System.out.println("Material: " + diamondNecklace1.material);
        System.out.println("Color: " + diamondNecklace1.color);
        System.out.println("Length: " + diamondNecklace1.length);
        System.out.println("Price: " + diamondNecklace1.price);

        Necklace pearlNecklace1 = new Necklace("Kalyan","Pearl","White",19,8000,"Classic","PearlChain",true,"India","None",true,1,"Pearl","Hook",false,"Women",4,"Round",false);
        System.out.println("Brand: " + pearlNecklace1.brand);
        System.out.println("Material: " + pearlNecklace1.material);
        System.out.println("Color: " + pearlNecklace1.color);
        System.out.println("Length: " + pearlNecklace1.length);
        System.out.println("Price: " + pearlNecklace1.price);

        Necklace rubyNecklace1 = new Necklace("Tanishq","Gold","Red",21,65000,"Luxury","RubyStudded",false,"India","Gold",true,2,"Ruby","Lock",true,"Women",5,"Round",true);
        System.out.println("Brand: " + rubyNecklace1.brand);
        System.out.println("Material: " + rubyNecklace1.material);
        System.out.println("Color: " + rubyNecklace1.color);
        System.out.println("Length: " + rubyNecklace1.length);
        System.out.println("Price: " + rubyNecklace1.price);

        Necklace emeraldNecklace1 = new Necklace("Malabar","Gold","Green",22,70000,"Premium","EmeraldDesign",false,"Dubai","Gold",true,3,"Emerald","Lock",true,"Women",5,"Oval",true);
        System.out.println("Brand: " + emeraldNecklace1.brand);
        System.out.println("Material: " + emeraldNecklace1.material);
        System.out.println("Color: " + emeraldNecklace1.color);
        System.out.println("Length: " + emeraldNecklace1.length);
        System.out.println("Price: " + emeraldNecklace1.price);

        Necklace platinumNecklace1 = new Necklace("CaratLane","Platinum","Silver",20,90000,"Luxury","Modern",false,"USA","Platinum",false,4,"Diamond","Clip",true,"Women",5,"Round",true);
        System.out.println("Brand: " + platinumNecklace1.brand);
        System.out.println("Material: " + platinumNecklace1.material);
        System.out.println("Color: " + platinumNecklace1.color);
        System.out.println("Length: " + platinumNecklace1.length);
        System.out.println("Price: " + platinumNecklace1.price);

        Necklace antiqueNecklace1 = new Necklace("HeritageJewels","Gold","AntiqueGold",23,85000,"Traditional","TempleDesign",false,"India","Gold",true,2,"Ruby","Lock",false,"Women",5,"Round",true);
        System.out.println("Brand: " + antiqueNecklace1.brand);
        System.out.println("Material: " + antiqueNecklace1.material);
        System.out.println("Color: " + antiqueNecklace1.color);
        System.out.println("Length: " + antiqueNecklace1.length);
        System.out.println("Price: " + antiqueNecklace1.price);

        Necklace designerNecklace1 = new Necklace("Gucci","Steel","Black",15,15000,"Fashion","DesignerStyle",true,"Italy","Steel",false,1,"None","Clip",true,"Unisex",4,"Oval",false);
        System.out.println("Brand: " + designerNecklace1.brand);
        System.out.println("Material: " + designerNecklace1.material);
        System.out.println("Color: " + designerNecklace1.color);
        System.out.println("Length: " + designerNecklace1.length);
        System.out.println("Price: " + designerNecklace1.price);

        Necklace vintageNecklace1 = new Necklace("VintageJewels","Gold","AntiqueGold",21,72000,"Traditional","VintageStyle",false,"India","Gold",true,2,"Ruby","Hook",false,"Women",4,"Round",true);
        System.out.println("Brand: " + vintageNecklace1.brand);
        System.out.println("Material: " + vintageNecklace1.material);
        System.out.println("Color: " + vintageNecklace1.color);
        System.out.println("Length: " + vintageNecklace1.length);
        System.out.println("Price: " + vintageNecklace1.price);
		
		        Necklace modernNecklace1 = new Necklace("Fastrack","Steel","Silver",14,2500,"Casual","ModernStyle",true,"India","Steel",false,1,"None","Clip",true,"Unisex",4,"Oval",false);
        System.out.println("Brand: " + modernNecklace1.brand);
        System.out.println("Material: " + modernNecklace1.material);
        System.out.println("Color: " + modernNecklace1.color);
        System.out.println("Length: " + modernNecklace1.length);
        System.out.println("Price: " + modernNecklace1.price);

        Necklace copperNecklace1 = new Necklace("AyurBand","Copper","Copper",16,900,"Health","Plain",true,"India","None",true,1,"None","Open",true,"Men",3,"Round",false);
        System.out.println("Brand: " + copperNecklace1.brand);
        System.out.println("Material: " + copperNecklace1.material);
        System.out.println("Color: " + copperNecklace1.color);
        System.out.println("Length: " + copperNecklace1.length);
        System.out.println("Price: " + copperNecklace1.price);

        Necklace leatherNecklace1 = new Necklace("Wildcraft","Leather","Brown",12,1800,"Fashion","Braided",true,"USA","None",false,1,"None","Magnet",false,"Men",4,"Oval",false);
        System.out.println("Brand: " + leatherNecklace1.brand);
        System.out.println("Material: " + leatherNecklace1.material);
        System.out.println("Color: " + leatherNecklace1.color);
        System.out.println("Length: " + leatherNecklace1.length);
        System.out.println("Price: " + leatherNecklace1.price);

        Necklace charmNecklace1 = new Necklace("Pandora","Silver","Silver",13,7000,"Charm","CharmStyle",true,"Denmark","Silver",false,2,"Crystal","Lock",false,"Women",5,"Round",false);
        System.out.println("Brand: " + charmNecklace1.brand);
        System.out.println("Material: " + charmNecklace1.material);
        System.out.println("Color: " + charmNecklace1.color);
        System.out.println("Length: " + charmNecklace1.length);
        System.out.println("Price: " + charmNecklace1.price);

        Necklace beadNecklace1 = new Necklace("HandCraft","Beads","Multicolor",11,600,"Casual","Beaded",true,"India","None",true,0,"None","Elastic",false,"Unisex",3,"Round",false);
        System.out.println("Brand: " + beadNecklace1.brand);
        System.out.println("Material: " + beadNecklace1.material);
        System.out.println("Color: " + beadNecklace1.color);
        System.out.println("Length: " + beadNecklace1.length);
        System.out.println("Price: " + beadNecklace1.price);

        Necklace steelNecklace1 = new Necklace("Titan","Steel","Grey",16,3200,"Casual","Chain",true,"India","Steel",false,2,"None","Clip",true,"Men",4,"Oval",false);
        System.out.println("Brand: " + steelNecklace1.brand);
        System.out.println("Material: " + steelNecklace1.material);
        System.out.println("Color: " + steelNecklace1.color);
        System.out.println("Length: " + steelNecklace1.length);
        System.out.println("Price: " + steelNecklace1.price);

        Necklace platinumNecklace3 = new Necklace("Cartier","Platinum","Silver",25,150000,"Luxury","Elegant",false,"France","Platinum",true,5,"Diamond","Lock",true,"Women",5,"Round",true);
        System.out.println("Brand: " + platinumNecklace3.brand);
        System.out.println("Material: " + platinumNecklace3.material);
        System.out.println("Color: " + platinumNecklace3.color);
        System.out.println("Length: " + platinumNecklace3.length);
        System.out.println("Price: " + platinumNecklace3.price);

        Necklace antiqueNecklace2 = new Necklace("HeritageJewels","Gold","AntiqueGold",23,85000,"Traditional","TempleDesign",false,"India","Gold",true,2,"Ruby","Lock",false,"Women",5,"Round",true);
        System.out.println("Brand: " + antiqueNecklace2.brand);
        System.out.println("Material: " + antiqueNecklace2.material);
        System.out.println("Color: " + antiqueNecklace2.color);
        System.out.println("Length: " + antiqueNecklace2.length);
        System.out.println("Price: " + antiqueNecklace2.price);

        Necklace designerNecklace2 = new Necklace("Gucci","Steel","Black",15,15000,"Fashion","DesignerStyle",true,"Italy","Steel",false,1,"None","Clip",true,"Unisex",4,"Oval",false);
        System.out.println("Brand: " + designerNecklace2.brand);
        System.out.println("Material: " + designerNecklace2.material);
        System.out.println("Color: " + designerNecklace2.color);
        System.out.println("Length: " + designerNecklace2.length);
        System.out.println("Price: " + designerNecklace2.price);

        Necklace vintageNecklace2 = new Necklace("VintageJewels","Gold","AntiqueGold",21,72000,"Traditional","VintageStyle",false,"India","Gold",true,2,"Ruby","Hook",false,"Women",4,"Round",true);
        System.out.println("Brand: " + vintageNecklace2.brand);
        System.out.println("Material: " + vintageNecklace2.material);
        System.out.println("Color: " + vintageNecklace2.color);
        System.out.println("Length: " + vintageNecklace2.length);
        System.out.println("Price: " + vintageNecklace2.price);

        Necklace modernNecklace2 = new Necklace("Fastrack","Steel","Silver",14,2500,"Casual","ModernStyle",true,"India","Steel",false,1,"None","Clip",true,"Unisex",4,"Oval",false);
        System.out.println("Brand: " + modernNecklace2.brand);
        System.out.println("Material: " + modernNecklace2.material);
        System.out.println("Color: " + modernNecklace2.color);
        System.out.println("Length: " + modernNecklace2.length);
        System.out.println("Price: " + modernNecklace2.price);

        Necklace copperNecklace2 = new Necklace("AyurBand","Copper","Copper",16,900,"Health","Plain",true,"India","None",true,1,"None","Open",true,"Men",3,"Round",false);
        System.out.println("Brand: " + copperNecklace2.brand);
        System.out.println("Material: " + copperNecklace2.material);
        System.out.println("Color: " + copperNecklace2.color);
        System.out.println("Length: " + copperNecklace2.length);
        System.out.println("Price: " + copperNecklace2.price);

        Necklace leatherNecklace2 = new Necklace("Wildcraft","Leather","Brown",12,1800,"Fashion","Braided",true,"USA","None",false,1,"None","Magnet",false,"Men",4,"Oval",false);
        System.out.println("Brand: " + leatherNecklace2.brand);
        System.out.println("Material: " + leatherNecklace2.material);
        System.out.println("Color: " + leatherNecklace2.color);
        System.out.println("Length: " + leatherNecklace2.length);
        System.out.println("Price: " + leatherNecklace2.price);

        Necklace charmNecklace2 = new Necklace("Pandora","Silver","Silver",13,7000,"Charm","CharmStyle",true,"Denmark","Silver",false,2,"Crystal","Lock",false,"Women",5,"Round",false);
        System.out.println("Brand: " + charmNecklace2.brand);
        System.out.println("Material: " + charmNecklace2.material);
        System.out.println("Color: " + charmNecklace2.color);
        System.out.println("Length: " + charmNecklace2.length);
        System.out.println("Price: " + charmNecklace2.price);
		
		        Necklace beadNecklace2 = new Necklace("HandCraft","Beads","Multicolor",11,600,"Casual","Beaded",true,"India","None",true,0,"None","Elastic",false,"Unisex",3,"Round",false);
        System.out.println("Brand: " + beadNecklace2.brand);
        System.out.println("Material: " + beadNecklace2.material);
        System.out.println("Color: " + beadNecklace2.color);
        System.out.println("Length: " + beadNecklace2.length);
        System.out.println("Price: " + beadNecklace2.price);

        Necklace steelNecklace2 = new Necklace("Titan","Steel","Grey",16,3200,"Casual","Chain",true,"India","Steel",false,2,"None","Clip",true,"Men",4,"Oval",false);
        System.out.println("Brand: " + steelNecklace2.brand);
        System.out.println("Material: " + steelNecklace2.material);
        System.out.println("Color: " + steelNecklace2.color);
        System.out.println("Length: " + steelNecklace2.length);
        System.out.println("Price: " + steelNecklace2.price);

        Necklace platinumNecklace4 = new Necklace("Cartier","Platinum","Silver",25,150000,"Luxury","Elegant",false,"France","Platinum",true,5,"Diamond","Lock",true,"Women",5,"Round",true);
        System.out.println("Brand: " + platinumNecklace4.brand);
        System.out.println("Material: " + platinumNecklace4.material);
        System.out.println("Color: " + platinumNecklace4.color);
        System.out.println("Length: " + platinumNecklace4.length);
        System.out.println("Price: " + platinumNecklace4.price);

        Necklace antiqueNecklace3 = new Necklace("HeritageJewels","Gold","AntiqueGold",23,85000,"Traditional","TempleDesign",false,"India","Gold",true,2,"Ruby","Lock",false,"Women",5,"Round",true);
        System.out.println("Brand: " + antiqueNecklace3.brand);
        System.out.println("Material: " + antiqueNecklace3.material);
        System.out.println("Color: " + antiqueNecklace3.color);
        System.out.println("Length: " + antiqueNecklace3.length);
        System.out.println("Price: " + antiqueNecklace3.price);

        Necklace designerNecklace3 = new Necklace("Gucci","Steel","Black",15,15000,"Fashion","DesignerStyle",true,"Italy","Steel",false,1,"None","Clip",true,"Unisex",4,"Oval",false);
        System.out.println("Brand: " + designerNecklace3.brand);
        System.out.println("Material: " + designerNecklace3.material);
        System.out.println("Color: " + designerNecklace3.color);
        System.out.println("Length: " + designerNecklace3.length);
        System.out.println("Price: " + designerNecklace3.price);

        Necklace vintageNecklace3 = new Necklace("VintageJewels","Gold","AntiqueGold",21,72000,"Traditional","VintageStyle",false,"India","Gold",true,2,"Ruby","Hook",false,"Women",4,"Round",true);
        System.out.println("Brand: " + vintageNecklace3.brand);
        System.out.println("Material: " + vintageNecklace3.material);
        System.out.println("Color: " + vintageNecklace3.color);
        System.out.println("Length: " + vintageNecklace3.length);
        System.out.println("Price: " + vintageNecklace3.price);

        Necklace modernNecklace3 = new Necklace("Fastrack","Steel","Silver",14,2500,"Casual","ModernStyle",true,"India","Steel",false,1,"None","Clip",true,"Unisex",4,"Oval",false);
        System.out.println("Brand: " + modernNecklace3.brand);
        System.out.println("Material: " + modernNecklace3.material);
        System.out.println("Color: " + modernNecklace3.color);
        System.out.println("Length: " + modernNecklace3.length);
        System.out.println("Price: " + modernNecklace3.price);

        Necklace copperNecklace3 = new Necklace("AyurBand","Copper","Copper",16,900,"Health","Plain",true,"India","None",true,1,"None","Open",true,"Men",3,"Round",false);
        System.out.println("Brand: " + copperNecklace3.brand);
        System.out.println("Material: " + copperNecklace3.material);
        System.out.println("Color: " + copperNecklace3.color);
        System.out.println("Length: " + copperNecklace3.length);
        System.out.println("Price: " + copperNecklace3.price);

        Necklace leatherNecklace3 = new Necklace("Wildcraft","Leather","Brown",12,1800,"Fashion","Braided",true,"USA","None",false,1,"None","Magnet",false,"Men",4,"Oval",false);
        System.out.println("Brand: " + leatherNecklace3.brand);
        System.out.println("Material: " + leatherNecklace3.material);
        System.out.println("Color: " + leatherNecklace3.color);
        System.out.println("Length: " + leatherNecklace3.length);
        System.out.println("Price: " + leatherNecklace3.price);

        Necklace charmNecklace3 = new Necklace("Pandora","Silver","Silver",13,7000,"Charm","CharmStyle",true,"Denmark","Silver",false,2,"Crystal","Lock",false,"Women",5,"Round",false);
        System.out.println("Brand: " + charmNecklace3.brand);
        System.out.println("Material: " + charmNecklace3.material);
        System.out.println("Color: " + charmNecklace3.color);
        System.out.println("Length: " + charmNecklace3.length);
        System.out.println("Price: " + charmNecklace3.price);

        Necklace beadNecklace3 = new Necklace("HandCraft","Beads","Multicolor",11,600,"Casual","Beaded",true,"India","None",true,0,"None","Elastic",false,"Unisex",3,"Round",false);
        System.out.println("Brand: " + beadNecklace3.brand);
        System.out.println("Material: " + beadNecklace3.material);
        System.out.println("Color: " + beadNecklace3.color);
        System.out.println("Length: " + beadNecklace3.length);
        System.out.println("Price: " + beadNecklace3.price);

        Necklace steelNecklace3 = new Necklace("Titan","Steel","Grey",16,3200,"Casual","Chain",true,"India","Steel",false,2,"None","Clip",true,"Men",4,"Oval",false);
        System.out.println("Brand: " + steelNecklace3.brand);
        System.out.println("Material: " + steelNecklace3.material);
        System.out.println("Color: " + steelNecklace3.color);
        System.out.println("Length: " + steelNecklace3.length);
        System.out.println("Price: " + steelNecklace3.price);

        Necklace platinumNecklace5 = new Necklace("Cartier","Platinum","Silver",25,150000,"Luxury","Elegant",false,"France","Platinum",true,5,"Diamond","Lock",true,"Women",5,"Round",true);
        System.out.println("Brand: " + platinumNecklace5.brand);
        System.out.println("Material: " + platinumNecklace5.material);
        System.out.println("Color: " + platinumNecklace5.color);
        System.out.println("Length: " + platinumNecklace5.length);
        System.out.println("Price: " + platinumNecklace5.price);
	}
}