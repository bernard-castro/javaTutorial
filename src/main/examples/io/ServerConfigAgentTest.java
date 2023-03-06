package io;

import java.io.File;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

//import com.kintana.core.db.DBConstants;
//import com.kintana.core.server.ServerConfigAgent;
//import com.mercury.itg.core.settings.*;

public class ServerConfigAgentTest {

//	public static void main(String[] args) throws IOException {
//		//testReadWrite();
//		//testServerName();
//		//testAdd();
//		//testUpdate();
//		testDelete();
//	}
//
//	public static void testReadWrite() throws IOException {
//    	String serverConfigPath = "N:\\Kintana\\KntaDev\\SourceCode\\java\\target\\jboss\\server.conf";
//    	String localServerConfigPath = "N:\\Kintana\\KntaDev\\SourceCode\\java\\deploy\\product\\local-server.conf";
//    	String preferredPath = null;
//        File devFile = new File(localServerConfigPath);
//        if (devFile.exists()) {
//        	preferredPath = localServerConfigPath;
//        } else {
//        	preferredPath = serverConfigPath;
//        }
//        ServerConfigAgent sca = new ServerConfigAgent();
//        sca.storeServerConfigFileInMemory(preferredPath);
//        List<Object> serverConfList = sca.getServerConfigList();
//        for (Object o : serverConfList) {
//            if (o instanceof String) {
//                System.out.println(o.toString());
//            } else if (o instanceof AppConfigParam) {
//                AppConfigParam acp = (AppConfigParam) o;
//                System.out.println(acp.getId().getKey() + "=" + acp.getValue());
//            }
//        }
//        serverConfList.add(10, "##this a sample insert");
//        serverConfList.add("#last record");
//        serverConfList.remove(10);
//        sca.writeServerConfigFile("N:\\Temp\\server.conf");
//	}
//
//	public static void testServerName() throws IOException {
//    	String serverConfigPath = "N:\\Kintana\\KntaDev\\SourceCode\\java\\target\\jboss\\server.conf";
//    	String localServerConfigPath = "N:\\Kintana\\KntaDev\\SourceCode\\java\\deploy\\product\\local-server.conf";
//    	String preferredPath = null;
//        File devFile = new File(localServerConfigPath);
//        if (devFile.exists()) {
//        	preferredPath = localServerConfigPath;
//        } else {
//        	preferredPath = serverConfigPath;
//        }
//        ServerConfigAgent sca = new ServerConfigAgent();
//        sca.storeServerConfigFileInMemory(preferredPath);
//        List<Object> list = sca.getServerConfigList();
//        for ( Object o : list ) {
//        	if (o instanceof String) {
//        		System.out.println(o.toString());
//        	} else if (o instanceof AppConfigParam) {
//        		AppConfigParam acp = (AppConfigParam) o;
//        		System.out.println(acp.getId().getServerName() + " " + acp.getId().getKey() + "=" + acp.getValue());
//        	}
//        }
//	}
//
//	public static void testAdd() throws IOException {
//		List<AppConfigParam> serverConfigBeans = new ArrayList<AppConfigParam>();
//
//		AppConfigParam acp1 = new AppConfigParam();
//		AppConfigParamKey acpk1 = new AppConfigParamKey();
//		acpk1.setKey("com.kintana.core.server.PROGRAMMER_NAME");
//		acpk1.setServerName("kintana");
//		acp1.setId(acpk1);
//		acp1.setValue("NARD_kintana");
//		acp1.setAtNode(DBConstants.NO);
//		serverConfigBeans.add(acp1);
//
//		AppConfigParam acp2 = new AppConfigParam();
//		AppConfigParamKey acpk2 = new AppConfigParamKey();
//		acpk2.setKey("com.kintana.core.server.PROGRAMMER_NAME");
//		acpk2.setServerName("PPM710_2");
//		acp2.setId(acpk2);
//		acp2.setValue("NARD_PPM710_2");
//		acp2.setAtNode(DBConstants.YES);
//		serverConfigBeans.add(acp2);
//
//		AppConfigParam acp3 = new AppConfigParam();
//		AppConfigParamKey acpk3 = new AppConfigParamKey();
//		acpk3.setKey("com.kintana.core.server.PROGRAMMER_NAME");
//		acpk3.setServerName("PPM800");
//		acp3.setId(acpk3);
//		acp3.setValue("NARD_PPM800");
//		acp3.setAtNode(DBConstants.YES);
//		serverConfigBeans.add(acp3);
//
//    	String serverConfigPath = "N:\\Kintana\\KntaDev\\SourceCode\\java\\target\\jboss\\server.conf";
//    	String localServerConfigPath = "N:\\Kintana\\KntaDev\\SourceCode\\java\\target\\jboss\\local-server.conf";
//    	String preferredPath = null;
//        File devFile = new File(localServerConfigPath);
//        if (devFile.exists()) {
//        	preferredPath = localServerConfigPath;
//        } else {
//        	preferredPath = serverConfigPath;
//        }
//        ServerConfigAgent sca = new ServerConfigAgent();
//        sca.storeServerConfigFileInMemory(preferredPath);
//        sca.addServerConfig(serverConfigBeans);
//        sca.writeServerConfigFile("N:\\Temp\\server.conf");
//	}
//
//	public static void testUpdate() throws IOException {
//		List<AppConfigParam> serverConfigBeans = new ArrayList<AppConfigParam>();
//
//		AppConfigParam acp1 = new AppConfigParam();
//		AppConfigParamKey acpk1 = new AppConfigParamKey();
//		acpk1.setKey("com.kintana.core.server.PROGRAMMER_NAME");
//		acpk1.setServerName("kintana");
//		acp1.setId(acpk1);
//		acp1.setValue("NARD_kintana_update");
//		acp1.setAtNode(DBConstants.NO);
//		serverConfigBeans.add(acp1);
//
//		AppConfigParam acp2 = new AppConfigParam();
//		AppConfigParamKey acpk2 = new AppConfigParamKey();
//		acpk2.setKey("com.kintana.core.server.PROGRAMMER_NAME");
//		acpk2.setServerName("PPM710_2");
//		acp2.setId(acpk2);
//		acp2.setValue("NARD_PPM710_2_update");
//		acp2.setAtNode(DBConstants.YES);
//		serverConfigBeans.add(acp2);
//
//		AppConfigParam acp3 = new AppConfigParam();
//		AppConfigParamKey acpk3 = new AppConfigParamKey();
//		acpk3.setKey("com.kintana.core.server.PROGRAMMER_NAME");
//		acpk3.setServerName("PPM800");
//		acp3.setId(acpk3);
//		acp3.setValue("NARD_PPM800_update");
//		acp3.setAtNode(DBConstants.YES);
//		serverConfigBeans.add(acp3);
//
//    	String serverConfigPath = "N:\\Kintana\\KntaDev\\SourceCode\\java\\target\\jboss\\server.conf";
//    	String localServerConfigPath = "N:\\Kintana\\KntaDev\\SourceCode\\java\\target\\jboss\\local-server.conf";
//    	String preferredPath = null;
//        File devFile = new File(localServerConfigPath);
//        if (devFile.exists()) {
//        	preferredPath = localServerConfigPath;
//        } else {
//        	preferredPath = serverConfigPath;
//        }
//        ServerConfigAgent sca = new ServerConfigAgent();
//        sca.storeServerConfigFileInMemory(preferredPath);
//        sca.updateServerConfig(serverConfigBeans);
//        sca.writeServerConfigFile("N:\\Temp\\server.conf");
//	}
//
//	public static void testDelete() throws IOException {
//		List<AppConfigParam> serverConfigBeans = new ArrayList<AppConfigParam>();
//
//		AppConfigParam acp1 = new AppConfigParam();
//		AppConfigParamKey acpk1 = new AppConfigParamKey();
//		acpk1.setKey("com.kintana.core.server.PROGRAMMER_NAME");
//		acpk1.setServerName("kintana");
//		acp1.setId(acpk1);
//		acp1.setValue("NARD_kintana");
//		acp1.setAtNode(DBConstants.NO);
//		serverConfigBeans.add(acp1);
//
//		AppConfigParam acp2 = new AppConfigParam();
//		AppConfigParamKey acpk2 = new AppConfigParamKey();
//		acpk2.setKey("com.kintana.core.server.PROGRAMMER_NAME");
//		acpk2.setServerName("PPM710_2");
//		acp2.setId(acpk2);
//		acp2.setValue("NARD_PPM710_2");
//		acp2.setAtNode(DBConstants.YES);
//		serverConfigBeans.add(acp2);
//
//		AppConfigParam acp3 = new AppConfigParam();
//		AppConfigParamKey acpk3 = new AppConfigParamKey();
//		acpk3.setKey("com.kintana.core.server.PROGRAMMER_NAME");
//		acpk3.setServerName("PPM800");
//		acp3.setId(acpk3);
//		acp3.setValue("NARD_PPM800");
//		acp3.setAtNode(DBConstants.YES);
//		serverConfigBeans.add(acp3);
//
//    	String serverConfigPath = "N:\\Kintana\\KntaDev\\SourceCode\\java\\target\\jboss\\server.conf";
//    	String localServerConfigPath = "N:\\Kintana\\KntaDev\\SourceCode\\java\\target\\jboss\\local-server.conf";
//    	String preferredPath = null;
//        File devFile = new File(localServerConfigPath);
//        if (devFile.exists()) {
//        	preferredPath = localServerConfigPath;
//        } else {
//        	preferredPath = serverConfigPath;
//        }
//        ServerConfigAgent sca = new ServerConfigAgent();
//        sca.storeServerConfigFileInMemory(preferredPath);
//        sca.removeServerConfig(serverConfigBeans);
//        sca.writeServerConfigFile("N:\\Temp\\server.conf");
//	}
}
