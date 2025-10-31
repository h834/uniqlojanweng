package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: FragmentStartupConsentBindingImpl.java */
/* loaded from: classes2.dex */
public final class ro extends qo implements c.a {
    public static final SparseIntArray Q;
    public final mj.c K;
    public final mj.c L;
    public final mj.c M;
    public final mj.c N;
    public final a O;
    public long P;

    /* compiled from: FragmentStartupConsentBindingImpl.java */
    /* loaded from: classes2.dex */
    public class a implements h1.h {
        public a() {
        }

        @Override // h1.h
        public final void a() {
            boolean z10;
            ro roVar = ro.this;
            boolean isChecked = roVar.C.isChecked();
            km.c cVar = roVar.I;
            boolean z11 = true;
            if (cVar != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h1.n nVar = cVar.f21467t;
                if (nVar == null) {
                    z11 = false;
                }
                if (z11) {
                    nVar.s(isChecked);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.uqLogo, 6);
        sparseIntArray.put(R.id.textWelcome, 7);
        sparseIntArray.put(R.id.textTitle, 8);
        sparseIntArray.put(R.id.textDescription, 9);
        sparseIntArray.put(R.id.contentLayout, 10);
        sparseIntArray.put(R.id.divider, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ro(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, (ImageView) r12[6]);
        Object[] b02 = h1.v.b0(fVar, view, 12, null, Q);
        CheckBox checkBox = (CheckBox) b02[3];
        Button button = (Button) b02[5];
        TextView textView = (TextView) b02[4];
        TextView textView2 = (TextView) b02[2];
        TextView textView3 = (TextView) b02[1];
        this.O = new a();
        this.P = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 3);
        this.L = new mj.c(this, 1);
        this.M = new mj.c(this, 4);
        this.N = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        h1.n nVar;
        h1.n nVar2;
        boolean z10;
        long j11;
        synchronized (this) {
            j10 = this.P;
            this.P = 0L;
        }
        km.c cVar = this.I;
        boolean z11 = false;
        if ((15 & j10) != 0) {
            long j12 = j10 & 13;
            if (j12 != 0) {
                if (cVar != null) {
                    nVar2 = cVar.u;
                } else {
                    nVar2 = null;
                }
                k0(0, nVar2);
                if (nVar2 != null) {
                    z10 = nVar2.f15069b;
                } else {
                    z10 = false;
                }
                if (j12 != 0) {
                    if (z10) {
                        j11 = 32;
                    } else {
                        j11 = 16;
                    }
                    j10 |= j11;
                }
                if (!z10) {
                    i10 = 8;
                    if ((j10 & 14) != 0) {
                        if (cVar != null) {
                            nVar = cVar.f21467t;
                        } else {
                            nVar = null;
                        }
                        k0(1, nVar);
                        if (nVar != null) {
                            z11 = nVar.f15069b;
                        }
                    }
                }
            }
            i10 = 0;
            if ((j10 & 14) != 0) {
            }
        } else {
            i10 = 0;
        }
        if ((14 & j10) != 0) {
            i1.e.a(this.C, z11);
        }
        if ((8 & j10) != 0) {
            this.C.setOnClickListener(this.K);
            i1.e.b(this.C, null, this.O);
            this.D.setOnClickListener(this.M);
            this.F.setOnClickListener(this.N);
            this.G.setOnClickListener(this.L);
        }
        if ((j10 & 13) != 0) {
            this.E.setVisibility(i10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.P != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.P = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        boolean z11 = true;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        km.c cVar = this.I;
                        if (cVar != null) {
                            z10 = true;
                        }
                        if (z10) {
                            h1.n nVar = cVar.u;
                            nVar.s(true ^ cVar.f21467t.f15069b);
                            if (!nVar.f15069b) {
                                cVar.f21464q.c(an.o1.f1589a);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                km.c cVar2 = this.I;
                if (cVar2 == null) {
                    z11 = false;
                }
                if (z11 && cVar2.f21467t.f15069b) {
                    cVar2.u.s(false);
                    return;
                }
                return;
            }
            km.c cVar3 = this.I;
            if (cVar3 != null) {
                z10 = true;
            }
            if (z10) {
                cVar3.f21466s.c(an.o1.f1589a);
                return;
            }
            return;
        }
        km.c cVar4 = this.I;
        if (cVar4 != null) {
            z10 = true;
        }
        if (z10) {
            cVar4.f21465r.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.P |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 1;
        }
        return true;
    }

    @Override // ij.qo
    public final void n0(km.c cVar) {
        this.I = cVar;
        synchronized (this) {
            this.P |= 4;
        }
        o(208);
        f0();
    }
}
