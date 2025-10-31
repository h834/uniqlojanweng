package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: DialogCartAddedCompleteBottomSheetBindingImpl.java */
/* loaded from: classes2.dex */
public final class cj extends bj implements c.a {
    public static final SparseIntArray N;
    public final mj.c K;
    public final mj.c L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.title, 6);
        sparseIntArray.put(R.id.content_layout, 7);
        sparseIntArray.put(R.id.total_title, 8);
        sparseIntArray.put(R.id.message1, 9);
        sparseIntArray.put(R.id.message2, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cj(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, r10);
        Object[] b02 = h1.v.b0(fVar, view, 11, null, N);
        Button button = (Button) b02[5];
        Button button2 = (Button) b02[4];
        TextView textView = (TextView) b02[1];
        PriceView priceView = (PriceView) b02[3];
        TextView textView2 = (TextView) b02[2];
        this.M = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 1);
        this.L = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a3  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        String str;
        String str2;
        Float f10;
        String str3;
        String str4;
        Float f11;
        h1.o<String> oVar;
        String str5;
        h1.o<String> oVar2;
        h1.o<Float> oVar3;
        h1.o<String> oVar4;
        String str6;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        wl.i1 i1Var = this.I;
        wl.m mVar = this.H;
        long j11 = 118 & j10;
        if (j11 != 0 && i1Var != null) {
            z10 = i1Var.N0;
        } else {
            z10 = false;
        }
        if ((127 & j10) != 0) {
            if ((j10 & 97) != 0) {
                if (mVar != null) {
                    oVar4 = mVar.f34744i;
                } else {
                    oVar4 = null;
                }
                k0(0, oVar4);
                if (oVar4 != null) {
                    str6 = oVar4.f15070b;
                } else {
                    str6 = null;
                }
                str2 = this.G.getResources().getString(R.string.text_added_items, str6);
            } else {
                str2 = null;
            }
            if (j11 != 0) {
                if (mVar != null) {
                    oVar2 = mVar.f34746q;
                    oVar3 = mVar.f34745p;
                } else {
                    oVar2 = null;
                    oVar3 = null;
                }
                k0(1, oVar2);
                k0(2, oVar3);
                if (oVar2 != null) {
                    str4 = oVar2.f15070b;
                } else {
                    str4 = null;
                }
                if (oVar3 != null) {
                    f11 = oVar3.f15070b;
                    if ((j10 & 104) == 0) {
                        if (mVar != null) {
                            oVar = mVar.f34743f;
                        } else {
                            oVar = null;
                        }
                        k0(3, oVar);
                        if (oVar != null) {
                            str5 = oVar.f15070b;
                        } else {
                            str5 = null;
                        }
                        str = this.E.getResources().getString(R.string.text_store_inventory_purchase_add_to_cart_complete_receive_store, str5);
                        str3 = str4;
                        f10 = f11;
                    } else {
                        str3 = str4;
                        f10 = f11;
                        str = null;
                    }
                }
            } else {
                str4 = null;
            }
            f11 = null;
            if ((j10 & 104) == 0) {
            }
        } else {
            str = null;
            str2 = null;
            f10 = null;
            str3 = null;
        }
        if ((64 & j10) != 0) {
            this.C.setOnClickListener(this.L);
            this.D.setOnClickListener(this.K);
            PriceView priceView = this.F;
            PriceView.e(priceView, Integer.valueOf(h1.v.I(priceView, R.color.primary_black)), null, null);
        }
        if ((104 & j10) != 0) {
            i1.i.c(this.E, str);
        }
        if (j11 != 0) {
            PriceView.g(this.F, f10, str3, false, Boolean.valueOf(z10), null, null, false, false);
        }
        if ((j10 & 97) != 0) {
            i1.i.c(this.G, str2);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.M != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.M = 64L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                wl.m mVar = this.H;
                if (mVar != null) {
                    z10 = true;
                }
                if (z10) {
                    mVar.f34742e.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            return;
        }
        wl.m mVar2 = this.H;
        if (mVar2 != null) {
            z10 = true;
        }
        if (z10) {
            mVar2.f34741d.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return false;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.M |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.M |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 1;
        }
        return true;
    }

    @Override // ij.bj
    public final void n0(wl.i1 i1Var) {
        this.I = i1Var;
        synchronized (this) {
            this.M |= 16;
        }
        o(148);
        f0();
    }

    @Override // ij.bj
    public final void o0(wl.m mVar) {
        this.H = mVar;
        synchronized (this) {
            this.M |= 32;
        }
        o(207);
        f0();
    }
}
