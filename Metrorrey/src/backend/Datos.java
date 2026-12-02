package backend;

import java.awt.Color;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static backend.coordenadas.* ;
import static backend.coordenadasReales.* ;

public class Datos {
	

	// Lo que consume la GUI
	public  List<Estacion> estaciones = new ArrayList<>();
	public final Map<String, List<Estacion>> lineas = new LinkedHashMap<>();
	public final Map<String, Color> colores = new LinkedHashMap<>();
	public Linea[] lineasArray;
	
	
	public Collection<Estacion> getEstaciones() { return estaciones; }
	
	public void cargar() {

		// L1
		Estacion talleres = new Estacion("Talleres", new int[] { 1 }, 25.759518295038053, -100.36836470827014);
		Estacion sBernabe = new Estacion("San Bernabé", new int[] { 1 }, 25.7484414325909, -100.36174728726141);
		Estacion uModelo = new Estacion("Unidad Modelo", new int[] { 1 }, 25.741823954670238, -100.3551202285754);
		Estacion aztlan = new Estacion("Aztlán", new int[] { 1 }, 25.732125924183453, -100.34725778144862);
		Estacion penitenciaria = new Estacion("Penitenciaría", new int[] { 1 }, 25.723334715941874,-100.34252358952514);
		Estacion aReyes = new Estacion("Alfonso Reyes", new int[] { 1 }, 25.71548955727435, -100.34253861395159);
		Estacion mitras = new Estacion("Mitras", new int[] { 1 }, 25.705963570477287, -100.34269336568175);
		Estacion sBolivar = new Estacion("Simón Bolívar", new int[] { 1 }, 25.698858596053903, -100.34325118405378);
		Estacion hospital = new Estacion("Hospital", new int[] { 1 }, 25.691956015519203, -100.34408577968733);
		Estacion edison = new Estacion("Edison", new int[] { 1 }, 25.686867476573077, -100.33365419190443);
		Estacion central = new Estacion("Central", new int[] { 1 }, 25.68697190691261, -100.32433540071061);
		Estacion cuauhtemoc = new Estacion("Cuauhtémoc", new int[] { 1, 2 }, 25.686100802497105, -100.31690995889781); 																											
		Estacion dGolfo = new Estacion("Del Golfo", new int[] { 1 }, 25.68506347477567, -100.30650969310969);
		Estacion fGomez = new Estacion("Félix U. Gómez", new int[] { 1, 3 }, 25.683979035428287, -100.29685395219718);																											
		Estacion pFundidora = new Estacion("Parque Fundidora", new int[] { 1 }, 25.683767959030963,-100.28814467329693);
		Estacion yGriega = new Estacion("Y Griega", new int[] { 1 }, 25.683476780774328, -100.27941078746329);
		Estacion eCavazos = new Estacion("Eloy Cavazos", new int[] { 1 }, 25.680052550847197, -100.26426178392147);
		Estacion lDT = new Estacion("Lerdo de Tejeda", new int[] { 1 }, 25.679849971721968, -100.2522198409276);
		Estacion exposicion = new Estacion("Exposición", new int[] { 1 }, 25.679536386451773, -100.2453719982521);

		//L2
		Estacion sendero = new Estacion("Sendero", new int[] { 2 }, 25.76859855348522, -100.29293305128328);
		Estacion santiagoTapia = new Estacion("Santiago Tapia", new int[] { 2 }, 25.759433590291916,-100.29564260859165);
		Estacion sNicolas = new Estacion("San Nicolas", new int[] { 2 }, 25.752719490788586, -100.29803678928157);
		Estacion anahuac = new Estacion("Anáhuac", new int[] { 2 }, 25.73994789401646, -100.302570965012);
		Estacion universidad = new Estacion("Universidad", new int[] { 2 }, 25.72448589069541, -100.30818141543523);
		Estacion nHeroes = new Estacion("Niños Héroes", new int[] { 2 }, 25.71710344143697, -100.31085043280582);
		Estacion regina = new Estacion("Regina", new int[] { 2 }, 25.707867436674807, -100.31412683716479);
		Estacion gAnaya = new Estacion("Gral. Anaya", new int[] { 2 }, 25.69681350407827, -100.31701196304881);
		Estacion alameda = new Estacion("Alameda", new int[] { 2 }, 25.677021495454046, -100.31832037334797);
		Estacion fundadores = new Estacion("Fundadores", new int[] { 2 }, 25.672276706197586, -100.31878461884001);
		Estacion pMier = new Estacion("Padre Mier", new int[] { 2 }, 25.66858692658157, -100.31543893792973);

		// L3
		Estacion santaLucia = new Estacion("Santa Lucía", new int[] { 3 }, 25.670589621738465, -100.29879281119341);
		Estacion colObrera = new Estacion("Col. Obrera", new int[] { 3 }, 25.67837541626791, -100.29765938992944);
		Estacion metalur = new Estacion("Metalúrgicos", new int[] { 3 }, 25.689998614940652, -100.29611926823951);
		Estacion cModerna = new Estacion("Col. Moderna", new int[] { 3 }, 25.70025578070719, -100.29290515855028);
		Estacion rCortines = new Estacion("Ruíz Cortines", new int[] { 3 }, 25.703252500001096, -100.28867535951703);
		Estacion lAngeles = new Estacion("Los Ángeles", new int[] { 3 }, 25.70717315350499, -100.28317349763623);
		Estacion hMetrop = new Estacion("Hospital Metropolitano", new int[] { 3 }, 25.713980015050808,-100.27328391839818);

		// L2-L3
		Estacion gralZarag = new Estacion("Gral. I. Zaragoza", new int[] { 2, 3 }, 25.667760296444214,-100.31026306526987); 
		
		Linea l1 = new Linea(1, "Línea 1", new Color(0xF5A623));
		Linea l2 = new Linea(2, "Línea 2", new Color(0x3FA635));
		Linea l3 = new Linea(3, "Línea 3", new Color(0xE53935));

		l1.añadirEstacion(talleres);l1.añadirEstacion(sBernabe);l1.añadirEstacion(uModelo);l1.añadirEstacion(aztlan);
		l1.añadirEstacion(penitenciaria);l1.añadirEstacion(aReyes);l1.añadirEstacion(mitras);l1.añadirEstacion(sBolivar);
		l1.añadirEstacion(hospital);l1.añadirEstacion(edison);l1.añadirEstacion(central);l1.añadirEstacion(cuauhtemoc);
		l1.añadirEstacion(dGolfo);l1.añadirEstacion(fGomez);l1.añadirEstacion(pFundidora);l1.añadirEstacion(yGriega);
		l1.añadirEstacion(eCavazos);l1.añadirEstacion(lDT);l1.añadirEstacion(exposicion);
		
		l2.añadirEstacion(sendero);l2.añadirEstacion(santiagoTapia);l2.añadirEstacion(sNicolas);l2.añadirEstacion(anahuac);
		l2.añadirEstacion(universidad);l2.añadirEstacion(nHeroes);l2.añadirEstacion(regina);l2.añadirEstacion(gAnaya);
		l2.añadirEstacion(cuauhtemoc);l2.añadirEstacion(alameda);l2.añadirEstacion(fundadores);l2.añadirEstacion(pMier);
		l2.añadirEstacion(gralZarag);

		l3.añadirEstacion(hMetrop);l3.añadirEstacion(lAngeles);l3.añadirEstacion(rCortines);l3.añadirEstacion(cModerna);
		l3.añadirEstacion(metalur);l3.añadirEstacion(fGomez);l3.añadirEstacion(colObrera);l3.añadirEstacion(santaLucia);
		l3.añadirEstacion(gralZarag);
		
		// TL1
		Tramo tallBer = new Tramo(new Par<>(1, 1),  talleres,      sBernabe,      1500);
		Tramo berMod  = new Tramo(new Par<>(1, 2),  sBernabe,      uModelo,        750);
		Tramo modAzt  = new Tramo(new Par<>(1, 3),  uModelo,       aztlan,         900);
		Tramo aztPen  = new Tramo(new Par<>(1, 4),  aztlan,        penitenciaria, 1100);
		Tramo penRey  = new Tramo(new Par<>(1, 5),  penitenciaria, aReyes,         800);
		Tramo reyMit  = new Tramo(new Par<>(1, 6),  aReyes,        mitras,        1100);
		Tramo mitBol  = new Tramo(new Par<>(1, 7),  mitras,        sBolivar,       791);
		Tramo bolHos  = new Tramo(new Par<>(1, 8),  sBolivar,      hospital,       762);
		Tramo hosEdi  = new Tramo(new Par<>(1, 9),  hospital,      edison,        1390);
		Tramo ediCent = new Tramo(new Par<>(1, 10), edison,        central,        942);
		Tramo centCua = new Tramo(new Par<>(1, 11), central,       cuauhtemoc,     800);
		Tramo cuaGol  = new Tramo(new Par<>(1, 12), cuauhtemoc,    dGolfo,         900);
		Tramo golGom  = new Tramo(new Par<>(1, 13), dGolfo,        fGomez,         900);
		Tramo gomFun  = new Tramo(new Par<>(1, 14), fGomez,        pFundidora,     900);
		Tramo funY    = new Tramo(new Par<>(1, 15), pFundidora,    yGriega,        850);
		Tramo yCav    = new Tramo(new Par<>(1, 16), yGriega,       eCavazos,      1600);
		Tramo cavLDT  = new Tramo(new Par<>(1, 17), eCavazos,      lDT,           1300);
		Tramo ldtExpo = new Tramo(new Par<>(1, 18), lDT,           exposicion,     580);

		//TL2
		Tramo senTap  = new Tramo(new Par<>(2, 1),  sendero,       santiagoTapia, 1099);
		Tramo tapNic  = new Tramo(new Par<>(2, 2),  santiagoTapia, sNicolas,       850);
		Tramo nicAna  = new Tramo(new Par<>(2, 3),  sNicolas,      anahuac,       1400);
		Tramo anaUni  = new Tramo(new Par<>(2, 4),  anahuac,       universidad,   1850);
		Tramo uniHer  = new Tramo(new Par<>(2, 5),  universidad,   nHeroes,        500);
		Tramo herReg  = new Tramo(new Par<>(2, 6),  nHeroes,       regina,        1000);
		Tramo regAnay = new Tramo(new Par<>(2, 7),  regina,        gAnaya,        1300);
		Tramo anayCua = new Tramo(new Par<>(2, 8),  gAnaya,        cuauhtemoc,    1200);
		Tramo cuaAlam = new Tramo(new Par<>(2, 9),  cuauhtemoc,    alameda,        650);
		Tramo alaFun  = new Tramo(new Par<>(2, 10), alameda,       fundadores,     460);
		Tramo funMie  = new Tramo(new Par<>(2, 11), fundadores,    pMier,          570);
		Tramo mieZar  = new Tramo(new Par<>(2, 12), pMier,         gralZarag,      570);
		
		//TL3
		Tramo metAng  = new Tramo(new Par<>(3, 1),  hMetrop,       lAngeles,      3300);
		Tramo angCor  = new Tramo(new Par<>(3, 2),  lAngeles,      rCortines,      760);
		Tramo corMod  = new Tramo(new Par<>(3, 3),  rCortines,     cModerna,       608);
		Tramo modMet  = new Tramo(new Par<>(3, 4),  cModerna,      metalur,       1300);
		Tramo metGom  = new Tramo(new Par<>(3, 5),  metalur,       fGomez,         800);
		Tramo gomCol  = new Tramo(new Par<>(3, 6),  fGomez,        colObrera,      352);
		Tramo colSan  = new Tramo(new Par<>(3, 7),  colObrera,     santaLucia,     710);
		Tramo sanGra  = new Tramo(new Par<>(3, 8),  santaLucia,    gralZarag,     1200);
		
		l1.añadirTramo(tallBer);l1.añadirTramo(berMod);l1.añadirTramo(modAzt);l1.añadirTramo(aztPen);
		l1.añadirTramo(penRey);l1.añadirTramo(reyMit);l1.añadirTramo(mitBol);l1.añadirTramo(bolHos);
		l1.añadirTramo(hosEdi);l1.añadirTramo(ediCent);l1.añadirTramo(centCua);l1.añadirTramo(cuaGol);
		l1.añadirTramo(golGom);l1.añadirTramo(gomFun);l1.añadirTramo(funY);l1.añadirTramo(yCav);
		l1.añadirTramo(cavLDT);l1.añadirTramo(ldtExpo);
		
		l2.añadirTramo(senTap);l2.añadirTramo(tapNic);l2.añadirTramo(nicAna);l2.añadirTramo(anaUni);l2.añadirTramo(uniHer);
		l2.añadirTramo(herReg);l2.añadirTramo(regAnay);l2.añadirTramo(anayCua);l2.añadirTramo(cuaAlam);
		l2.añadirTramo(alaFun);l2.añadirTramo(funMie);l2.añadirTramo(mieZar);
		
		l3.añadirTramo(metAng);l3.añadirTramo(angCor);l3.añadirTramo(corMod);l3.añadirTramo(modMet);
		l3.añadirTramo(metGom);l3.añadirTramo(gomCol);l3.añadirTramo(colSan);l3.añadirTramo(sanGra);

		List<Estacion>L1=l1.getEstaciones();
		List<Estacion>L2=l2.getEstaciones();
		List<Estacion>L3=l3.getEstaciones();

		estaciones = new ArrayList<>();
		for (Estacion e : L1) estaciones.add(e);
		for (Estacion e : L2) if (!estaciones.contains(e)) estaciones.add(e);
		for (Estacion e : L3) if (!estaciones.contains(e)) estaciones.add(e);
		

		
		lineas.put("Línea1", L1);lineas.put("Línea2", L2);lineas.put("Línea3", L3);
		colores.put("Línea1",new Color(0xF5A623));
		colores.put("Línea2",new Color(0x3FA635));
		colores.put("Línea3",new Color(0xE53935));

		this.lineasArray = new Linea[] {l1, l2, l3};
	}
	
}

	
