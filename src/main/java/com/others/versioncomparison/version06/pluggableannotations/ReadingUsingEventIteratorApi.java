//package com.java.versioncomparison.version06.pluggableannotations;
//
//import java.io.FileReader;
//
//import jakarta.xml.stream.XMLEventReader;
//import jakarta.xml.stream.XMLInputFactory;
//import jakarta.xml.stream.events.XMLEvent;
//
//public class ReadingUsingEventIteratorApi {
//
//	private XMLInputFactory inputFactory = null;
//	private XMLEventReader xmlEventReader = null;
//
//	public ReadingUsingEventIteratorApi() {
//		inputFactory = XMLInputFactory.newInstance();
//	}
//
//	public void read() throws Exception {
//
//		xmlEventReader = inputFactory.createXMLEventReader(
//				new FileReader("./src/main/versionscomparison/com/java/version06/pluggableannotations/myCalendar.xml"));
//
//		while (xmlEventReader.hasNext()) {
//
//			XMLEvent xmlEvent = xmlEventReader.nextEvent();
//			if (xmlEvent.isStartElement()) {
//				System.out.print(" " + xmlEvent.asStartElement().getName() + " ");
//			} else if (xmlEvent.isCharacters()) {
//				System.out.print(" " + xmlEvent.asCharacters().getData() + " ");
//			} else if (xmlEvent.isEndElement()) {
//				System.out.print(" " + xmlEvent.asEndElement().getName() + " ");
//			}
//		}
//
//		xmlEventReader.close();
//	}
//
//	public static void main(String args[]) {
//		try {
//			ReadingUsingEventIteratorApi obj = new ReadingUsingEventIteratorApi();
//			obj.read();
//		} catch (Exception exception) {
//			exception.printStackTrace();
//		}
//	}
//}