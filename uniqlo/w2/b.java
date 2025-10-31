package w2;

import af.f0;
import androidx.media3.ui.d;
import java.io.File;
import java.util.Comparator;
import w2.h;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33744a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f33744a) {
            case 0:
                return ((androidx.media3.common.i) obj2).f3969p - ((androidx.media3.common.i) obj).f3969p;
            case 1:
                return h.C0491h.i((h.C0491h) obj, (h.C0491h) obj2);
            case 2:
                return Long.compare(((c4.d) obj).f7109b, ((c4.d) obj2).f7109b);
            case 3:
                d.b bVar = (d.b) obj;
                d.b bVar2 = (d.b) obj2;
                int compare = Integer.compare(bVar2.f5390b, bVar.f5390b);
                if (compare == 0) {
                    int compareTo = bVar.f5391c.compareTo(bVar2.f5391c);
                    if (compareTo == 0) {
                        return bVar.f5392d.compareTo(bVar2.f5392d);
                    }
                    return compareTo;
                }
                return compare;
            case 4:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            case 5:
                return ((f0.c) obj).a().compareTo(((f0.c) obj2).a());
            default:
                qh.c cVar = (qh.c) obj;
                qh.c cVar2 = (qh.c) obj2;
                if (cVar.J() && !cVar2.J()) {
                    return -1;
                }
                if (cVar2.J() && !cVar.J()) {
                    return 1;
                }
                return Integer.compare(cVar.L().H(), cVar2.L().H());
        }
    }
}
