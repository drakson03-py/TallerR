package taller;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;



public class TallerPOO{
	
			
	
		       public static void main(String[] args) throws IOException  {
				
				
				
				try {
					
					
				//SOLO PARA SABER LA CANTIDAD DE EXPERIMENTOS----------------------------------------------------------
				File experimentos = new File("textos/experimentos.txt");
				Scanner lector = new Scanner(experimentos);	
				int cantExp = 0;
				while (lector.hasNextLine()) {
					lector.nextLine();
					cantExp++;
				} 
				
				//------------------------------------------------------------------------------------------------------
				lector.close();
				
				File predicciones = new File("textos/predicciones.txt");
				Scanner lector2 = new Scanner(predicciones);
				
				int matriz[][] = new int[cantExp][4];
				int contador = -1;
				
				// Creacion de la matriz
				while (lector2.hasNextLine()) {
					String linea = lector2.nextLine();		
					String parte[] = linea.split(";");
					String parte2[] = parte[0].split("");
					contador = Integer.valueOf(parte2[3])-1;
					
					if (parte[1].equals("1") && parte[2].equals("1")) {
						matriz[contador][0]++;}
					else if (parte[1].equals("0") && parte[2].equals("1")) {
						matriz[contador][1]++;
					}
					else if (parte[1].equals("0") && parte[2].equals("0")) {
						matriz[contador][2]++;
					}
					else if (parte[1].equals("1") && parte[2].equals("0"))
						matriz[contador][3]++;
				}
					
				lector2.close();	
				
			Scanner sc = new Scanner(System.in);
			String eleccion;
			
			do {
			System.out.println("1. Menu Usuario\n2. Menu Administrador");
			eleccion = sc.nextLine();
			
			}while (!eleccion.equals("1") && !eleccion.equals("2"));
			
			switch(eleccion) {
			
			case("1"):{
				System.out.println("1. Ver lista de experimentos\n2. Mostrar matriz de confucion de un experimento\n3. Ver metricas del experimento\n4. Ver promedio de acurracy de todos los modelos");
				String eleccion2 = sc.nextLine();
				
				switch(eleccion2){
				case("1"):{
					 experimentos = new File("textos/experimentos.txt");
					 lector = new Scanner(experimentos);		 
					while (lector.hasNextLine()) {
						String linea = lector.nextLine();
						String parte[] = linea.split(";");
						System.out.println("ID: "+ parte[0]);
					} 
					
					lector.close();
					break;
				}
				case("2"):{
					
					System.out.println("La matriz de cual experimento quiere ver?: 1 - "+cantExp);
					int eleccion3 = sc.nextInt();
					int TP = 0;int FP = 0;int TN = 0;int FN = 0;
					
						TP = matriz[eleccion3-1][0];
						FP = matriz[eleccion3-1][1];
						TN = matriz[eleccion3-1][2];
						FN = matriz[eleccion3-1][3];
							
						System.out.println("TP: "+TP);
						System.out.println("TP: "+FP);
						System.out.println("TN: "+TN);
						System.out.println("FN: "+FN);
						
							break;
						}
				
						
						
						
				
				case("3"):{
					 System.out.println("Las metricas de cual experimento quiere ver?: 1 - "+cantExp);
					    int eleccion4 = sc.nextInt();
					    int TP; int FP; int TN; int FN;
					    
					    TP = matriz[eleccion4-1][0];
					    FP = matriz[eleccion4-1][1];
					    TN = matriz[eleccion4-1][2];
					    FN = matriz[eleccion4-1][3];
					    
					    
					    double total = TP + FP + TN + FN;
					    double acurracy = (TP + TN) / total;
					    double precision = (double) TP / (TP + FP);
					    double recall = (double) TP / (TP + FN);
					    double f1 = 2 * (precision * recall) / (precision + recall);
					    
					    System.out.println("Acurracy = " + acurracy);
					    System.out.println("Precision = " + precision);
					    System.out.println("Recall = " + recall);
					    System.out.println("F1-Score = " + f1);
					    break;
					
				}
				
				case("4"):{
					double TP=0; double FP=0; double TN=0; double FN=0;double suma=0;
					
					for (int i=0 ; i<cantExp;i++) {
						
						
						     TP = matriz[i][0];
						     FP = matriz[i][1];
						     TN = matriz[i][2];
						     FN = matriz[i][3];
						     double total = TP + FP + TN + FN;
							 double acurracy = (TP + TN) / total;
							  suma += acurracy;
						   
					}
					
					double promedioacurracy = suma/cantExp;
					System.out.println("El promedio de acurracy es: "+promedioacurracy);
					
				}
				
				break;
				}
				break;
			}
			
			case("2"):{
				
				System.out.println("1. Ver Matriz completa de metricas\n2. Identificar el experimento con mejor F1-Score\n3. Promedio global de las métricas\n4. Comparar 2 experimentos\n5. Comparar CSV con matriz de confucion generada");
				String eleccion5 = sc.nextLine();
				
				
				switch(eleccion5) {
				
				
				case("1"):{
					
					int TP=0; int FP=0; int TN=0; int FN=0;int contador3 = 0;
					   
					 
				 	for (int z=0;z<cantExp;z++) {
				 	contador3++;
				 	
				 	System.out.println("Exp"+contador3);
				 	System.out.println(" ");
				 	
				    TP = matriz[z][0];
				    FP = matriz[z][1];
				    TN = matriz[z][2];
				    FN = matriz[z][3];
				    
				    double total = TP + FP + TN + FN;
				    double acurracy = (TP + TN) / total;
				    double precision = (double) TP / (TP + FP);
				    double recall = (double) TP / (TP + FN);
				    double f1 = 2 * (precision * recall) / (precision + recall);
				    
				    System.out.println("Acurracy = " + acurracy);
				    System.out.println("Precision = " + precision);
				    System.out.println("Recall = " + recall);
				    System.out.println("F1-Score = " + f1);
				    System.out.println(" ");
				 	}	
				 	break;
				}
				
				case("2"):{
					
					double TP=0; double FP=0; double FN=0;double mejor=0;int contador9=0;
					
					for (int i=0 ; i<cantExp;i++) {
						
						
						     TP = matriz[i][0];
						     FP = matriz[i][1];

						     FN = matriz[i][3];
						     
						     double precision = (double) TP / (TP + FP);
					         double recall = (double) TP / (TP + FN);
					   	     double f1 = 2 * (precision * recall) / (precision + recall);
					   	     
						     if (mejor < f1) {
						    	 mejor = f1;
						    	 contador9 = i+1;
						    
						     }
						
					}	
					System.out.println("El Mejor f1-Score lo obtubo el Experimento: "+contador9+ ", Con un f1-score de: "+mejor);	
				}
				case("3"):{
					
					double TP=0; double FP=0; double TN=0; double FN=0;double promAcurracy = 0;double promPrecision = 0;double promRecall = 0;double promF1 = 0;
					   
					 
				 	for (int z=0;z<cantExp;z++) {
				 	
				    TP = matriz[z][0];
				    FP = matriz[z][1];
				    TN = matriz[z][2];
				    FN = matriz[z][3];
				    
				    double total = TP + FP + TN + FN;
				    double acurracy = (TP + TN) / total;
				    double precision = (double) TP / (TP + FP);
				    double recall = (double) TP / (TP + FN);
				    double f1 = 2 * (precision * recall) / (precision + recall);
					
				    promAcurracy += acurracy ; promPrecision += precision;
				    promRecall += recall ; promF1 += f1;
			
				 	}
				 	promAcurracy = promAcurracy/cantExp;
				 	promPrecision = promPrecision/cantExp;
				 	promRecall =  promRecall/cantExp;
				 	promF1 = promF1/cantExp;
				 	
				 	System.out.println("El promedio de las metrias de los experimentos es:");
				 	System.out.println("Promedio Acurracy: "+promAcurracy);
				 	System.out.println("Promedio Precision: "+promPrecision);
				 	System.out.println("Promedio Recall: "+promRecall);
				 	System.out.println("Promedio F1-Score: "+promF1);
				 	

				 	
				 	}
					
				
					
					
				break;
				
				case("4"):{
					
					
					
					
					
					
				}
				
				break;
				}
				}
				
			}
			
			
			
	sc.close()		;
	
			}catch(Exception e) {
				System.out.println("Ah ocurrido un error");
				
			}

			}	
			
			public static String metric(int exp) throws IOException{
				
				//SOLO PARA SABER LA CANTIDAD DE EXPERIMENTOS----------------------------------------------------------
				File experimentos = new File("textos/experimentos.txt");
				Scanner lector = new Scanner(experimentos);	
				int cantExp = 0;
				while (lector.hasNextLine()) {
					lector.nextLine();
					cantExp++;
				} 
				
				//------------------------------------------------------------------------------------------------------
				lector.close();
				
				int TP=0; int FP=0; int TN=0; int FN=0;
				
				File predicciones = new File("textos/predicciones.txt");
				Scanner lector2 = new Scanner(predicciones);
				
				int matriz[][] = new int[cantExp][4];
				int contador = -1;
				
				// Creacion de la matriz
				while (lector2.hasNextLine()) {
					String linea = lector2.nextLine();		
					String parte[] = linea.split(";");
					String parte2[] = parte[0].split("");
					contador = Integer.valueOf(parte2[3])-1;
					
					if (parte[1].equals("1") && parte[2].equals("1")) {
						matriz[contador][0]++;}
					else if (parte[1].equals("0") && parte[2].equals("1")) {
						matriz[contador][1]++;
					}
					else if (parte[1].equals("0") && parte[2].equals("0")) {
						matriz[contador][2]++;
					}
					else if (parte[1].equals("1") && parte[2].equals("0"))
						matriz[contador][3]++;
				}
					
				lector2.close();	
				    	
			    TP = matriz[exp][0];
			    FP = matriz[exp][1];
			    TN = matriz[exp][2];
			    FN = matriz[exp][3];
			    
			    double total = TP + FP + TN + FN;
			    double acurracy = (TP + TN) / total;
			    double precision = (double) TP / (TP + FP);
			    double recall = (double) TP / (TP + FN);
			    double f1 = 2 * (precision * recall) / (precision + recall);
			    
			    
			    System.out.println("Acurracy = " + acurracy);
			    System.out.println("Precision = " + precision);
			    System.out.println("Recall = " + recall);
			    System.out.println("F1-Score = " + f1);
			    System.out.println(" ");
			 	
			    
			 	return null;
				
				
			}
	}


