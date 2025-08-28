//package Connectingtwoprgrams;
//
//import java.rmi.NotBoundException;
//import java.rmi.RemoteException;
//import java.rmi.registry.LocateRegistry;
//import java.rmi.registry.Registry;
//
//public class ClientSide{
//public static void main(String[] args) throws RemoteException, NotBoundException {
//	try {
//	Registry r=LocateRegistry.getRegistry("localhost",6756);
//	Squre s=(Squre) r.lookup("squre");
//	double squre=s.getSqure(10);
//	System.out.println(squre);
//}
//	catch (Exception e) {
//		// TODO: handle exception
//	}
//}
//}