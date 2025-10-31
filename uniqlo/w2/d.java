package w2;

import androidx.media3.ui.d;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import w2.h;
import xd.n;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33751a;

    public /* synthetic */ d(int i10) {
        this.f33751a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f33751a) {
            case 0:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    if (num2.intValue() != -1) {
                        return -1;
                    }
                    return 0;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 1:
                List list = (List) obj;
                List list2 = (List) obj2;
                return n.a.f(new b(1).compare((h.C0491h) Collections.max(list, new s0.d(2)), (h.C0491h) Collections.max(list2, new k2.a(2)))).a(list.size(), list2.size()).b((h.C0491h) Collections.max(list, new d(2)), (h.C0491h) Collections.max(list2, new e(1)), new s0.d(3)).e();
            case 2:
                return h.C0491h.h((h.C0491h) obj, (h.C0491h) obj2);
            case 3:
                d.b bVar = (d.b) obj;
                d.b bVar2 = (d.b) obj2;
                int compare = Integer.compare(bVar2.f5389a, bVar.f5389a);
                if (compare == 0) {
                    int compareTo = bVar2.f5391c.compareTo(bVar.f5391c);
                    if (compareTo == 0) {
                        return bVar2.f5392d.compareTo(bVar.f5392d);
                    }
                    return compareTo;
                }
                return compare;
            default:
                Charset charset = df.b.f11940e;
                return ((File) obj2).getName().compareTo(((File) obj).getName());
        }
    }
}
