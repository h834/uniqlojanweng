package h2;

import android.text.TextUtils;

/* compiled from: DecoderReuseEvaluation.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f15256a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.media3.common.i f15257b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.media3.common.i f15258c;

    /* renamed from: d, reason: collision with root package name */
    public final int f15259d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15260e;

    public g(String str, androidx.media3.common.i iVar, androidx.media3.common.i iVar2, int i10, int i11) {
        boolean z10;
        if (i10 != 0 && i11 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        ac.g.c(z10);
        if (!TextUtils.isEmpty(str)) {
            this.f15256a = str;
            iVar.getClass();
            this.f15257b = iVar;
            iVar2.getClass();
            this.f15258c = iVar2;
            this.f15259d = i10;
            this.f15260e = i11;
            return;
        }
        throw new IllegalArgumentException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f15259d == gVar.f15259d && this.f15260e == gVar.f15260e && this.f15256a.equals(gVar.f15256a) && this.f15257b.equals(gVar.f15257b) && this.f15258c.equals(gVar.f15258c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f15258c.hashCode() + ((this.f15257b.hashCode() + a0.a.d(this.f15256a, (((this.f15259d + 527) * 31) + this.f15260e) * 31, 31)) * 31);
    }
}
