import javax.xml.parsers.*;
import javax.xml.validation.*;
import javax.xml.transform.stream.StreamSource;
import javax.xml.XMLConstants;
import org.xml.sax.*;
import java.io.File;

public class XMLValidator {

    public static void main(String[] args) {

        String dtdXml = "bookstore-dtd.xml";  // ✅ DTD ONLY file
        String xsdXml = "bookstore.xml";      // ✅ XSD file
        String xsdPath = "bookstore.xsd";

        System.out.println("===== VALIDATION STARTED =====\n");

        validateDTD(dtdXml);
        System.out.println();
        validateXSD(xsdXml, xsdPath);

        System.out.println("\n===== VALIDATION FINISHED =====");
    }

    // 🔹 DTD Validation (clean version)
    public static void validateDTD(String xmlPath) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

            factory.setValidating(true);
            factory.setNamespaceAware(false); // IMPORTANT FIX

            DocumentBuilder builder = factory.newDocumentBuilder();

            builder.setErrorHandler(new ErrorHandler() {

                public void warning(SAXParseException e) {
                    System.out.println("DTD Warning: " + e.getMessage());
                }

                public void error(SAXParseException e) throws SAXException {
                    throw e;
                }

                public void fatalError(SAXParseException e) throws SAXException {
                    throw e;
                }
            });

            builder.parse(new File(xmlPath));

            System.out.println("DTD Validation Passed (" + xmlPath + ")");

        } catch (Exception e) {
            System.out.println("DTD Validation Failed (" + xmlPath + ")");
            System.out.println("Reason: " + e.getMessage());
        }
    }

    // 🔹 XSD Validation
    public static void validateXSD(String xmlPath, String xsdPath) {
        try {
            SchemaFactory factory =
                    SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);

            Schema schema = factory.newSchema(new File(xsdPath));

            Validator validator = schema.newValidator();

            validator.validate(new StreamSource(new File(xmlPath)));

            System.out.println("XSD Validation Passed (" + xmlPath + ")");

        } catch (Exception e) {
            System.out.println("XSD Validation Failed (" + xmlPath + ")");
            System.out.println("Reason: " + e.getMessage());
        }
    }
}