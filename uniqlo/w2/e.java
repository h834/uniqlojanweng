package w2;

import java.util.Comparator;
import v3.b;
import w2.h;
import xd.m0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33752a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f33752a) {
            case 0:
                m0<Integer> m0Var = h.f33757j;
                return 0;
            case 1:
                return h.C0491h.h((h.C0491h) obj, (h.C0491h) obj2);
            default:
                return Integer.compare(((b.a) obj2).f33005b, ((b.a) obj).f33005b);
        }
    }
}
