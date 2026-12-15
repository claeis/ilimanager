package ch.ehi.ilimanager;

import static org.junit.Assert.*;

import java.io.File;
import java.util.HashMap;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.interlis2.validator.Validator;
import org.junit.Test;

import ch.ehi.basics.settings.Settings;
import ch.interlis.iom.IomObject;
import ch.interlis.iom_j.xtf.XtfReader;
import ch.interlis.iox.IoxEvent;
import ch.interlis.iox.IoxException;
import ch.interlis.iox_j.EndTransferEvent;
import ch.interlis.iox_j.ObjectEvent;
import ch.interlis.iox_j.jts.Iox2jtsException;

public class MakeIliModelsXmlTest {
    private static final String TEST_DATA="src/test/data/makeIliModels/";
    private static final String ILIMODELS_XML = "build/ilimodels.xml";
    private static final File outIlimodelsXml = new File(ILIMODELS_XML);

    @Test
    public void simple23() throws IoxException {
        Settings settings = new Settings();
        settings.setValue(Main.SETTING_ILIDIRS, TEST_DATA+"repos1");
        MakeIliModelsXml2 makeIliModelsXml=new MakeIliModelsXml2();
        boolean ret=makeIliModelsXml.mymain(false,outIlimodelsXml,TEST_DATA+"simple23",settings);
        assertTrue(ret);
        
        // Validate generated IliDataXml
        boolean runValidation = Validator.runValidation(new String[] { ILIMODELS_XML }, null);
        assertTrue(runValidation);
        
        XtfReader reader = new XtfReader(outIlimodelsXml);
        try {
            
            IoxEvent event = null;
            HashMap<String,IomObject> objs=new HashMap<String,IomObject>();
            do {
                event = reader.read();
                if (event instanceof ObjectEvent) {
                    IoxEvent event1 = event;
                    IomObject iomObject = ((ObjectEvent) event1).getIomObject();
                    String id=iomObject.getobjectoid();
                    objs.put(id, iomObject);
                }
            } while (!(event instanceof EndTransferEvent));
            assertEquals(1, objs.size());
            {
                IomObject iomObject = objs.get("0");
                assertNotNull(iomObject);
                assertEquals("Model",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Name));
                assertEquals("ili2_3",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_SchemaLanguage));
                assertEquals("Model23.ili",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_File));
                assertEquals("2020-03-23",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Version));
                assertNotNull(iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_publishingDate));
                assertEquals("mailto:ce@eisenhutinformatik.ch",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Issuer));
                assertEquals("false",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_browseOnly));
                IomObject dependsOn = iomObject.getattrobj(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_dependsOnModel, 0);
                assertEquals("Basis", dependsOn.getattrvalue(ch.interlis.models.IliRepository20.ModelName_.tag_value));
                assertNotNull(iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_md5));
            }
        }finally {
            reader.close();
        }
    }
    @Test
    public void simple24() throws IoxException {
        Settings settings = new Settings();
        settings.setValue(Main.SETTING_ILIDIRS, TEST_DATA+"repos1");
        MakeIliModelsXml2 makeIliModelsXml=new MakeIliModelsXml2();
        boolean ret=makeIliModelsXml.mymain(false,outIlimodelsXml,TEST_DATA+"simple24",settings);
        assertTrue(ret);
        
        // Validate generated IliDataXml
        boolean runValidation = Validator.runValidation(new String[] { ILIMODELS_XML }, null);
        assertTrue(runValidation);
        
        XtfReader reader = new XtfReader(outIlimodelsXml);
        try {
            
            IoxEvent event = null;
            HashMap<String,IomObject> objs=new HashMap<String,IomObject>();
            do {
                event = reader.read();
                if (event instanceof ObjectEvent) {
                    IoxEvent event1 = event;
                    IomObject iomObject = ((ObjectEvent) event1).getIomObject();
                    String id=iomObject.getobjectoid();
                    objs.put(id, iomObject);
                }
            } while (!(event instanceof EndTransferEvent));
            assertEquals(1, objs.size());
            {
                IomObject iomObject = objs.get("0");
                assertNotNull(iomObject);
                assertEquals("Model",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Name));
                assertEquals("ili2_4",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_SchemaLanguage));
                assertEquals("Model24.ili",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_File));
                assertEquals("2020-03-23",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Version));
                assertNotNull(iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_publishingDate));
                assertEquals("mailto:ce@eisenhutinformatik.ch",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Issuer));
                assertEquals("false",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_browseOnly));
                IomObject dependsOn = iomObject.getattrobj(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_dependsOnModel, 0);
                assertEquals("Basis24", dependsOn.getattrvalue(ch.interlis.models.IliRepository20.ModelName_.tag_value));
                assertNotNull(iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_md5));
            }
        }finally {
            reader.close();
        }
    }
    @Test
    public void longVersionComment() throws IoxException {
        Settings settings = new Settings();
        settings.setValue(Main.SETTING_ILIDIRS, TEST_DATA+"repos1");
        MakeIliModelsXml2 makeIliModelsXml=new MakeIliModelsXml2();
        boolean ret=makeIliModelsXml.mymain(false,outIlimodelsXml,TEST_DATA+"longVersionComment",settings);
        assertTrue(ret);
        
        // Validate generated IliDataXml
        boolean runValidation = Validator.runValidation(new String[] { ILIMODELS_XML }, null);
        assertTrue(runValidation);
        
        XtfReader reader = new XtfReader(outIlimodelsXml);
        try {
            
            IoxEvent event = null;
            HashMap<String,IomObject> objs=new HashMap<String,IomObject>();
            do {
                event = reader.read();
                if (event instanceof ObjectEvent) {
                    IoxEvent event1 = event;
                    IomObject iomObject = ((ObjectEvent) event1).getIomObject();
                    String id=iomObject.getobjectoid();
                    objs.put(id, iomObject);
                }
            } while (!(event instanceof EndTransferEvent));
            assertEquals(1, objs.size());
            {
                IomObject iomObject = objs.get("0");
                assertNotNull(iomObject);
                assertEquals("Model",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Name));
                assertEquals("ili2_3",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_SchemaLanguage));
                assertEquals("Model23.ili",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_File));
                assertEquals("2020-03-23",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Version));
                assertEquals(" AABBBBBBBCCCCCCCCC ",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_VersionComment));
            }
        }finally {
            reader.close();
        }
    }
    @Test
    public void metaattr24() throws IoxException {
        Settings settings = new Settings();
        settings.setValue(Main.SETTING_ILIDIRS, TEST_DATA+"repos1");
        MakeIliModelsXml2 makeIliModelsXml=new MakeIliModelsXml2();
        boolean ret=makeIliModelsXml.mymain(false,outIlimodelsXml,TEST_DATA+"metaattr24",settings);
        assertTrue(ret);
        
        // Validate generated IliDataXml
        boolean runValidation = Validator.runValidation(new String[] { ILIMODELS_XML }, null);
        assertTrue(runValidation);
        
        XtfReader reader = new XtfReader(outIlimodelsXml);
        try {
            
            IoxEvent event = null;
            HashMap<String,IomObject> objs=new HashMap<String,IomObject>();
            do {
                event = reader.read();
                if (event instanceof ObjectEvent) {
                    IoxEvent event1 = event;
                    IomObject iomObject = ((ObjectEvent) event1).getIomObject();
                    String id=iomObject.getobjectoid();
                    objs.put(id, iomObject);
                }
            } while (!(event instanceof EndTransferEvent));
            assertEquals(1, objs.size());
            {
                IomObject iomObject = objs.get("0");
                assertNotNull(iomObject);
                assertEquals("Model",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Name));
                assertEquals("ili2_4",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_SchemaLanguage));
                assertEquals("Model24.ili",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_File));
                assertEquals("2020-03-23",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Version));
                
                
                assertEquals("mailto:Original24@localhost",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Original));
                assertEquals("precursorVersion24",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_precursorVersion));
                assertEquals("tags24,114.1, 114.3",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Tags));
                assertEquals("mailto:ce@eisenhutinformatik.ch",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Issuer));
                assertEquals("mailto:technicalContact24@localhost",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_technicalContact));
                assertEquals("mailto:furtherInformation24@localhost",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_furtherInformation));
                assertEquals("mailto:furtherMetadata24@localhost",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_furtherMetadata));
                
            }
        }finally {
            reader.close();
        }
    }
    @Test
    public void ilidoc24() throws IoxException {
        Settings settings = new Settings();
        settings.setValue(Main.SETTING_ILIDIRS, TEST_DATA+"repos1");
        MakeIliModelsXml2 makeIliModelsXml=new MakeIliModelsXml2();
        boolean ret=makeIliModelsXml.mymain(false,outIlimodelsXml,TEST_DATA+"ilidoc24",settings);
        assertTrue(ret);
        
        // Validate generated IliDataXml
        boolean runValidation = Validator.runValidation(new String[] { ILIMODELS_XML }, null);
        assertTrue(runValidation);
        
        XtfReader reader = new XtfReader(outIlimodelsXml);
        try {
            
            IoxEvent event = null;
            HashMap<String,IomObject> objs=new HashMap<String,IomObject>();
            do {
                event = reader.read();
                if (event instanceof ObjectEvent) {
                    IoxEvent event1 = event;
                    IomObject iomObject = ((ObjectEvent) event1).getIomObject();
                    String id=iomObject.getobjectoid();
                    objs.put(id, iomObject);
                }
            } while (!(event instanceof EndTransferEvent));
            assertEquals(1, objs.size());
            {
                IomObject iomObject = objs.get("0");
                assertNotNull(iomObject);
                assertEquals("Model",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Name));
                assertEquals("ili2_4",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_SchemaLanguage));
                assertEquals("Model24.ili",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_File));
                assertEquals("2020-03-23",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Version));
                
                
                assertEquals("Das ist der Titel.",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Title));
                assertEquals("Und das ist die kurze Beschreibung zu diesem Modell.",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_shortDescription));
                
                assertEquals("mailto:Original24@localhost",iomObject.getattrvalue(ch.interlis.models.IliRepository20.RepositoryIndex.ModelMetadata.tag_Original));
            }
        }finally {
            reader.close();
        }
    }
    
}
