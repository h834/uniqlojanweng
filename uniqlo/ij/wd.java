package ij;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import sk.c;
import sk.c2;
import sk.u;
import xl.t;

/* compiled from: CellProductTitleItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class wd extends vd {
    public long G;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wd(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[2], (TextView) r0[1], (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.G = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        if (r15 == null) goto L26;
     */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        float f10;
        sk.c alignment;
        String str;
        String str2;
        sk.u headerType;
        boolean z10;
        int i10;
        String str3;
        int i11;
        sk.u uVar;
        boolean z11;
        float dimension;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        t.d dVar = this.F;
        long j13 = j10 & 9;
        float f11 = 0.0f;
        if (j13 != 0) {
            boolean i02 = h1.v.i0(null);
            if (j13 != 0) {
                if (i02) {
                    j12 = 32;
                } else {
                    j12 = 16;
                }
                j10 |= j12;
            }
            Resources resources = this.C.getResources();
            if (i02) {
                f10 = resources.getDimension(R.dimen.no_space);
            } else {
                f10 = resources.getDimension(R.dimen.l_spacing);
            }
        } else {
            f10 = 0.0f;
        }
        long j14 = j10 & 10;
        if (j14 != 0) {
            if (dVar != null) {
                str3 = dVar.f36099i;
                String str4 = dVar.f36102l;
                if (str4 != null) {
                    sk.u.Companion.getClass();
                    uVar = u.a.a(str4);
                }
                uVar = sk.u.Large;
                str = dVar.f36100j;
                String str5 = dVar.f36101k;
                if (str5 != null) {
                    sk.c2.Companion.getClass();
                    i11 = c2.a.a(str5);
                } else {
                    i11 = R.color.primary_black;
                }
                String str6 = dVar.f36103m;
                if (str6 != null) {
                    sk.c.Companion.getClass();
                    alignment = c.a.a(str6);
                } else {
                    alignment = sk.c.CENTER;
                }
            } else {
                alignment = null;
                str = null;
                str3 = null;
                i11 = 0;
                uVar = null;
            }
            if (str != null) {
                z11 = str.isEmpty();
            } else {
                z11 = false;
            }
            int color = j0.a.getColor(this.f15082e.getContext(), i11);
            z10 = !z11;
            if (j14 != 0) {
                if (z10) {
                    j11 = 128;
                } else {
                    j11 = 64;
                }
                j10 |= j11;
            }
            if (z10) {
                dimension = this.D.getResources().getDimension(R.dimen.s_spacing);
            } else {
                dimension = this.D.getResources().getDimension(R.dimen.no_space);
            }
            String str7 = str3;
            f11 = dimension;
            str2 = str7;
            sk.u uVar2 = uVar;
            i10 = color;
            headerType = uVar2;
        } else {
            alignment = null;
            str = null;
            str2 = null;
            headerType = null;
            z10 = false;
            i10 = 0;
        }
        if ((9 & j10) != 0) {
            i1.j.e(this.C, f10);
        }
        if ((j10 & 10) != 0) {
            lj.b.r(this.D, f11);
            i1.i.c(this.D, str);
            this.D.setTextColor(i10);
            lj.b.w(this.D, z10, null, null);
            TextView textView = this.E;
            Intrinsics.checkNotNullParameter(textView, "<this>");
            Intrinsics.checkNotNullParameter(alignment, "alignment");
            textView.setGravity(alignment.getGravity());
            TextView textView2 = this.E;
            Intrinsics.checkNotNullParameter(textView2, "<this>");
            Intrinsics.checkNotNullParameter(headerType, "headerType");
            textView2.setTextAppearance(headerType.getStyleRes());
            i1.i.c(this.E, str2);
            this.E.setTextColor(i10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.G = 8L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.vd
    public final void n0(t.d dVar) {
        this.F = dVar;
        synchronized (this) {
            this.G |= 2;
        }
        o(33);
        f0();
    }
}
