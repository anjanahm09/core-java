class CoffeeRunner {

    public static void main(String[] args) {

        System.out.println("-----------Default Constructor Coffees-----------\n");

        Coffee espresso = new Coffee();
        espresso.type = "Espresso";
        espresso.price = 120;
        System.out.println("Coffee type is: " + espresso.type);
        System.out.println("Coffee price is: " + espresso.price);

        Coffee latte = new Coffee();
        latte.type = "Latte";
        latte.price = 150;
        System.out.println("Coffee type is: " + latte.type);
        System.out.println("Coffee price is: " + latte.price);

        Coffee cappuccino = new Coffee();
        cappuccino.type = "Cappuccino";
        cappuccino.price = 160;
        System.out.println("Coffee type is: " + cappuccino.type);
        System.out.println("Coffee price is: " + cappuccino.price);

        Coffee americano = new Coffee();
        americano.type = "Americano";
        americano.price = 130;
        System.out.println("Coffee type is: " + americano.type);
        System.out.println("Coffee price is: " + americano.price);

        Coffee mocha = new Coffee();
        mocha.type = "Mocha";
        mocha.price = 170;
        System.out.println("Coffee type is: " + mocha.type);
        System.out.println("Coffee price is: " + mocha.price);

        Coffee flatWhite = new Coffee();
        flatWhite.type = "Flat White";
        flatWhite.price = 155;
        System.out.println("Coffee type is: " + flatWhite.type);
        System.out.println("Coffee price is: " + flatWhite.price);

        Coffee macchiato = new Coffee();
        macchiato.type = "Macchiato";
        macchiato.price = 145;
        System.out.println("Coffee type is: " + macchiato.type);
        System.out.println("Coffee price is: " + macchiato.price);

        Coffee irish = new Coffee();
        irish.type = "Irish";
        irish.price = 200;
        System.out.println("Coffee type is: " + irish.type);
        System.out.println("Coffee price is: " + irish.price);

        Coffee black = new Coffee();
        black.type = "Black";
        black.price = 100;
        System.out.println("Coffee type is: " + black.type);
        System.out.println("Coffee price is: " + black.price);

        Coffee filter = new Coffee();
        filter.type = "Filter";
        filter.price = 90;
        System.out.println("Coffee type is: " + filter.type);
        System.out.println("Coffee price is: " + filter.price);

        Coffee coldBrew = new Coffee();
        coldBrew.type = "Cold Brew";
        coldBrew.price = 180;
        System.out.println("Coffee type is: " + coldBrew.type);
        System.out.println("Coffee price is: " + coldBrew.price);

        Coffee frappe = new Coffee();
        frappe.type = "Frappe";
        frappe.price = 175;
        System.out.println("Coffee type is: " + frappe.type);
        System.out.println("Coffee price is: " + frappe.price);

        Coffee caramel = new Coffee();
        caramel.type = "Caramel";
        caramel.price = 165;
        System.out.println("Coffee type is: " + caramel.type);
        System.out.println("Coffee price is: " + caramel.price);

        Coffee vanilla = new Coffee();
        vanilla.type = "Vanilla";
        vanilla.price = 160;
        System.out.println("Coffee type is: " + vanilla.type);
        System.out.println("Coffee price is: " + vanilla.price);

        Coffee hazelnut = new Coffee();
        hazelnut.type = "Hazelnut";
        hazelnut.price = 170;
        System.out.println("Coffee type is: " + hazelnut.type);
        System.out.println("Coffee price is: " + hazelnut.price);

        Coffee iced = new Coffee();
        iced.type = "Iced";
        iced.price = 150;
        System.out.println("Coffee type is: " + iced.type);
        System.out.println("Coffee price is: " + iced.price);

        Coffee strong = new Coffee();
        strong.type = "Strong";
        strong.price = 140;
        System.out.println("Coffee type is: " + strong.type);
        System.out.println("Coffee price is: " + strong.price);

        Coffee light = new Coffee();
        light.type = "Light";
        light.price = 110;
        System.out.println("Coffee type is: " + light.type);
        System.out.println("Coffee price is: " + light.price);

        Coffee doubleShot = new Coffee();
        doubleShot.type = "Double Shot";
        doubleShot.price = 190;
        System.out.println("Coffee type is: " + doubleShot.type);
        System.out.println("Coffee price is: " + doubleShot.price);

        Coffee tripleShot = new Coffee();
        tripleShot.type = "Triple Shot";
        tripleShot.price = 210;
        System.out.println("Coffee type is: " + tripleShot.type);
        System.out.println("Coffee price is: " + tripleShot.price);

        Coffee butterCoffee = new Coffee();
        butterCoffee.type = "Butter Coffee";
        butterCoffee.price = 220;
        System.out.println("Coffee type is: " + butterCoffee.type);
        System.out.println("Coffee price is: " + butterCoffee.price);

        Coffee coconutCoffee = new Coffee();
        coconutCoffee.type = "Coconut Coffee";
        coconutCoffee.price = 195;
        System.out.println("Coffee type is: " + coconutCoffee.type);
        System.out.println("Coffee price is: " + coconutCoffee.price);

        Coffee almondCoffee = new Coffee();
        almondCoffee.type = "Almond Coffee";
        almondCoffee.price = 185;
        System.out.println("Coffee type is: " + almondCoffee.type);
        System.out.println("Coffee price is: " + almondCoffee.price);

        Coffee chicoryCoffee = new Coffee();
        chicoryCoffee.type = "Chicory Coffee";
        chicoryCoffee.price = 135;
        System.out.println("Coffee type is: " + chicoryCoffee.type);
        System.out.println("Coffee price is: " + chicoryCoffee.price);

        Coffee instantCoffee = new Coffee();
        instantCoffee.type = "Instant Coffee";
        instantCoffee.price = 80;
        System.out.println("Coffee type is: " + instantCoffee.type);
        System.out.println("Coffee price is: " + instantCoffee.price);


        System.out.println("\n-----------Parameterized Constructor Coffees-----------");

        Coffee espresso1 = new Coffee("Espresso",120);
        System.out.println("Coffee type is: " + espresso1.type);
        System.out.println("Coffee price is: " + espresso1.price);

        Coffee latte1 = new Coffee("Latte",150);
        System.out.println("Coffee type is: " + latte1.type);
        System.out.println("Coffee price is: " + latte1.price);

        Coffee cappuccino1 = new Coffee("Cappuccino",160);
        System.out.println("Coffee type is: " + cappuccino1.type);
        System.out.println("Coffee price is: " + cappuccino1.price);

        Coffee americano1 = new Coffee("Americano",130);
        System.out.println("Coffee type is: " + americano1.type);
        System.out.println("Coffee price is: " + americano1.price);

        Coffee mocha1 = new Coffee("Mocha",170);
        System.out.println("Coffee type is: " + mocha1.type);
        System.out.println("Coffee price is: " + mocha1.price);

        Coffee flatWhite1 = new Coffee("Flat White",155);
        System.out.println("Coffee type is: " + flatWhite1.type);
        System.out.println("Coffee price is: " + flatWhite1.price);

        Coffee macchiato1 = new Coffee("Macchiato",145);
        System.out.println("Coffee type is: " + macchiato1.type);
        System.out.println("Coffee price is: " + macchiato1.price);

        Coffee irish1 = new Coffee("Irish",200);
        System.out.println("Coffee type is: " + irish1.type);
        System.out.println("Coffee price is: " + irish1.price);

        Coffee black1 = new Coffee("Black",100);
        System.out.println("Coffee type is: " + black1.type);
        System.out.println("Coffee price is: " + black1.price);

        Coffee filter1 = new Coffee("Filter",90);
        System.out.println("Coffee type is: " + filter1.type);
        System.out.println("Coffee price is: " + filter1.price);

        Coffee coldBrew1 = new Coffee("Cold Brew",180);
        System.out.println("Coffee type is: " + coldBrew1.type);
        System.out.println("Coffee price is: " + coldBrew1.price);

        Coffee frappe1 = new Coffee("Frappe",175);
        System.out.println("Coffee type is: " + frappe1.type);
        System.out.println("Coffee price is: " + frappe1.price);

        Coffee caramel1 = new Coffee("Caramel",165);
        System.out.println("Coffee type is: " + caramel1.type);
        System.out.println("Coffee price is: " + caramel1.price);

        Coffee vanilla1 = new Coffee("Vanilla",160);
        System.out.println("Coffee type is: " + vanilla1.type);
        System.out.println("Coffee price is: " + vanilla1.price);

        Coffee hazelnut1 = new Coffee("Hazelnut",170);
        System.out.println("Coffee type is: " + hazelnut1.type);
        System.out.println("Coffee price is: " + hazelnut1.price);

        Coffee iced1 = new Coffee("Iced",150);
        System.out.println("Coffee type is: " + iced1.type);
        System.out.println("Coffee price is: " + iced1.price);

        Coffee strong1 = new Coffee("Strong",140);
        System.out.println("Coffee type is: " + strong1.type);
        System.out.println("Coffee price is: " + strong1.price);

        Coffee light1 = new Coffee("Light",110);
        System.out.println("Coffee type is: " + light1.type);
        System.out.println("Coffee price is: " + light1.price);

        Coffee doubleShot1 = new Coffee("Double Shot",190);
        System.out.println("Coffee type is: " + doubleShot1.type);
        System.out.println("Coffee price is: " + doubleShot1.price);

        Coffee tripleShot1 = new Coffee("Triple Shot",210);
        System.out.println("Coffee type is: " + tripleShot1.type);
        System.out.println("Coffee price is: " + tripleShot1.price);

        Coffee butterCoffee1 = new Coffee("Butter Coffee",220);
        System.out.println("Coffee type is: " + butterCoffee1.type);
        System.out.println("Coffee price is: " + butterCoffee1.price);

        Coffee coconutCoffee1 = new Coffee("Coconut Coffee",195);
        System.out.println("Coffee type is: " + coconutCoffee1.type);
        System.out.println("Coffee price is: " + coconutCoffee1.price);

        Coffee almondCoffee1 = new Coffee("Almond Coffee",185);
        System.out.println("Coffee type is: " + almondCoffee1.type);
        System.out.println("Coffee price is: " + almondCoffee1.price);

        Coffee chicoryCoffee1 = new Coffee("Chicory Coffee",135);
        System.out.println("Coffee type is: " + chicoryCoffee1.type);
        System.out.println("Coffee price is: " + chicoryCoffee1.price);

        Coffee instantCoffee1 = new Coffee("Instant Coffee",80);
        System.out.println("Coffee type is: " + instantCoffee1.type);
        System.out.println("Coffee price is: " + instantCoffee1.price);

    }
}