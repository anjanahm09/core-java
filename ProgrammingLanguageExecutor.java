class ProgrammingLanguageExecutor{
       public static void main(String[] args){
          ProgrammingLanguage programminglanguage1 = new ProgrammingLanguage();
          programminglanguage1.programminglanguageId = 1;
          programminglanguage1.programminglanguageName = "Java";
          programminglanguage1.programminglanguageLocation = "USA";

          Syntax syntax1 = new Syntax();
          syntax1.syntaxName = "Class Declaration";
          syntax1.syntaxType = "OOP";
          syntax1.syntaxCategory = "Structure";
          syntax1.syntaxDetail = "public class Example {}";
          syntax1.syntaxValue = 10;
          programminglanguage1.syntax = syntax1;

          ProgrammingLanguage programminglanguage2 = new ProgrammingLanguage();
          programminglanguage2.programminglanguageId = 2;
          programminglanguage2.programminglanguageName = "Python";
          programminglanguage2.programminglanguageLocation = "Netherlands";

          Syntax syntax2 = new Syntax();
          syntax2.syntaxName = "Indentation";
          syntax2.syntaxType = "Structure";
          syntax2.syntaxCategory = "Formatting";
          syntax2.syntaxDetail = "Used instead of braces";
          syntax2.syntaxValue = 20;
          programminglanguage2.syntax = syntax2;

          ProgrammingLanguage programminglanguage3 = new ProgrammingLanguage();
          programminglanguage3.programminglanguageId = 3;
          programminglanguage3.programminglanguageName = "C";
          programminglanguage3.programminglanguageLocation = "USA";

          Syntax syntax3 = new Syntax();
          syntax3.syntaxName = "Pointer";
          syntax3.syntaxType = "Memory";
          syntax3.syntaxCategory = "Advanced";
          syntax3.syntaxDetail = "int *ptr;";
          syntax3.syntaxValue = 30;
          programminglanguage3.syntax = syntax3;

          ProgrammingLanguage programminglanguage4 = new ProgrammingLanguage();
          programminglanguage4.programminglanguageId = 4;
          programminglanguage4.programminglanguageName = "C++";
          programminglanguage4.programminglanguageLocation = "Denmark";

          Syntax syntax4 = new Syntax();
          syntax4.syntaxName = "Namespace";
          syntax4.syntaxType = "OOP";
          syntax4.syntaxCategory = "Structure";
          syntax4.syntaxDetail = "using namespace std;";
          syntax4.syntaxValue = 40;
          programminglanguage4.syntax = syntax4;

          ProgrammingLanguage programminglanguage5 = new ProgrammingLanguage();
          programminglanguage5.programminglanguageId = 5;
          programminglanguage5.programminglanguageName = "JavaScript";
          programminglanguage5.programminglanguageLocation = "USA";

          Syntax syntax5 = new Syntax();
          syntax5.syntaxName = "Arrow Function";
          syntax5.syntaxType = "Function";
          syntax5.syntaxCategory = "ES6";
          syntax5.syntaxDetail = "() => {}";
          syntax5.syntaxValue = 50;
          programminglanguage5.syntax = syntax5;

          ProgrammingLanguage programminglanguage6 = new ProgrammingLanguage();
          programminglanguage6.programminglanguageId = 6;
          programminglanguage6.programminglanguageName = "C#";
          programminglanguage6.programminglanguageLocation = "USA";

          Syntax syntax6 = new Syntax();
          syntax6.syntaxName = "Property";
          syntax6.syntaxType = "OOP";
          syntax6.syntaxCategory = "Encapsulation";
          syntax6.syntaxDetail = "public int Age {get; set;}";
          syntax6.syntaxValue = 60;
          programminglanguage6.syntax = syntax6;

          ProgrammingLanguage programminglanguage7 = new ProgrammingLanguage();
          programminglanguage7.programminglanguageId = 7;
          programminglanguage7.programminglanguageName = "Go";
          programminglanguage7.programminglanguageLocation = "USA";

          Syntax syntax7 = new Syntax();
          syntax7.syntaxName = "Goroutine";
          syntax7.syntaxType = "Concurrency";
          syntax7.syntaxCategory = "Thread";
          syntax7.syntaxDetail = "go functionName()";
          syntax7.syntaxValue = 70;
          programminglanguage7.syntax = syntax7;

          ProgrammingLanguage programminglanguage8 = new ProgrammingLanguage();
          programminglanguage8.programminglanguageId = 8;
          programminglanguage8.programminglanguageName = "Rust";
          programminglanguage8.programminglanguageLocation = "USA";

          Syntax syntax8 = new Syntax();
          syntax8.syntaxName = "Ownership";
          syntax8.syntaxType = "Memory";
          syntax8.syntaxCategory = "Safety";
          syntax8.syntaxDetail = "Ownership rules";
          syntax8.syntaxValue = 80;
          programminglanguage8.syntax = syntax8;

          ProgrammingLanguage programminglanguage9 = new ProgrammingLanguage();
          programminglanguage9.programminglanguageId = 9;
          programminglanguage9.programminglanguageName = "Kotlin";
          programminglanguage9.programminglanguageLocation = "Russia";

          Syntax syntax9 = new Syntax();
          syntax9.syntaxName = "Data Class";
          syntax9.syntaxType = "OOP";
          syntax9.syntaxCategory = "Model";
          syntax9.syntaxDetail = "data class User()";
          syntax9.syntaxValue = 90;
          programminglanguage9.syntax = syntax9;

          ProgrammingLanguage programminglanguage10 = new ProgrammingLanguage();
          programminglanguage10.programminglanguageId = 10;
          programminglanguage10.programminglanguageName = "Swift";
          programminglanguage10.programminglanguageLocation = "USA";

          Syntax syntax10 = new Syntax();
          syntax10.syntaxName = "Optional";
          syntax10.syntaxType = "Safety";
          syntax10.syntaxCategory = "Variable";
          syntax10.syntaxDetail = "var name:String?";
          syntax10.syntaxValue = 100;
          programminglanguage10.syntax = syntax10;

          ProgrammingLanguage programminglanguage11 = new ProgrammingLanguage();
          programminglanguage11.programminglanguageId = 11;
          programminglanguage11.programminglanguageName = "TypeScript";
          programminglanguage11.programminglanguageLocation = "USA";

          Syntax syntax11 = new Syntax();
          syntax11.syntaxName = "Type Annotation";
          syntax11.syntaxType = "Type";
          syntax11.syntaxCategory = "Variable";
          syntax11.syntaxDetail = "let age:number";
          syntax11.syntaxValue = 110;
          programminglanguage11.syntax = syntax11;

          ProgrammingLanguage programminglanguage12 = new ProgrammingLanguage();
          programminglanguage12.programminglanguageId = 12;
          programminglanguage12.programminglanguageName = "PHP";
          programminglanguage12.programminglanguageLocation = "Denmark";

          Syntax syntax12 = new Syntax();
          syntax12.syntaxName = "Variable";
          syntax12.syntaxType = "Basic";
          syntax12.syntaxCategory = "Variable";
          syntax12.syntaxDetail = "$name";
          syntax12.syntaxValue = 120;
          programminglanguage12.syntax = syntax12;

          ProgrammingLanguage programminglanguage13 = new ProgrammingLanguage();
          programminglanguage13.programminglanguageId = 13;
          programminglanguage13.programminglanguageName = "Ruby";
          programminglanguage13.programminglanguageLocation = "Japan";

          Syntax syntax13 = new Syntax();
          syntax13.syntaxName = "Block";
          syntax13.syntaxType = "Function";
          syntax13.syntaxCategory = "Iterator";
          syntax13.syntaxDetail = "do...end";
          syntax13.syntaxValue = 130;
          programminglanguage13.syntax = syntax13;

          ProgrammingLanguage programminglanguage14 = new ProgrammingLanguage();
          programminglanguage14.programminglanguageId = 14;
          programminglanguage14.programminglanguageName = "Dart";
          programminglanguage14.programminglanguageLocation = "USA";

          Syntax syntax14 = new Syntax();
          syntax14.syntaxName = "Future";
          syntax14.syntaxType = "Async";
          syntax14.syntaxCategory = "Concurrency";
          syntax14.syntaxDetail = "Future<String>";
          syntax14.syntaxValue = 140;
          programminglanguage14.syntax = syntax14;

          ProgrammingLanguage programminglanguage15 = new ProgrammingLanguage();
          programminglanguage15.programminglanguageId = 15;
          programminglanguage15.programminglanguageName = "Scala";
          programminglanguage15.programminglanguageLocation = "Switzerland";

          Syntax syntax15 = new Syntax();
          syntax15.syntaxName = "Case Class";
          syntax15.syntaxType = "OOP";
          syntax15.syntaxCategory = "Model";
          syntax15.syntaxDetail = "case class User()";
          syntax15.syntaxValue = 150;
          programminglanguage15.syntax = syntax15;

          ProgrammingLanguage programminglanguage16 = new ProgrammingLanguage();
          programminglanguage16.programminglanguageId = 16;
          programminglanguage16.programminglanguageName = "MATLAB";
          programminglanguage16.programminglanguageLocation = "USA";

          Syntax syntax16 = new Syntax();
          syntax16.syntaxName = "Matrix";
          syntax16.syntaxType = "Math";
          syntax16.syntaxCategory = "Array";
          syntax16.syntaxDetail = "[1 2;3 4]";
          syntax16.syntaxValue = 160;
          programminglanguage16.syntax = syntax16;

          ProgrammingLanguage programminglanguage17 = new ProgrammingLanguage();
          programminglanguage17.programminglanguageId = 17;
          programminglanguage17.programminglanguageName = "R";
          programminglanguage17.programminglanguageLocation = "New Zealand";

          Syntax syntax17 = new Syntax();
          syntax17.syntaxName = "Vector";
          syntax17.syntaxType = "Data";
          syntax17.syntaxCategory = "Statistics";
          syntax17.syntaxDetail = "c(1,2,3)";
          syntax17.syntaxValue = 170;
          programminglanguage17.syntax = syntax17;

          ProgrammingLanguage programminglanguage18 = new ProgrammingLanguage();
          programminglanguage18.programminglanguageId = 18;
          programminglanguage18.programminglanguageName = "Shell";
          programminglanguage18.programminglanguageLocation = "USA";

          Syntax syntax18 = new Syntax();
          syntax18.syntaxName = "Shebang";
          syntax18.syntaxType = "Script";
          syntax18.syntaxCategory = "Execution";
          syntax18.syntaxDetail = "#!/bin/bash";
          syntax18.syntaxValue = 180;
          programminglanguage18.syntax = syntax18;

          ProgrammingLanguage programminglanguage19 = new ProgrammingLanguage();
          programminglanguage19.programminglanguageId = 19;
          programminglanguage19.programminglanguageName = "Haskell";
          programminglanguage19.programminglanguageLocation = "USA";

          Syntax syntax19 = new Syntax();
          syntax19.syntaxName = "Lambda";
          syntax19.syntaxType = "Functional";
          syntax19.syntaxCategory = "Function";
          syntax19.syntaxDetail = "\\x -> x+1";
          syntax19.syntaxValue = 190;
          programminglanguage19.syntax = syntax19;

          ProgrammingLanguage programminglanguage20 = new ProgrammingLanguage();
          programminglanguage20.programminglanguageId = 20;
          programminglanguage20.programminglanguageName = "SQL";
          programminglanguage20.programminglanguageLocation = "USA";

          Syntax syntax20 = new Syntax();
          syntax20.syntaxName = "SELECT";
          syntax20.syntaxType = "Query";
          syntax20.syntaxCategory = "Database";
          syntax20.syntaxDetail = "SELECT * FROM table";
          syntax20.syntaxValue = 200;
          programminglanguage20.syntax = syntax20;

          programminglanguage1.getProgrammingLanguageDetails();
          programminglanguage2.getProgrammingLanguageDetails();
          programminglanguage3.getProgrammingLanguageDetails();
          programminglanguage4.getProgrammingLanguageDetails();
          programminglanguage5.getProgrammingLanguageDetails();
          programminglanguage6.getProgrammingLanguageDetails();
          programminglanguage7.getProgrammingLanguageDetails();
          programminglanguage8.getProgrammingLanguageDetails();
          programminglanguage9.getProgrammingLanguageDetails();
          programminglanguage10.getProgrammingLanguageDetails();
          programminglanguage11.getProgrammingLanguageDetails();
          programminglanguage12.getProgrammingLanguageDetails();
          programminglanguage13.getProgrammingLanguageDetails();
          programminglanguage14.getProgrammingLanguageDetails();
          programminglanguage15.getProgrammingLanguageDetails();
          programminglanguage16.getProgrammingLanguageDetails();
          programminglanguage17.getProgrammingLanguageDetails();
          programminglanguage18.getProgrammingLanguageDetails();
          programminglanguage19.getProgrammingLanguageDetails();
          programminglanguage20.getProgrammingLanguageDetails();
       }
}