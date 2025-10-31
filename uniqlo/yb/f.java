package yb;

import java.util.EnumMap;
import yb.z2;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final EnumMap<z2.a, i> f36930a;

    public f() {
        this.f36930a = new EnumMap<>(z2.a.class);
    }

    public final void a(z2.a aVar, int i10) {
        i iVar = i.UNSET;
        if (i10 != -30) {
            if (i10 != -20) {
                if (i10 != -10) {
                    if (i10 != 0) {
                        if (i10 == 30) {
                            iVar = i.INITIALIZATION;
                        }
                    }
                } else {
                    iVar = i.MANIFEST;
                }
            }
            iVar = i.API;
        } else {
            iVar = i.TCF;
        }
        this.f36930a.put((EnumMap<z2.a, i>) aVar, (z2.a) iVar);
    }

    public final void b(z2.a aVar, i iVar) {
        this.f36930a.put((EnumMap<z2.a, i>) aVar, (z2.a) iVar);
    }

    public final String toString() {
        char c10;
        StringBuilder sb2 = new StringBuilder("1");
        for (z2.a aVar : z2.a.values()) {
            i iVar = this.f36930a.get(aVar);
            if (iVar == null) {
                iVar = i.UNSET;
            }
            c10 = iVar.zzl;
            sb2.append(c10);
        }
        return sb2.toString();
    }

    public f(EnumMap<z2.a, i> enumMap) {
        EnumMap<z2.a, i> enumMap2 = new EnumMap<>((Class<z2.a>) z2.a.class);
        this.f36930a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
