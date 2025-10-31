package ys;

import com.google.android.gms.common.api.a;
import ys.f;

/* compiled from: Channel.kt */
/* loaded from: classes2.dex */
public final class i {
    public static b a(int i10, a aVar, int i11) {
        b lVar;
        boolean z10 = false;
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            aVar = a.SUSPEND;
        }
        if (i10 != -2) {
            if (i10 != -1) {
                if (i10 != 0) {
                    if (i10 != Integer.MAX_VALUE) {
                        if (aVar == a.SUSPEND) {
                            return new b(i10, null);
                        }
                        return new l(i10, aVar, null);
                    }
                    return new b(a.e.API_PRIORITY_OTHER, null);
                }
                if (aVar == a.SUSPEND) {
                    lVar = new b(0, null);
                } else {
                    lVar = new l(1, aVar, null);
                }
            } else {
                if (aVar == a.SUSPEND) {
                    z10 = true;
                }
                if (z10) {
                    return new l(1, a.DROP_OLDEST, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            }
        } else if (aVar == a.SUSPEND) {
            f.f37797o.getClass();
            lVar = new b(f.a.f37799b, null);
        } else {
            lVar = new l(1, aVar, null);
        }
        return lVar;
    }
}
