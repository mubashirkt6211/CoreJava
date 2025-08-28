//package Connectingtwoprgrams;
//
//import java.rmi.AlreadyBoundException;
//import java.rmi.RemoteException;
//import java.rmi.registry.LocateRegistry;
//import java.rmi.registry.Registry;
//import java.rmi.server.UnicastRemoteObject;
//
//public class Serverside extends UnicastRemoteObject implements Squre{
//
//	protected Serverside() throws RemoteException {
//		super();
//		// TODO Auto-generated constructor stub
//	}
//
//	@Override
//	public double getSqure(double input) {
//		// TODO Auto-generated method stub
//		return input*input;
//	}
//public static void main(String[] args) {
//	try {
//		Registry registry=LocateRegistry.createRegistry(6756);
//		registry.bind("squre", new Serverside());
//		System.out.println("THE APLLICATION IS READY");
//	} catch (RemoteException | AlreadyBoundException e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//	}
//}
//}
