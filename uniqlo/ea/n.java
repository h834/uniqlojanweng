package ea;

import ea.h;
import java.util.HashMap;
import java.util.Map;

/* compiled from: EventInternal.java */
/* loaded from: classes.dex */
public abstract class n {

    /* compiled from: EventInternal.java */
    /* loaded from: classes.dex */
    public static abstract class a {
        public final void a(String str, String str2) {
            Map<String, String> map = ((h.a) this).f12659f;
            if (map != null) {
                map.put(str, str2);
                return;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
    }

    public final String a(String str) {
        String str2 = b().get(str);
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public abstract Map<String, String> b();

    public abstract Integer c();

    public abstract m d();

    public abstract long e();

    public abstract byte[] f();

    public abstract byte[] g();

    public final int h(String str) {
        String str2 = b().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public abstract Integer i();

    public abstract String j();

    public abstract String k();

    public abstract long l();

    public final h.a m() {
        h.a aVar = new h.a();
        aVar.d(k());
        aVar.f12655b = c();
        aVar.f12660g = i();
        aVar.h = j();
        aVar.f12661i = f();
        aVar.f12662j = g();
        aVar.c(d());
        aVar.f12657d = Long.valueOf(e());
        aVar.f12658e = Long.valueOf(l());
        aVar.f12659f = new HashMap(b());
        return aVar;
    }
}
