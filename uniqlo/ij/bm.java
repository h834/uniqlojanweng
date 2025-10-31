package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import mj.c;
import rj.a;

/* compiled from: FragmentForceUpdateBindingImpl.java */
/* loaded from: classes2.dex */
public final class bm extends am implements c.a {
    public static final v.f S;
    public static final SparseIntArray T;
    public final mj.c P;
    public final mj.c Q;
    public long R;

    static {
        v.f fVar = new v.f(12);
        S = fVar;
        fVar.a(2, new int[]{10}, new int[]{R.layout.view_app_icon}, new String[]{"view_app_icon"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        T = sparseIntArray;
        sparseIntArray.put(R.id.cardView, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bm(@NonNull View view, h1.f fVar) {
        super(fVar, view, r4, r5, (eu) r14[10], (ConstraintLayout) r14[1], (ProgressBar) r14[5], (TextView) r14[6], (TextView) r14[8], (Button) r14[9], (ImageView) r14[7]);
        Object[] b02 = h1.v.b0(fVar, view, 12, S, T);
        ImageView imageView = (ImageView) b02[3];
        TextView textView = (TextView) b02[4];
        this.R = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        eu euVar = this.E;
        if (euVar != null) {
            euVar.f15088s = this;
        }
        ((LinearLayout) b02[0]).setTag(null);
        ((ConstraintLayout) b02[2]).setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.P = new mj.c(this, 1);
        this.Q = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a9  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        int i11;
        String str;
        String str2;
        boolean z10;
        int i12;
        boolean z11;
        String str3;
        int i13;
        String str4;
        boolean z12;
        h1.o<String> oVar;
        h1.n nVar;
        h1.o<String> oVar2;
        a.b bVar;
        boolean z13;
        int i14;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.R;
            this.R = 0L;
        }
        Integer num = this.N;
        Integer num2 = this.M;
        qk.h hVar = this.L;
        if ((j10 & 496) != 0) {
            i10 = h1.v.h0(num);
            i11 = h1.v.h0(num2);
        } else {
            i10 = 0;
            i11 = 0;
        }
        if ((503 & j10) != 0) {
            long j13 = j10 & 385;
            if (j13 != 0) {
                if (hVar != null) {
                    bVar = hVar.f29714f;
                } else {
                    bVar = null;
                }
                k0(0, bVar);
                if (bVar != null) {
                    z13 = bVar.f15069b;
                } else {
                    z13 = false;
                }
                if (j13 != 0) {
                    if (z13) {
                        j11 = j10 | 1024;
                        j12 = 4096;
                    } else {
                        j11 = j10 | 512;
                        j12 = 2048;
                    }
                    j10 = j11 | j12;
                }
                Resources resources = this.H.getResources();
                if (z13) {
                    i14 = R.string.text_brighten;
                } else {
                    i14 = R.string.text_brighten_display;
                }
                str2 = resources.getString(i14);
                if (!z13) {
                    i13 = 4;
                    if ((j10 & 386) != 0) {
                        if (hVar != null) {
                            oVar2 = hVar.f28524x;
                        } else {
                            oVar2 = null;
                        }
                        k0(1, oVar2);
                        if (oVar2 != null) {
                            str4 = oVar2.f15070b;
                            if ((j10 & 388) != 0) {
                                if (hVar != null) {
                                    nVar = hVar.f28523w;
                                } else {
                                    nVar = null;
                                }
                                k0(2, nVar);
                                if (nVar != null) {
                                    z12 = nVar.f15069b;
                                } else {
                                    z12 = false;
                                }
                                z11 = !z12;
                            } else {
                                z11 = false;
                                z12 = false;
                            }
                            if ((j10 & 496) != 0) {
                                if (hVar != null) {
                                    oVar = hVar.f28522v;
                                } else {
                                    oVar = null;
                                }
                                k0(4, oVar);
                                if (oVar != null) {
                                    str = oVar.f15070b;
                                    str3 = str4;
                                    i12 = i13;
                                    z10 = z12;
                                }
                            }
                            str3 = str4;
                            str = null;
                            i12 = i13;
                            z10 = z12;
                        }
                    }
                    str4 = null;
                    if ((j10 & 388) != 0) {
                    }
                    if ((j10 & 496) != 0) {
                    }
                    str3 = str4;
                    str = null;
                    i12 = i13;
                    z10 = z12;
                }
            } else {
                str2 = null;
            }
            i13 = 0;
            if ((j10 & 386) != 0) {
            }
            str4 = null;
            if ((j10 & 388) != 0) {
            }
            if ((j10 & 496) != 0) {
            }
            str3 = str4;
            str = null;
            i12 = i13;
            z10 = z12;
        } else {
            str = null;
            str2 = null;
            z10 = false;
            i12 = 0;
            z11 = false;
            str3 = null;
        }
        if ((496 & j10) != 0) {
            lj.b.d(this.C, str, i11, i10);
        }
        if ((400 & j10) != 0) {
            lj.b.s(this.D, str);
        }
        if ((256 & j10) != 0) {
            this.F.setOnClickListener(this.P);
            this.J.setOnClickListener(this.Q);
        }
        if ((j10 & 388) != 0) {
            lj.b.w(this.F, z10, null, null);
            lj.b.w(this.K, z11, null, null);
        }
        if ((j10 & 385) != 0) {
            this.G.setVisibility(i12);
            i1.i.c(this.H, str2);
        }
        if ((j10 & 386) != 0) {
            lj.b.i(this.I, str3);
        }
        this.E.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.R != 0) {
                return true;
            }
            if (this.E.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.R = 256L;
        }
        this.E.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        String str;
        boolean z11 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                qk.h hVar = this.L;
                if (hVar != null) {
                    z11 = true;
                }
                if (z11 && (str = hVar.f28525y) != null) {
                    hVar.f28521t.c(str);
                    return;
                }
                return;
            }
            return;
        }
        qk.h hVar2 = this.L;
        if (hVar2 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            a.b bVar = hVar2.f29714f;
            hVar2.f28520s.c(Boolean.valueOf(bVar.f15069b));
            if (bVar.f15069b) {
                hVar2.f29714f.s(false);
            } else {
                bVar.s(true);
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            return false;
                        }
                        if (i11 != 0) {
                            return false;
                        }
                        synchronized (this) {
                            this.R |= 16;
                        }
                        return true;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.R |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.R |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.R |= 1;
        }
        return true;
    }

    @Override // ij.am
    public final void n0(Integer num) {
        this.N = num;
        synchronized (this) {
            this.R |= 32;
        }
        o(12);
        f0();
    }

    @Override // ij.am
    public final void o0(Integer num) {
        this.M = num;
        synchronized (this) {
            this.R |= 64;
        }
        o(13);
        f0();
    }

    @Override // ij.am
    public final void p0(qk.h hVar) {
        this.L = hVar;
        synchronized (this) {
            this.R |= 128;
        }
        o(208);
        f0();
    }
}
