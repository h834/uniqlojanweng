package e7;

import androidx.annotation.NonNull;
import h7.k;

/* compiled from: SimpleTarget.java */
@Deprecated
/* loaded from: classes.dex */
public abstract class f<Z> extends a<Z> {

    /* renamed from: b, reason: collision with root package name */
    public final int f12560b = Integer.MIN_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public final int f12561c = Integer.MIN_VALUE;

    @Override // e7.h
    public final void e(@NonNull g gVar) {
        int i10 = this.f12560b;
        int i11 = this.f12561c;
        if (k.g(i10, i11)) {
            gVar.a(i10, i11);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i10 + " and height: " + i11 + ", either provide dimensions in the constructor or call override()");
    }

    @Override // e7.h
    public final void b(@NonNull g gVar) {
    }
}
