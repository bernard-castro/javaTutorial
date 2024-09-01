package io;

import java.io.File;
import java.util.List;

//import com.kintana.core.server.AppException;
//import com.kintana.core.server.ServerConfigAgent;
//import com.mercury.itg.core.service.util.AppConfigParamServiceUtil;
//import com.mercury.itg.core.service.vo.AppConfigParamBean;

public class AppConfigParamServiceUtilTest {

//	private static String serverConfigPath = "N:\\Temp\\server.conf";
//	private static String localServerConfigPath = "N:\\Temp\\local-server.conf";
//
//	public static void main(String[] args) throws AppException {
//		//testReadWrite();
//		//testServerName();
//		testAdd();
//		//testUpdate();
//		//testDelete();
//	}
//
//	public static void testReadWrite() throws AppException {
//    	String preferredPath = null;
//        File devFile = new File(localServerConfigPath);
//        if (devFile.exists()) {
//        	preferredPath = localServerConfigPath;
//        } else {
//        	preferredPath = serverConfigPath;
//        }
//        AppConfigParamServiceUtil sca = new AppConfigParamServiceUtil();
//        sca.storeServerConfigFileInMemory(preferredPath);
//        List<Object> serverConfList = sca.getServerConfigList();
//        for (Object o : serverConfList) {
//            if (o instanceof String) {
//                System.out.println(o.toString());
//            } else if (o instanceof AppConfigParamBean) {
//                AppConfigParamBean acp = (AppConfigParamBean) o;
//                System.out.println(acp.getKey() + "=" + acp.getValue());
//            }
//        }
//        sca.writeServerConfigFile("N:\\Temp\\server.conf");
//	}
//
//	public static void testServerName() throws AppException {
//    	String preferredPath = null;
//        File devFile = new File(localServerConfigPath);
//        if (devFile.exists()) {
//        	preferredPath = localServerConfigPath;
//        } else {
//        	preferredPath = serverConfigPath;
//        }
//        AppConfigParamServiceUtil sca = new AppConfigParamServiceUtil();
//        sca.storeServerConfigFileInMemory(preferredPath);
//        List<Object> list = sca.getServerConfigList();
//        for ( Object o : list ) {
//        	if (o instanceof String) {
//        		System.out.println(o.toString());
//        	} else if (o instanceof AppConfigParamBean) {
//        		AppConfigParamBean acp = (AppConfigParamBean) o;
//        		System.out.println(acp.getServerName() + " " + acp.getKey() + "=" + acp.getValue());
//        	}
//        }
//	}
//
//	public static void testAdd() throws AppException {
//
//		AppConfigParamBean acp1 = new AppConfigParamBean();
//		acp1.setServerName(ServerConfigAgent.CLUSTER_DEFAULT);
//		acp1.setKey("PROGRAMMER_NAME");
//		acp1.setValue("NARD_kintana");
//		acp1.setAtNode(false);
//
//		AppConfigParamBean acp2 = new AppConfigParamBean();
//		acp2.setServerName("PPM710_2");
//		acp2.setKey("PROGRAMMER_NAME");
//		acp2.setValue("NARD_PPM710_2");
//		acp2.setAtNode(true);
//
//		AppConfigParamBean acp3 = new AppConfigParamBean();
//		acp3.setServerName("PPM800");
//		acp3.setKey("PROGRAMMER_NAME");
//		acp3.setValue("NARD_PPM800");
//		acp3.setAtNode(true);
//
//    	String preferredPath = null;
//        File devFile = new File(localServerConfigPath);
//        if (devFile.exists()) {
//        	preferredPath = localServerConfigPath;
//        } else {
//        	preferredPath = serverConfigPath;
//        }
//        AppConfigParamServiceUtil sca = new AppConfigParamServiceUtil();
//        sca.storeServerConfigFileInMemory(preferredPath);
//        //sca.add(acp1);
//        sca.add(acp2);
//        //sca.add(acp3);
//        sca.writeServerConfigFile("N:\\Temp\\server.conf");
//	}
//
//	public static void testUpdate() throws AppException {
//
//		AppConfigParamBean acp1 = new AppConfigParamBean();
//		acp1.setServerName("kintana");
//		acp1.setKey("com.kintana.core.server.PROGRAMMER_NAME");
//		acp1.setValue("NARD_kintana_update");
//		acp1.setAtNode(false);
//
//		AppConfigParamBean acp2 = new AppConfigParamBean();
//		acp2.setServerName("PPM710_2");
//		acp2.setKey("com.kintana.core.server.PROGRAMMER_NAME");
//		acp2.setValue("NARD_PPM710_2_update");
//		acp2.setAtNode(true);
//
//		AppConfigParamBean acp3 = new AppConfigParamBean();
//		acp3.setServerName("PPM800");
//		acp3.setKey("com.kintana.core.server.PROGRAMMER_NAME");
//		acp3.setValue("NARD_PPM800_update");
//		acp3.setAtNode(true);
//
//    	String preferredPath = null;
//        File devFile = new File(localServerConfigPath);
//        if (devFile.exists()) {
//        	preferredPath = localServerConfigPath;
//        } else {
//        	preferredPath = serverConfigPath;
//        }
//        AppConfigParamServiceUtil sca = new AppConfigParamServiceUtil();
//        sca.storeServerConfigFileInMemory(preferredPath);
//        sca.update(acp1);
//        sca.update(acp2);
//        sca.update(acp3);
//        sca.writeServerConfigFile("N:\\Temp\\server.conf");
//	}
//
//	public static void testDelete() throws AppException {
//
//		AppConfigParamBean acp1 = new AppConfigParamBean();
//		acp1.setKey("com.kintana.core.server.PROGRAMMER_NAME");
//		acp1.setServerName("kintana");
//		acp1.setValue("NARD_kintana");
//		acp1.setAtNode(false);
//
//		AppConfigParamBean acp2 = new AppConfigParamBean();
//		acp2.setKey("com.kintana.core.server.PROGRAMMER_NAME");
//		acp2.setServerName("PPM710_2");
//		acp2.setValue("NARD_PPM710_2");
//		acp2.setAtNode(true);
//
//		AppConfigParamBean acp3 = new AppConfigParamBean();
//		acp3.setKey("com.kintana.core.server.PROGRAMMER_NAME");
//		acp3.setServerName("PPM800");
//		acp3.setValue("NARD_PPM800");
//		acp3.setAtNode(true);
//
//    	String preferredPath = null;
//        File devFile = new File(localServerConfigPath);
//        if (devFile.exists()) {
//        	preferredPath = localServerConfigPath;
//        } else {
//        	preferredPath = serverConfigPath;
//        }
//        AppConfigParamServiceUtil sca = new AppConfigParamServiceUtil();
//        sca.storeServerConfigFileInMemory(preferredPath);
//        sca.delete(acp1);
//        sca.delete(acp2);
//        sca.delete(acp3);
//        sca.writeServerConfigFile("N:\\Temp\\server.conf");
//	}
}
