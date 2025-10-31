package rt;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Unit;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import rt.f;

/* compiled from: BuiltInConverters.java */
/* loaded from: classes2.dex */
public final class a extends f.a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f30056a = true;

    /* compiled from: BuiltInConverters.java */
    /* renamed from: rt.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0417a implements rt.f<ResponseBody, ResponseBody> {

        /* renamed from: a, reason: collision with root package name */
        public static final C0417a f30057a = new C0417a();

        @Override // rt.f
        public final ResponseBody a(ResponseBody responseBody) {
            ResponseBody responseBody2 = responseBody;
            try {
                mt.g gVar = new mt.g();
                responseBody2.source().k(gVar);
                return ResponseBody.create(responseBody2.contentType(), responseBody2.contentLength(), gVar);
            } finally {
                responseBody2.close();
            }
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes2.dex */
    public static final class b implements rt.f<RequestBody, RequestBody> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f30058a = new b();

        @Override // rt.f
        public final RequestBody a(RequestBody requestBody) {
            return requestBody;
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes2.dex */
    public static final class c implements rt.f<ResponseBody, ResponseBody> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f30059a = new c();

        @Override // rt.f
        public final ResponseBody a(ResponseBody responseBody) {
            return responseBody;
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes2.dex */
    public static final class d implements rt.f<Object, String> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f30060a = new d();

        @Override // rt.f
        public final String a(Object obj) {
            return obj.toString();
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes2.dex */
    public static final class e implements rt.f<ResponseBody, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final e f30061a = new e();

        @Override // rt.f
        public final Unit a(ResponseBody responseBody) {
            responseBody.close();
            return Unit.f21786a;
        }
    }

    /* compiled from: BuiltInConverters.java */
    /* loaded from: classes2.dex */
    public static final class f implements rt.f<ResponseBody, Void> {

        /* renamed from: a, reason: collision with root package name */
        public static final f f30062a = new f();

        @Override // rt.f
        public final Void a(ResponseBody responseBody) {
            responseBody.close();
            return null;
        }
    }

    @Override // rt.f.a
    public final rt.f a(Type type) {
        if (RequestBody.class.isAssignableFrom(e0.e(type))) {
            return b.f30058a;
        }
        return null;
    }

    @Override // rt.f.a
    public final rt.f<ResponseBody, ?> b(Type type, Annotation[] annotationArr, a0 a0Var) {
        if (type == ResponseBody.class) {
            if (e0.h(annotationArr, ut.w.class)) {
                return c.f30059a;
            }
            return C0417a.f30057a;
        }
        if (type == Void.class) {
            return f.f30062a;
        }
        if (this.f30056a && type == Unit.class) {
            try {
                return e.f30061a;
            } catch (NoClassDefFoundError unused) {
                this.f30056a = false;
                return null;
            }
        }
        return null;
    }
}
