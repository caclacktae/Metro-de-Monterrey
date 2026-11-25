package backend;

import java.util.ArrayList;

//He metido los tramos entre estaciones, algunas distancias no son exactas, pero he hecho lo que he podido midiendo las vías
//con google earth (la ia no me daba datos demasiados confiables y no había datos exactos de algunas estaciones) pero mas o menos. -Collado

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

		tramos tallBer=new tramos(talleres,sBernabe,1500);
		tramos berMod=new tramos(sBernabe,uModelo,750);
		tramos modAzt=new tramos(uModelo,aztlan,900);
		tramos aztPen=new tramos(aztlan,penitenciaria,1100);
		tramos penRey=new tramos(penitenciaria,aReyes,800);
		tramos reyMit=new tramos(aReyes,mitras,1100);
		tramos mitBol=new tramos(mitras,sBolivar,791);
		tramos bolHos=new tramos(sBolivar,hospital,762);
		tramos hosEdi=new tramos(hospital,edison,1390);
		tramos ediCent=new tramos(edison,central,942);
		tramos centCua=new tramos(central,cuauhtemoc,800);
		tramos cuaGol=new tramos(cuauhtemoc,dGolfo,900);
		tramos golGom=new tramos(dGolfo,fGomez,900);
		tramos gomFun=new tramos(fGomez,pFundidora,900);
		tramos funY=new tramos(pFundidora,y,850);
		tramos yCav=new tramos(y,eCavazos,1600);
		tramos cavLDT=new tramos(eCavazos,lDT,1300);
		tramos ldtExpo=new tramos(lDT,exposicion,580);
		
		ArrayList<tramos> tL1=new ArrayList<>();
		tL1.add(tallBer);tL1.add(berMod);tL1.add(modAzt);tL1.add(aztPen);tL1.add(penRey);tL1.add(reyMit);tL1.add(mitBol);
		tL1.add(bolHos);tL1.add(hosEdi);tL1.add(ediCent);tL1.add(centCua);tL1.add(cuaGol);tL1.add(golGom);tL1.add(gomFun);
		tL1.add(funY);tL1.add(yCav);tL1.add(cavLDT);tL1.add(ldtExpo);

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

		tramos metAng=new tramos(hMetrop,lAngeles,3300);
		tramos angCor=new tramos(lAngeles,rCortines,760);
		tramos corMod=new tramos(rCortines,cModerna,608);
		tramos modMet=new tramos(cModerna,metalur,1300);
		tramos metGom=new tramos(metalur,fGomez,800);
		tramos gomCol=new tramos(fGomez,colObrera,352);
		tramos colSan=new tramos(colObrera,santaLucia,710);
		tramos sanGra=new tramos(santaLucia,gralZarag,1200);
		
		ArrayList<tramos> tL3= new ArrayList<>();
		tL3.add(metAng);tL3.add(angCor);tL3.add(corMod);tL3.add(modMet);tL3.add(metGom);tL3.add(gomCol);tL3.add(colSan);
		tL3.add(sanGra);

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

		tramos senDem=new tramos(sendero,demonio,1099);
		tramos demNic=new tramos(demonio,sNicolas,850);
		tramos nicAna=new tramos(sNicolas,anahuac,1400);
		tramos anaUni=new tramos(anahuac,universidad,1850);
		tramos uniHer=new tramos(universidad,nHeroes,500);
		tramos herReg=new tramos(nHeroes,regina,1000);
		tramos regAnay=new tramos(regina,gAnaya,1300);
		tramos anayCua=new tramos(gAnaya,cuauhtemoc,1200);
		tramos cuaAlam=new tramos(cuauhtemoc,alameda,650);
		tramos alaFun=new tramos(alameda,fundadores,460);
		tramos funMie=new tramos(fundadores,pMier,570);
		tramos mieZar=new tramos(pMier,gralZarag,570);
		
		ArrayList<tramos> tL2= new ArrayList<>();
		tL2.add(senDem);tL2.add(demNic);tL2.add(nicAna);tL2.add(anaUni);tL2.add(uniHer);
		tL2.add(herReg);tL2.add(regAnay);tL2.add(anayCua);tL2.add(cuaAlam);tL2.add(alaFun);tL2.add(funMie);tL2.add(mieZar);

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
		linea linea1 = new linea("Linea 1", L1, tL1);
		linea linea2 = new linea("Linea 2", L2, tL2);
		linea linea3 = new linea("Linea 3", L3, tL3);
	}
}
