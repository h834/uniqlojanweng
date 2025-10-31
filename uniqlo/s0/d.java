package s0;

import c4.e;
import java.util.Comparator;
import java.util.List;
import w2.h;
import x2.i;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30236a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f30236a) {
            case 0:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i10 = 0; i10 < bArr.length; i10++) {
                    byte b9 = bArr[i10];
                    byte b10 = bArr2[i10];
                    if (b9 != b10) {
                        return b9 - b10;
                    }
                }
                return 0;
            case 1:
                return ((h.f) ((List) obj).get(0)).compareTo((h.f) ((List) obj2).get(0));
            case 2:
                return h.C0491h.i((h.C0491h) obj, (h.C0491h) obj2);
            case 3:
                return h.C0491h.h((h.C0491h) obj, (h.C0491h) obj2);
            case 4:
                return ((i.a) obj).f35114a - ((i.a) obj2).f35114a;
            default:
                return Integer.compare(((e.a) obj).f7116a.f7119b, ((e.a) obj2).f7116a.f7119b);
        }
    }
}
