package sa;

import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final g f30666a;

    /* renamed from: b, reason: collision with root package name */
    public final mb.c f30667b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f30668c;

    /* renamed from: d, reason: collision with root package name */
    public long f30669d;

    /* renamed from: e, reason: collision with root package name */
    public long f30670e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f30671f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f30672g;
    public final ArrayList h;

    public n(n nVar) {
        this.f30666a = nVar.f30666a;
        this.f30667b = nVar.f30667b;
        this.f30669d = nVar.f30669d;
        this.f30670e = nVar.f30670e;
        this.h = new ArrayList(nVar.h);
        this.f30672g = new HashMap(nVar.f30672g.size());
        for (Map.Entry entry : nVar.f30672g.entrySet()) {
            p d5 = d((Class) entry.getKey());
            ((p) entry.getValue()).zzc(d5);
            this.f30672g.put((Class) entry.getKey(), d5);
        }
    }

    public static <T extends p> T d(Class<T> cls) {
        try {
            return cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e10) {
            if (!(e10 instanceof InstantiationException)) {
                if (!(e10 instanceof IllegalAccessException)) {
                    if (e10 instanceof ReflectiveOperationException) {
                        throw new IllegalArgumentException("Linkage exception", e10);
                    }
                    throw new RuntimeException(e10);
                }
                throw new IllegalArgumentException("dataType default constructor is not accessible", e10);
            }
            throw new IllegalArgumentException("dataType doesn't have default constructor", e10);
        }
    }

    @VisibleForTesting
    public final <T extends p> T a(Class<T> cls) {
        HashMap hashMap = this.f30672g;
        T t7 = (T) hashMap.get(cls);
        if (t7 == null) {
            T t10 = (T) d(cls);
            hashMap.put(cls, t10);
            return t10;
        }
        return t7;
    }

    @VisibleForTesting
    public final <T extends p> T b(Class<T> cls) {
        return (T) this.f30672g.get(cls);
    }

    @VisibleForTesting
    public final void c(p pVar) {
        com.google.android.gms.common.internal.r.j(pVar);
        Class<?> cls = pVar.getClass();
        if (cls.getSuperclass() == p.class) {
            pVar.zzc(a(cls));
            return;
        }
        throw new IllegalArgumentException();
    }

    @VisibleForTesting
    public n(g gVar, mb.c cVar) {
        com.google.android.gms.common.internal.r.j(gVar);
        com.google.android.gms.common.internal.r.j(cVar);
        this.f30666a = gVar;
        this.f30667b = cVar;
        this.f30672g = new HashMap();
        this.h = new ArrayList();
    }
}
