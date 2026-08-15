package json.gson;

import java.lang.reflect.Field;

import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
public class AbstractTest {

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
