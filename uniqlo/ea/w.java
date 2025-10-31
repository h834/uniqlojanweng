package ea;

import android.content.Context;
import androidx.appcompat.widget.d1;
import ea.j;
import java.util.Collections;
import java.util.Set;

/* compiled from: TransportRuntime.java */
/* loaded from: classes.dex */
public final class w implements v {

    /* renamed from: e, reason: collision with root package name */
    public static volatile k f12695e;

    /* renamed from: a, reason: collision with root package name */
    public final na.a f12696a;

    /* renamed from: b, reason: collision with root package name */
    public final na.a f12697b;

    /* renamed from: c, reason: collision with root package name */
    public final ja.c f12698c;

    /* renamed from: d, reason: collision with root package name */
    public final ka.h f12699d;

    public w(na.a aVar, na.a aVar2, ja.c cVar, ka.h hVar, ka.j jVar) {
        this.f12696a = aVar;
        this.f12697b = aVar2;
        this.f12698c = cVar;
        this.f12699d = hVar;
        jVar.getClass();
        jVar.f20783a.execute(new d1(jVar, 16));
    }

    public static w a() {
        k kVar = f12695e;
        if (kVar != null) {
            return kVar.f12680i.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (f12695e == null) {
            synchronized (w.class) {
                if (f12695e == null) {
                    context.getClass();
                    f12695e = new k(context);
                }
            }
        }
    }

    public final t c(ca.a aVar) {
        Set singleton;
        if (aVar instanceof l) {
            aVar.getClass();
            singleton = Collections.unmodifiableSet(ca.a.f7306d);
        } else {
            singleton = Collections.singleton(new ba.c("proto"));
        }
        j.a a10 = s.a();
        aVar.getClass();
        a10.b("cct");
        a10.f12672b = aVar.b();
        return new t(singleton, a10.a(), this);
    }
}
