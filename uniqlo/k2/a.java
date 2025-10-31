package k2;

import java.io.File;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import w2.h;
import x2.i;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20562a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f20562a) {
            case 0:
                l2.b bVar = (l2.b) obj;
                l2.b bVar2 = (l2.b) obj2;
                int compare = Integer.compare(bVar.f22056c, bVar2.f22056c);
                if (compare == 0) {
                    return bVar.f22055b.compareTo(bVar2.f22055b);
                }
                return compare;
            case 1:
                return ((h.a) Collections.max((List) obj)).compareTo((h.a) Collections.max((List) obj2));
            case 2:
                return h.C0491h.i((h.C0491h) obj, (h.C0491h) obj2);
            case 3:
                return Float.compare(((i.a) obj).f35116c, ((i.a) obj2).f35116c);
            default:
                Charset charset = df.b.f11940e;
                String name = ((File) obj).getName();
                int i10 = df.b.f11941f;
                return name.substring(0, i10).compareTo(((File) obj2).getName().substring(0, i10));
        }
    }
}
