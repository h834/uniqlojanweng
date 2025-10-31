package w2;

import androidx.media3.common.x;
import d2.y;
import h2.g1;
import w2.k;

/* compiled from: TrackSelectorResult.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final int f33845a;

    /* renamed from: b, reason: collision with root package name */
    public final g1[] f33846b;

    /* renamed from: c, reason: collision with root package name */
    public final i[] f33847c;

    /* renamed from: d, reason: collision with root package name */
    public final x f33848d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f33849e;

    public o(g1[] g1VarArr, i[] iVarArr, x xVar, k.a aVar) {
        this.f33846b = g1VarArr;
        this.f33847c = (i[]) iVarArr.clone();
        this.f33848d = xVar;
        this.f33849e = aVar;
        this.f33845a = g1VarArr.length;
    }

    public final boolean a(o oVar, int i10) {
        if (oVar == null || !y.a(this.f33846b[i10], oVar.f33846b[i10]) || !y.a(this.f33847c[i10], oVar.f33847c[i10])) {
            return false;
        }
        return true;
    }

    public final boolean b(int i10) {
        if (this.f33846b[i10] != null) {
            return true;
        }
        return false;
    }
}
