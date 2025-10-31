package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import wd.r;
import wd.s;
import wd.t;
import xd.l;
import xd.o;
import xd.u;
import xd.x;
import xd.y;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class zzia {
    public static final r<y<String, String>> zza;

    static {
        r<y<String, String>> tVar;
        r<y<String, String>> rVar = new r() { // from class: com.google.android.gms.internal.measurement.zzhz
            @Override // wd.r
            public final Object get() {
                return zzia.zza();
            }
        };
        if (!(rVar instanceof t) && !(rVar instanceof s)) {
            if (rVar instanceof Serializable) {
                tVar = new s<>(rVar);
            } else {
                tVar = new t<>(rVar);
            }
            rVar = tVar;
        }
        zza = rVar;
    }

    public static y zza() {
        Collection entrySet = new l().entrySet();
        if (((AbstractCollection) entrySet).isEmpty()) {
            return o.f35471f;
        }
        l.a aVar = (l.a) entrySet;
        u.a aVar2 = new u.a(aVar.size());
        Iterator it = aVar.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            x r10 = x.r((Collection) entry.getValue());
            if (!r10.isEmpty()) {
                aVar2.b(key, r10);
                i10 += r10.size();
            }
        }
        return new y(aVar2.a(), i10);
    }
}
