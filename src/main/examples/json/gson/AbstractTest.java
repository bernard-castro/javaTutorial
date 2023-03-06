package json.gson;

import org.junit.Rule;
import org.junit.rules.ExpectedException;

import java.lang.reflect.Field;

public class AbstractTest {

    @Rule
    public ExpectedException thrown = ExpectedException.none();

    protected void setPrivateField(Object objectToUpdate, Object fieldObj, String fieldName) throws NoSuchFieldException, IllegalAccessException {
        Field runtimeParametersField = null;
        Class<? extends Object> clazz = objectToUpdate.getClass();
        while (true) {
            try {
                runtimeParametersField = clazz.getDeclaredField(fieldName);
                break;
            } catch (NoSuchFieldException e) {
                clazz = clazz.getSuperclass();

                if (clazz.getName().equals("java.lang.Object")) {
                    throw e;
                }
            }
        }

        if (runtimeParametersField != null) {
            runtimeParametersField.setAccessible(true);
            runtimeParametersField.set(objectToUpdate, fieldObj);
        }
    }

}
