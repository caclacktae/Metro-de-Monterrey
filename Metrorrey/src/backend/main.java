package backend;

import java.util.ArrayList;

//Creo todas las estaciones y las líneas. -Pablo
public class main {
	public static void main(String[] args) {
		estacion talleres = new estacion("Talleres", true, false);
		estacion sBernabe = new estacion("San Bernabé", false, false);
		estacion uModelo = new estacion("Unidad Modelo", false, false);
		estacion aztalan = new estacion("Aztalán", false, false);
		estacion penitenciaria = new estacion("Penitenciaría", false, false);
		estacion aReyes = new estacion("Alfonso Reyes", false, false);
		estacion mitras = new estacion("Mitras", false, false);
		estacion sBolivar = new estacion("Simón Bolívar", false, false);
		estacion hospital = new estacion("Hospital", false, false);
		estacion edison = new estacion("Edison", false, false);
		estacion central = new estacion("Central", false, false);
		estacion cuauhtemoc = new estacion("Cuauhtémoc", false, true);
		estacion dGolfo = new estacion("Del Golfo", false, false);
		estacion fGomez = new estacion("Félix U.Gómez", false, true);
		estacion pFundidora = new estacion("Parque Fundidora", false, false);
		estacion y = new estacion("Y Griega", false, false);
		estacion eCavazos = new estacion("Eloy Cavazos", false, false);
		estacion lDT = new estacion("Lerdo De Tejeda", false, false);
		estacion exposicion = new estacion("Exposición", true, false);

		ArrayList<estacion> L1 = new ArrayList<>();
		L1.add(talleres);
		L1.add(sBernabe);
		L1.add(uModelo);
		L1.add(aztalan);
		L1.add(penitenciaria);
		L1.add(aReyes);
		L1.add(mitras);
		L1.add(sBolivar);
		L1.add(hospital);
		L1.add(edison);
		L1.add(central);
		L1.add(cuauhtemoc);
		L1.add(dGolfo);
		L1.add(fGomez);
		L1.add(pFundidora);
		L1.add(y);
		L1.add(eCavazos);
		L1.add(lDT);
		L1.add(exposicion);

		estacion hMetrop = new estacion("Hospital Metropolitano", true, false);
		estacion lAngeles = new estacion("Los Ángeles", false, false);
		estacion cModerna = new estacion("Col. Moderna", false, false);
		estacion metalur = new estacion("Metalúrgicos", false, false);
		estacion colObrera = new estacion("Col. Obrera", false, false);
		estacion santaLucia = new estacion("Santa Lucía", false, false);
		estacion gralZarag = new estacion("Gral. I. Zaragoza", true, true);

		ArrayList<estacion> L3 = new ArrayList<>();
		L3.add(hMetrop);
		L3.add(lAngeles);
		L3.add(cModerna);
		L3.add(metalur);
		L3.add(fGomez);
		L3.add(colObrera);
		L3.add(santaLucia);
		L3.add(gralZarag);

		estacion sendero = new estacion("Sendero", true, false);
		estacion demonio = new estacion("Santiago Tapia", false, false);
		estacion sNicolas = new estacion("San Nicolas", false, false);
		estacion anahuac = new estacion("Anáhuac", false, false);
		estacion universidad = new estacion("Universidad", false, false);
		estacion nHeroes = new estacion("Niños Héroes", false, false);
		estacion regina = new estacion("Regina", false, false);
		estacion gAnaya = new estacion("Gral. Anaya", false, false);
		estacion alameda = new estacion("Alameda", false, false);
		estacion fundadores = new estacion("Fundadores", false, false);
		estacion pMier = new estacion("Padre Mier", false, false);

		ArrayList<estacion> L2 = new ArrayList<>();
		L2.add(sendero);
		L2.add(demonio);
		L2.add(sNicolas);
		L2.add(anahuac);
		L2.add(universidad);
		L2.add(nHeroes);
		L2.add(regina);
		L2.add(gAnaya);
		L2.add(cuauhtemoc);
		L2.add(alameda);
		L2.add(fundadores);
		L2.add(pMier);
		L2.add(gralZarag);

		// NOTE: No habías creado las líneas como objeto. -J.Vinuesa
		linea linea1 = new linea("Linea 1", L1);
		linea linea2 = new linea("Linea 2", L2);
		linea linea3 = new linea("Linea 3", L3);
	}
}
