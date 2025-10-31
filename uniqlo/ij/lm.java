package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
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

/* compiled from: FragmentMaintenanceModeBindingImpl.java */
/* loaded from: classes2.dex */
public final class lm extends km implements c.a {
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
    public lm(@NonNull View view, h1.f fVar) {
        super(fVar, view, r4, r5, (eu) r14[10], (TextView) r14[9], (TextView) r14[8], (ConstraintLayout) r14[1], (ProgressBar) r14[5], (TextView) r14[6], (ImageView) r14[7]);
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
        this.F.setTag(null);
        this.G.setTag(null);
        ((LinearLayout) b02[0]).setTag(null);
        ((ConstraintLayout) b02[2]).setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.P = new mj.c(this, 1);
        this.Q = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012f  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        int i11;
        boolean z10;
        String str;
        boolean z11;
        boolean z12;
        boolean z13;
        int i12;
        String str2;
        String str3;
        long j11;
        h1.o<String> oVar;
        int i13;
        long j12;
        boolean z14;
        boolean z15;
        long j13;
        boolean z16;
        String str4;
        h1.o<String> oVar2;
        h1.n nVar;
        h1.n nVar2;
        h1.n nVar3;
        a.b bVar;
        boolean z17;
        int i14;
        long j14;
        long j15;
        synchronized (this) {
            j10 = this.R;
            this.R = 0L;
        }
        Integer num = this.N;
        Integer num2 = this.M;
        dl.h hVar = this.L;
        if ((j10 & 1984) != 0) {
            i10 = h1.v.h0(num);
            i11 = h1.v.h0(num2);
        } else {
            i10 = 0;
            i11 = 0;
        }
        if ((2015 & j10) != 0) {
            long j16 = j10 & 1537;
            if (j16 != 0) {
                if (hVar != null) {
                    bVar = hVar.f29714f;
                } else {
                    bVar = null;
                }
                k0(0, bVar);
                if (bVar != null) {
                    z17 = bVar.f15069b;
                } else {
                    z17 = false;
                }
                if (j16 != 0) {
                    if (z17) {
                        j14 = j10 | 4096;
                        j15 = 65536;
                    } else {
                        j14 = j10 | 2048;
                        j15 = 32768;
                    }
                    j10 = j14 | j15;
                }
                Resources resources = this.J.getResources();
                if (z17) {
                    i14 = R.string.text_brighten;
                } else {
                    i14 = R.string.text_brighten_display;
                }
                str = resources.getString(i14);
                if (!z17) {
                    i13 = 8;
                    j12 = j10 & 1546;
                    if (j12 == 0) {
                        if (hVar != null) {
                            nVar3 = hVar.f12014y;
                        } else {
                            nVar3 = null;
                        }
                        k0(1, nVar3);
                        if (nVar3 != null) {
                            z14 = nVar3.f15069b;
                        } else {
                            z14 = false;
                        }
                        if (j12 != 0) {
                            if (z14) {
                                j10 |= 16384;
                            } else {
                                j10 |= 8192;
                            }
                        }
                    } else {
                        z14 = false;
                    }
                    if ((j10 & 1540) != 0) {
                        if (hVar != null) {
                            nVar2 = hVar.f12015z;
                        } else {
                            nVar2 = null;
                        }
                        k0(2, nVar2);
                        if (nVar2 != null) {
                            z15 = nVar2.f15069b;
                            if ((j10 & 1552) != 0) {
                                if (hVar != null) {
                                    nVar = hVar.f12013x;
                                } else {
                                    nVar = null;
                                }
                                k0(4, nVar);
                                if (nVar != null) {
                                    z16 = nVar.f15069b;
                                } else {
                                    z16 = false;
                                }
                                z13 = !z16;
                                j13 = 1984;
                            } else {
                                z13 = false;
                                j13 = 1984;
                                z16 = false;
                            }
                            if ((j10 & j13) != 0) {
                                if (hVar != null) {
                                    oVar2 = hVar.u;
                                } else {
                                    oVar2 = null;
                                }
                                k0(6, oVar2);
                                if (oVar2 != null) {
                                    str4 = oVar2.f15070b;
                                    str2 = str4;
                                    i12 = i13;
                                    z11 = z16;
                                    boolean z18 = z15;
                                    z12 = z14;
                                    z10 = z18;
                                }
                            }
                            str4 = null;
                            str2 = str4;
                            i12 = i13;
                            z11 = z16;
                            boolean z182 = z15;
                            z12 = z14;
                            z10 = z182;
                        }
                    }
                    z15 = false;
                    if ((j10 & 1552) != 0) {
                    }
                    if ((j10 & j13) != 0) {
                    }
                    str4 = null;
                    str2 = str4;
                    i12 = i13;
                    z11 = z16;
                    boolean z1822 = z15;
                    z12 = z14;
                    z10 = z1822;
                }
            } else {
                str = null;
            }
            i13 = 0;
            j12 = j10 & 1546;
            if (j12 == 0) {
            }
            if ((j10 & 1540) != 0) {
            }
            z15 = false;
            if ((j10 & 1552) != 0) {
            }
            if ((j10 & j13) != 0) {
            }
            str4 = null;
            str2 = str4;
            i12 = i13;
            z11 = z16;
            boolean z18222 = z15;
            z12 = z14;
            z10 = z18222;
        } else {
            z10 = false;
            str = null;
            z11 = false;
            z12 = false;
            z13 = false;
            i12 = 0;
            str2 = null;
        }
        if ((j10 & 16384) != 0) {
            if (hVar != null) {
                oVar = hVar.f12011v;
            } else {
                oVar = null;
            }
            k0(3, oVar);
            if (oVar != null) {
                str3 = oVar.f15070b;
                j11 = j10 & 1546;
                if (j11 == 0) {
                    if (!z12) {
                        str3 = this.G.getResources().getString(R.string.text_maintenance_description);
                    }
                } else {
                    str3 = null;
                }
                if ((j10 & 1984) != 0) {
                    lj.b.d(this.C, str2, i11, i10);
                }
                if ((j10 & 1600) != 0) {
                    lj.b.s(this.D, str2);
                }
                if ((j10 & 1024) != 0) {
                    this.F.setOnClickListener(this.Q);
                    this.H.setOnClickListener(this.P);
                }
                if ((j10 & 1540) != 0) {
                    lj.b.w(this.F, z10, null, null);
                }
                if (j11 != 0) {
                    lj.b.i(this.G, str3);
                }
                if ((1552 & j10) != 0) {
                    lj.b.w(this.H, z11, null, null);
                    lj.b.w(this.K, z13, null, null);
                }
                if ((j10 & 1537) != 0) {
                    this.I.setVisibility(i12);
                    i1.i.c(this.J, str);
                }
                this.E.D();
            }
        }
        str3 = null;
        j11 = j10 & 1546;
        if (j11 == 0) {
        }
        if ((j10 & 1984) != 0) {
        }
        if ((j10 & 1600) != 0) {
        }
        if ((j10 & 1024) != 0) {
        }
        if ((j10 & 1540) != 0) {
        }
        if (j11 != 0) {
        }
        if ((1552 & j10) != 0) {
        }
        if ((j10 & 1537) != 0) {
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
            this.R = 1024L;
        }
        this.E.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        boolean z11 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                dl.h hVar = this.L;
                if (hVar != null) {
                    z11 = true;
                }
                if (z11) {
                    hVar.A.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            return;
        }
        dl.h hVar2 = this.L;
        if (hVar2 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            a.b bVar = hVar2.f29714f;
            hVar2.f12009s.c(Boolean.valueOf(bVar.f15069b));
            if (bVar.f15069b) {
                hVar2.f29714f.s(false);
            } else {
                bVar.s(true);
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        switch (i10) {
            case 0:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 1;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 2;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 4;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 8;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 16;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 32;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 64;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // ij.km
    public final void n0(Integer num) {
        this.N = num;
        synchronized (this) {
            this.R |= 128;
        }
        o(12);
        f0();
    }

    @Override // ij.km
    public final void o0(Integer num) {
        this.M = num;
        synchronized (this) {
            this.R |= 256;
        }
        o(13);
        f0();
    }

    @Override // ij.km
    public final void p0(dl.h hVar) {
        this.L = hVar;
        synchronized (this) {
            this.R |= 512;
        }
        o(208);
        f0();
    }
}
