package m9;

import i1.i;
import i9.j2;
import kotlin.jvm.internal.Intrinsics;
import r9.w;

/* compiled from: OnTextChanged.java */
/* loaded from: classes.dex */
public final class d implements i.c {

    /* renamed from: a, reason: collision with root package name */
    public final a f23146a;

    /* compiled from: OnTextChanged.java */
    /* loaded from: classes.dex */
    public interface a {
    }

    public d(a aVar) {
        this.f23146a = aVar;
    }

    @Override // i1.i.c
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        boolean z10;
        w wVar = ((j2) this.f23146a).D;
        if (wVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            wVar.getClass();
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            wVar.f29584t.s(charSequence.toString());
        }
    }
}
