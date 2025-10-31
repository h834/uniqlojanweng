package rt;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.ResponseBody;
import rt.f;

/* compiled from: OptionalConverterFactory.java */
/* loaded from: classes2.dex */
public final class s extends f.a {

    /* renamed from: a, reason: collision with root package name */
    public static final s f30129a = new s();

    /* compiled from: OptionalConverterFactory.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements f<ResponseBody, Optional<T>> {

        /* renamed from: a, reason: collision with root package name */
        public final f<ResponseBody, T> f30130a;

        public a(f<ResponseBody, T> fVar) {
            this.f30130a = fVar;
        }

        @Override // rt.f
        public final Object a(ResponseBody responseBody) {
            return Optional.ofNullable(this.f30130a.a(responseBody));
        }
    }

    @Override // rt.f.a
    public final f<ResponseBody, ?> b(Type type, Annotation[] annotationArr, a0 a0Var) {
        if (e0.e(type) != Optional.class) {
            return null;
        }
        return new a(a0Var.e(e0.d(0, (ParameterizedType) type), annotationArr));
    }
}
