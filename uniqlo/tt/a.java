package tt;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import jh.h;
import okhttp3.ResponseBody;
import rt.a0;
import rt.f;
import yb.q3;

/* compiled from: GsonConverterFactory.java */
/* loaded from: classes2.dex */
public final class a extends f.a {

    /* renamed from: a, reason: collision with root package name */
    public final h f31950a;

    public a(h hVar) {
        this.f31950a = hVar;
    }

    @Override // rt.f.a
    public final f a(Type type) {
        oh.a<?> aVar = oh.a.get(type);
        h hVar = this.f31950a;
        return new b(hVar, hVar.g(aVar));
    }

    @Override // rt.f.a
    public final f<ResponseBody, ?> b(Type type, Annotation[] annotationArr, a0 a0Var) {
        oh.a<?> aVar = oh.a.get(type);
        h hVar = this.f31950a;
        return new q3(6, hVar, hVar.g(aVar));
    }
}
