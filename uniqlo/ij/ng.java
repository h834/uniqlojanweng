package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.uniqlo.sg.catalogue.R;
import net.cachapa.expandablelayout.ExpandableLayout;

/* compiled from: CellStoreListFilterGroupBindingImpl.java */
/* loaded from: classes2.dex */
public final class ng extends mg {
    public static final SparseIntArray K;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.card_content, 5);
        sparseIntArray.put(R.id.title_border, 6);
        sparseIntArray.put(R.id.content, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ng(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, r10, r11);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, K);
        CardView cardView = (CardView) b02[0];
        h1.x xVar = new h1.x((ViewStub) b02[7]);
        TextView textView = (TextView) b02[3];
        TextView textView2 = (TextView) b02[2];
        LinearLayout linearLayout = (LinearLayout) b02[1];
        ExpandableLayout expandableLayout = (ExpandableLayout) b02[4];
        this.J = -1L;
        this.C.setTag(null);
        this.D.f15103d = this;
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00a2  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        String str;
        a1.d dVar;
        boolean z10;
        String str2;
        boolean z11;
        float f10;
        boolean z12;
        long j11;
        boolean z13;
        int i11;
        h1.n nVar;
        boolean z14;
        int i12;
        long j12;
        h1.o<String> oVar;
        h1.n nVar2;
        h1.o<String> oVar2;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        pm.o oVar3 = this.I;
        if ((175 & j10) != 0) {
            if ((j10 & 161) != 0) {
                if (oVar3 != null) {
                    oVar2 = oVar3.f27697q;
                } else {
                    oVar2 = null;
                }
                k0(0, oVar2);
                if (oVar2 != null) {
                    str = oVar2.f15070b;
                    if ((j10 & 160) == 0 && oVar3 != null) {
                        dVar = oVar3.f27702w;
                    } else {
                        dVar = null;
                    }
                    if ((j10 & 162) != 0) {
                        if (oVar3 != null) {
                            nVar2 = oVar3.f27699s;
                        } else {
                            nVar2 = null;
                        }
                        k0(1, nVar2);
                        if (nVar2 != null) {
                            z12 = nVar2.f15069b;
                            if ((j10 & 164) != 0) {
                                if (oVar3 != null) {
                                    oVar = oVar3.f27698r;
                                } else {
                                    oVar = null;
                                }
                                k0(2, oVar);
                                if (oVar != null) {
                                    str2 = oVar.f15070b;
                                    j11 = j10 & 168;
                                    if (j11 == 0) {
                                        if (oVar3 != null) {
                                            nVar = oVar3.f27700t;
                                        } else {
                                            nVar = null;
                                        }
                                        k0(3, nVar);
                                        if (nVar != null) {
                                            z14 = nVar.f15069b;
                                        } else {
                                            z14 = false;
                                        }
                                        if (j11 != 0) {
                                            if (z14) {
                                                j12 = 2048;
                                            } else {
                                                j12 = 1024;
                                            }
                                            j10 |= j12;
                                        }
                                        TextView textView = this.F;
                                        if (z14) {
                                            i12 = R.color.primary_black;
                                        } else {
                                            i12 = R.color.tertiary_gray_350;
                                        }
                                        z13 = z14;
                                        i11 = h1.v.I(textView, i12);
                                    } else {
                                        z13 = false;
                                        i11 = 0;
                                    }
                                    z10 = z13;
                                    i10 = i11;
                                    z11 = z12;
                                }
                            }
                            str2 = null;
                            j11 = j10 & 168;
                            if (j11 == 0) {
                            }
                            z10 = z13;
                            i10 = i11;
                            z11 = z12;
                        }
                    }
                    z12 = false;
                    if ((j10 & 164) != 0) {
                    }
                    str2 = null;
                    j11 = j10 & 168;
                    if (j11 == 0) {
                    }
                    z10 = z13;
                    i10 = i11;
                    z11 = z12;
                }
            }
            str = null;
            if ((j10 & 160) == 0) {
            }
            dVar = null;
            if ((j10 & 162) != 0) {
            }
            z12 = false;
            if ((j10 & 164) != 0) {
            }
            str2 = null;
            j11 = j10 & 168;
            if (j11 == 0) {
            }
            z10 = z13;
            i10 = i11;
            z11 = z12;
        } else {
            i10 = 0;
            str = null;
            dVar = null;
            z10 = false;
            str2 = null;
            z11 = false;
        }
        long j13 = j10 & 192;
        if (j13 != 0) {
            if (j13 != 0) {
                j10 |= 256;
            }
            f10 = this.C.getResources().getDimension(R.dimen.m_spacing);
        } else {
            f10 = 0.0f;
        }
        if ((192 & j10) != 0) {
            lj.b.n(this.C, f10);
        }
        if ((j10 & 164) != 0) {
            i1.i.c(this.E, str2);
        }
        if ((162 & j10) != 0) {
            lj.b.w(this.E, z11, null, null);
        }
        if ((161 & j10) != 0) {
            i1.i.c(this.F, str);
        }
        if ((168 & j10) != 0) {
            this.F.setTextColor(i10);
            this.G.setClickable(z10);
        }
        if ((j10 & 160) != 0) {
            this.H.setOnExpansionUpdateListener(dVar);
        }
        h1.v vVar = this.D.f15101b;
        if (vVar != null) {
            vVar.D();
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.J != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.J = 128L;
        }
        f0();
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
                        this.J |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.J |= 1;
        }
        return true;
    }

    @Override // ij.mg
    public final void n0(pm.o oVar) {
        this.I = oVar;
        synchronized (this) {
            this.J |= 32;
        }
        o(211);
        f0();
    }
}
