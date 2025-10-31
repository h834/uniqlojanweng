package ij;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: ViewStoreListProductBindingImpl.java */
/* loaded from: classes2.dex */
public final class ny extends my implements c.a {
    public final mj.c J;
    public long K;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ny(@NonNull View view, h1.f fVar) {
        super(fVar, view, (Button) r0[5], (TextView) r0[2], (TextView) r0[3], (ImageView) r0[1], (TextView) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, null);
        this.K = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00e9  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        long j11;
        String str;
        boolean z10;
        boolean z11;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z12;
        h1.o<String> oVar;
        h1.o<String> oVar2;
        String str6;
        h1.o<Boolean> oVar3;
        Boolean bool;
        h1.o<Boolean> oVar4;
        Boolean bool2;
        h1.o<String> oVar5;
        h1.o<String> oVar6;
        long j12;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        String str7 = this.I;
        sm.d dVar = this.H;
        long j13 = j10 & 576;
        if (j13 != 0) {
            boolean i02 = h1.v.i0(null);
            if (j13 != 0) {
                if (i02) {
                    j12 = 2048;
                } else {
                    j12 = 1024;
                }
                j10 |= j12;
            }
            if (i02) {
                i10 = 8;
                j11 = 640 & j10;
                if ((831 & j10) == 0) {
                    if ((j10 & 769) != 0) {
                        if (dVar != null) {
                            oVar6 = dVar.f31164w;
                        } else {
                            oVar6 = null;
                        }
                        k0(0, oVar6);
                        if (oVar6 != null) {
                            str3 = oVar6.f15070b;
                            if ((j10 & 770) != 0) {
                                if (dVar != null) {
                                    oVar5 = dVar.u;
                                } else {
                                    oVar5 = null;
                                }
                                k0(1, oVar5);
                                if (oVar5 != null) {
                                    str5 = oVar5.f15070b;
                                    if ((j10 & 772) != 0) {
                                        if (dVar != null) {
                                            oVar4 = dVar.f31167z;
                                        } else {
                                            oVar4 = null;
                                        }
                                        k0(2, oVar4);
                                        if (oVar4 != null) {
                                            bool2 = oVar4.f15070b;
                                        } else {
                                            bool2 = null;
                                        }
                                        z12 = h1.v.i0(bool2);
                                    } else {
                                        z12 = false;
                                    }
                                    if ((j10 & 776) != 0) {
                                        if (dVar != null) {
                                            oVar3 = dVar.A;
                                        } else {
                                            oVar3 = null;
                                        }
                                        k0(3, oVar3);
                                        if (oVar3 != null) {
                                            bool = oVar3.f15070b;
                                        } else {
                                            bool = null;
                                        }
                                        z10 = h1.v.i0(bool);
                                    } else {
                                        z10 = false;
                                    }
                                    if ((j10 & 784) != 0) {
                                        if (dVar != null) {
                                            oVar2 = dVar.f31165x;
                                        } else {
                                            oVar2 = null;
                                        }
                                        k0(4, oVar2);
                                        if (oVar2 != null) {
                                            str6 = oVar2.f15070b;
                                        } else {
                                            str6 = null;
                                        }
                                        str = this.G.getResources().getString(R.string.text_length_no_colon) + ' ' + str6;
                                    } else {
                                        str = null;
                                    }
                                    if ((j10 & 800) != 0) {
                                        if (dVar != null) {
                                            oVar = dVar.f31163v;
                                        } else {
                                            oVar = null;
                                        }
                                        k0(5, oVar);
                                        if (oVar != null) {
                                            str2 = oVar.f15070b;
                                            str4 = str5;
                                            z11 = z12;
                                        }
                                    }
                                    str2 = null;
                                    str4 = str5;
                                    z11 = z12;
                                }
                            }
                            str5 = null;
                            if ((j10 & 772) != 0) {
                            }
                            if ((j10 & 776) != 0) {
                            }
                            if ((j10 & 784) != 0) {
                            }
                            if ((j10 & 800) != 0) {
                            }
                            str2 = null;
                            str4 = str5;
                            z11 = z12;
                        }
                    }
                    str3 = null;
                    if ((j10 & 770) != 0) {
                    }
                    str5 = null;
                    if ((j10 & 772) != 0) {
                    }
                    if ((j10 & 776) != 0) {
                    }
                    if ((j10 & 784) != 0) {
                    }
                    if ((j10 & 800) != 0) {
                    }
                    str2 = null;
                    str4 = str5;
                    z11 = z12;
                } else {
                    str = null;
                    z10 = false;
                    z11 = false;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                }
                if ((512 & j10) != 0) {
                    this.C.setOnClickListener(this.J);
                }
                if ((576 & j10) != 0) {
                    this.C.setVisibility(i10);
                }
                if ((j10 & 800) != 0) {
                    i1.i.c(this.D, str2);
                }
                if ((j10 & 769) != 0) {
                    i1.i.c(this.E, str3);
                }
                if ((j10 & 772) != 0) {
                    lj.b.m(this.E, z11);
                }
                if (j11 != 0) {
                    lj.b.j(this.F, str7);
                }
                if ((j10 & 770) != 0) {
                    lj.b.l(this.F, str4, false, null, false, false, null);
                }
                if ((784 & j10) != 0) {
                    i1.i.c(this.G, str);
                }
                if ((j10 & 776) == 0) {
                    lj.b.m(this.G, z10);
                    return;
                }
                return;
            }
        }
        i10 = 0;
        j11 = 640 & j10;
        if ((831 & j10) == 0) {
        }
        if ((512 & j10) != 0) {
        }
        if ((576 & j10) != 0) {
        }
        if ((j10 & 800) != 0) {
        }
        if ((j10 & 769) != 0) {
        }
        if ((j10 & 772) != 0) {
        }
        if (j11 != 0) {
        }
        if ((j10 & 770) != 0) {
        }
        if ((784 & j10) != 0) {
        }
        if ((j10 & 776) == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 512L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        sm.d dVar = this.H;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            hj.j jVar = dVar.f31159q;
            tm.a aVar = dVar.B;
            if (aVar != null) {
                hj.j.t(jVar, "find_in_store", "click_change_color_size", aVar.f31771a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                dVar.f31162t.c(an.o1.f1589a);
            } else {
                Intrinsics.k("storeProduct");
                throw null;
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
                            if (i10 != 5) {
                                return false;
                            }
                            if (i11 != 0) {
                                return false;
                            }
                            synchronized (this) {
                                this.K |= 32;
                            }
                            return true;
                        }
                        if (i11 != 0) {
                            return false;
                        }
                        synchronized (this) {
                            this.K |= 16;
                        }
                        return true;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.K |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.K |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 1;
        }
        return true;
    }

    @Override // ij.my
    public final void n0(String str) {
        this.I = str;
        synchronized (this) {
            this.K |= 128;
        }
        o(67);
        f0();
    }

    @Override // ij.my
    public final void o0(sm.d dVar) {
        this.H = dVar;
        synchronized (this) {
            this.K |= 256;
        }
        o(148);
        f0();
    }
}
