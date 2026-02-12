class PrinterExecutor {
    public static void main(String[] print) {

        boolean ref = Printer.onOrOff();
        System.out.println("Printer status : " + ref);

        Printer.increaseCopies();
        Printer.increaseCopies();
        Printer.increaseCopies();
        Printer.increaseCopies();
        Printer.increaseCopies();
        Printer.increaseCopies();   
		
        Printer.decreaseCopies();
        Printer.decreaseCopies();
        Printer.decreaseCopies();
        Printer.decreaseCopies();
        Printer.decreaseCopies();
        Printer.decreaseCopies();   
    }
}
