package rt;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;

/* compiled from: Converter.java */
/* loaded from: classes2.dex */
public interface f<F, T> {

    /* compiled from: Converter.java */
    /* loaded from: classes2.dex */
    public static abstract class a {
        public f a(Type type) {
            return null;
        }

        public f<ResponseBody, ?> b(Type type, Annotation[] annotationArr, a0 a0Var) {
            return null;
        }
    }

    T a(F f10);
}
