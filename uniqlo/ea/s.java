package ea;

import android.util.Base64;
import ea.j;

/* compiled from: TransportContext.java */
/* loaded from: classes.dex */
public abstract class s {

    /* compiled from: TransportContext.java */
    /* loaded from: classes.dex */
    public static abstract class a {
    }

    public static j.a a() {
        j.a aVar = new j.a();
        aVar.c(ba.e.DEFAULT);
        return aVar;
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract ba.e d();

    public final j e(ba.e eVar) {
        j.a a10 = a();
        a10.b(b());
        a10.c(eVar);
        a10.f12672b = c();
        return a10.a();
    }

    public final String toString() {
        String encodeToString;
        Object[] objArr = new Object[3];
        objArr[0] = b();
        objArr[1] = d();
        if (c() == null) {
            encodeToString = "";
        } else {
            encodeToString = Base64.encodeToString(c(), 2);
        }
        objArr[2] = encodeToString;
        return String.format("TransportContext(%s, %s, %s)", objArr);
    }
}
