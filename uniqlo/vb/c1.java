package vb;

import java.util.Comparator;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class c1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        b bVar = (b) obj;
        b bVar2 = (b) obj2;
        com.google.android.gms.common.internal.r.j(bVar);
        com.google.android.gms.common.internal.r.j(bVar2);
        int i10 = bVar.f33265a;
        int i11 = bVar2.f33265a;
        if (i10 != i11) {
            if (i10 < i11) {
                return -1;
            }
        } else {
            int i12 = bVar.f33266b;
            int i13 = bVar2.f33266b;
            if (i12 == i13) {
                return 0;
            }
            if (i12 < i13) {
                return -1;
            }
        }
        return 1;
    }
}
