
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//5.1
		String methode1 = "string1 " + "string2";
		String methode2 = "string3 ".concat("string 4");
		
		//5.2
		String str51 = "il fait beau aujourd'hui";
		
		if (str51.toLowerCase().contains("Beau".toLowerCase())){
			System.out.println("Trouvé");
		}
		//5.3
		String str52 = new String(str51).replace("Beau".toLowerCase(), "chaud");
		
		//5.4
		String str54 = "Elu par cette crapule";
		String str54pali = new StringBuilder(str54.toLowerCase()).reverse().toString().replace(" ", "");
		if(str54.toLowerCase().replace(" ","").equals(str54pali)){
			System.out.println("Est un palindrome");
		}else {
			System.out.println("n'est pas un palindrome");
		}
	}

}
