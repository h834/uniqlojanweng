package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellProductItemStoreSelectBindingImpl.java */
/* loaded from: classes2.dex */
public final class kc extends jc implements c.a {
    public static final SparseIntArray J;

    @NonNull
    public final ConstraintLayout G;
    public final mj.c H;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.store_inventory_section_header, 5);
        sparseIntArray.put(R.id.divider3, 6);
        sparseIntArray.put(R.id.divider2, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kc(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, (TextView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, J);
        View view2 = (View) b02[3];
        TextView textView = (TextView) b02[4];
        this.I = -1L;
        this.C.setTag(null);
        ((FrameLayout) b02[0]).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        this.G = constraintLayout;
        constraintLayout.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        int i10;
        boolean z10;
        h1.n nVar;
        boolean z11;
        long j11;
        long j12;
        h1.n nVar2;
        boolean z12;
        int i11;
        long j13;
        long j14;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        wl.i1 i1Var = this.F;
        boolean z13 = false;
        int i12 = 0;
        z13 = false;
        if ((15 & j10) != 0) {
            long j15 = j10 & 13;
            if (j15 != 0) {
                if (i1Var != null) {
                    nVar2 = i1Var.f34633x2;
                } else {
                    nVar2 = null;
                }
                k0(0, nVar2);
                if (nVar2 != null) {
                    z12 = nVar2.f15069b;
                } else {
                    z12 = false;
                }
                z10 = !z12;
                if (j15 != 0) {
                    if (z10) {
                        j13 = j10 | 32;
                        j14 = 128;
                    } else {
                        j13 = j10 | 16;
                        j14 = 64;
                    }
                    j10 = j13 | j14;
                }
                Resources resources = this.E.getResources();
                if (z10) {
                    i11 = R.string.text_check_store_inventory_message_01;
                } else {
                    i11 = R.string.text_store_inventory_purhcase_unavailable_online_only_product;
                }
                str = resources.getString(i11);
            } else {
                str = null;
                z10 = false;
            }
            long j16 = j10 & 14;
            if (j16 != 0) {
                if (i1Var != null) {
                    nVar = i1Var.Y0;
                } else {
                    nVar = null;
                }
                k0(1, nVar);
                if (nVar != null) {
                    z11 = nVar.f15069b;
                } else {
                    z11 = false;
                }
                if (j16 != 0) {
                    if (z11) {
                        j11 = j10 | 512;
                        j12 = 2048;
                    } else {
                        j11 = j10 | 256;
                        j12 = 1024;
                    }
                    j10 = j11 | j12;
                }
                if (z11) {
                    i12 = 8;
                }
                int i13 = i12;
                z13 = z11;
                i10 = i13;
            } else {
                i10 = 0;
            }
        } else {
            str = null;
            i10 = 0;
            z10 = false;
        }
        if ((14 & j10) != 0) {
            lj.b.w(this.C, z13, null, null);
            this.G.setVisibility(i10);
        }
        if ((8 & j10) != 0) {
            this.D.setOnClickListener(this.H);
        }
        if ((j10 & 13) != 0) {
            lj.b.w(this.D, z10, null, null);
            i1.i.c(this.E, str);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wl.i1 i1Var = this.F;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.Z.c(an.o1.f1589a);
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
                this.I |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 1;
        }
        return true;
    }

    @Override // ij.jc
    public final void n0(wl.i1 i1Var) {
        this.F = i1Var;
        synchronized (this) {
            this.I |= 4;
        }
        o(149);
        f0();
    }
}
