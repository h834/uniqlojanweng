package t2;

import android.text.TextUtils;
import java.util.List;
import java.util.Map;
import yb.c1;
import yb.c3;
import yb.s5;
import yb.z2;

/* compiled from: CompositeSequenceableLoader.java */
/* loaded from: classes.dex */
public final class c implements androidx.media3.exoplayer.source.q, a6.h, c1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f31409a;

    public /* synthetic */ c(Object obj) {
        this.f31409a = obj;
    }

    public static c l(String str) {
        c3 c3Var;
        if (!TextUtils.isEmpty(str) && str.length() <= 1) {
            c3Var = z2.f(str.charAt(0));
        } else {
            c3Var = c3.UNINITIALIZED;
        }
        return new c(c3Var);
    }

    @Override // androidx.media3.exoplayer.source.q
    public final long a() {
        long j10 = Long.MAX_VALUE;
        for (androidx.media3.exoplayer.source.q qVar : (androidx.media3.exoplayer.source.q[]) this.f31409a) {
            long a10 = qVar.a();
            if (a10 != Long.MIN_VALUE) {
                j10 = Math.min(j10, a10);
            }
        }
        if (j10 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j10;
    }

    @Override // a6.h
    public final x5.a b() {
        Object obj = this.f31409a;
        if (((h6.a) ((List) obj).get(0)).c()) {
            return new x5.i((List) obj);
        }
        return new x5.h((List) obj);
    }

    @Override // yb.c1
    public final void c(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        ((s5) this.f31409a).D(str, i10, th2, bArr, map);
    }

    @Override // androidx.media3.exoplayer.source.q
    public final boolean e(long j10) {
        boolean z10;
        boolean z11;
        boolean z12 = false;
        do {
            long a10 = a();
            if (a10 == Long.MIN_VALUE) {
                break;
            }
            z10 = false;
            for (androidx.media3.exoplayer.source.q qVar : (androidx.media3.exoplayer.source.q[]) this.f31409a) {
                long a11 = qVar.a();
                if (a11 != Long.MIN_VALUE && a11 <= j10) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (a11 == a10 || z11) {
                    z10 |= qVar.e(j10);
                }
            }
            z12 |= z10;
        } while (z10);
        return z12;
    }

    @Override // androidx.media3.exoplayer.source.q
    public final boolean f() {
        for (androidx.media3.exoplayer.source.q qVar : (androidx.media3.exoplayer.source.q[]) this.f31409a) {
            if (qVar.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.q
    public final long g() {
        long j10 = Long.MAX_VALUE;
        for (androidx.media3.exoplayer.source.q qVar : (androidx.media3.exoplayer.source.q[]) this.f31409a) {
            long g4 = qVar.g();
            if (g4 != Long.MIN_VALUE) {
                j10 = Math.min(j10, g4);
            }
        }
        if (j10 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.q
    public final void h(long j10) {
        for (androidx.media3.exoplayer.source.q qVar : (androidx.media3.exoplayer.source.q[]) this.f31409a) {
            qVar.h(j10);
        }
    }

    @Override // a6.h
    public final List i() {
        return (List) this.f31409a;
    }

    @Override // a6.h
    public final boolean k() {
        Object obj = this.f31409a;
        if (((List) obj).size() != 1 || !((h6.a) ((List) obj).get(0)).c()) {
            return false;
        }
        return true;
    }
}
