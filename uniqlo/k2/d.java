package k2;

import ac.g;
import android.net.Uri;
import d2.w;
import java.util.Collections;
import java.util.Map;
import l2.i;
import l2.j;

/* compiled from: DashUtil.java */
/* loaded from: classes.dex */
public final class d {
    public static e2.d a(j jVar, String str, i iVar, int i10) {
        Map emptyMap = Collections.emptyMap();
        Uri d5 = w.d(str, iVar.f22101c);
        long j10 = iVar.f22099a;
        long j11 = iVar.f22100b;
        String a10 = jVar.a();
        if (a10 == null) {
            a10 = w.d(jVar.f22104b.get(0).f22054a, iVar.f22101c).toString();
        }
        g.k(d5, "The uri must be set.");
        return new e2.d(d5, 0L, 1, null, emptyMap, j10, j11, a10, i10, null);
    }
}
