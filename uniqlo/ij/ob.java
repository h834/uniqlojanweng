package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellProductItemPldsBindingImpl.java */
/* loaded from: classes2.dex */
public final class ob extends nb implements c.a {
    public final mj.c L;
    public long M;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ob(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[5], (TextView) r0[3], (TextView) r0[2], (ConstraintLayout) r0[0], (RecyclerView) r0[1], (TextView) r0[4], (TextView) r0[6]);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, null);
        this.M = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0130 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0152  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        String str;
        boolean z13;
        boolean z14;
        String str2;
        boolean z15;
        long j11;
        long j12;
        boolean z16;
        boolean z17;
        long j13;
        boolean z18;
        boolean z19;
        long j14;
        Integer num;
        h1.n nVar;
        h1.n nVar2;
        h1.n nVar3;
        h1.n nVar4;
        h1.o<xl.t0> oVar;
        xl.t0 t0Var;
        h1.n nVar5;
        h1.o<String> oVar2;
        boolean z20;
        h1.n nVar6;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        Boolean bool = this.K;
        wl.i1 i1Var = this.J;
        if ((j10 & 2560) != 0) {
            z10 = h1.v.i0(bool);
        } else {
            z10 = false;
        }
        if ((3327 & j10) != 0) {
            if ((j10 & 3072) != 0 && i1Var != null) {
                z12 = i1Var.f34561i2;
            } else {
                z12 = false;
            }
            long j15 = j10 & 3243;
            if (j15 != 0) {
                if (i1Var != null) {
                    nVar6 = i1Var.T1;
                } else {
                    nVar6 = null;
                }
                k0(0, nVar6);
                if (nVar6 != null) {
                    z11 = nVar6.f15069b;
                } else {
                    z11 = false;
                }
                if (j15 != 0) {
                    j10 = z11 ? j10 | 524288 : j10 | 262144;
                }
            } else {
                z11 = false;
            }
            if ((j10 & 3076) != 0) {
                if (i1Var != null) {
                    oVar2 = i1Var.B4;
                } else {
                    oVar2 = null;
                }
                k0(2, oVar2);
                if (oVar2 != null) {
                    str = oVar2.f15070b;
                } else {
                    str = null;
                }
                if (str != null) {
                    z20 = str.isEmpty();
                } else {
                    z20 = false;
                }
                z13 = !z20;
            } else {
                str = null;
                z13 = false;
            }
            if ((j10 & 3088) != 0) {
                if (i1Var != null) {
                    nVar5 = i1Var.U1;
                } else {
                    nVar5 = null;
                }
                k0(4, nVar5);
                if (nVar5 != null) {
                    z14 = nVar5.f15069b;
                    if ((j10 & 3136) != 0) {
                        if (i1Var != null) {
                            oVar = i1Var.f34575l1;
                        } else {
                            oVar = null;
                        }
                        k0(6, oVar);
                        if (oVar != null) {
                            t0Var = oVar.f15070b;
                        } else {
                            t0Var = null;
                        }
                        if (t0Var != null) {
                            str2 = t0Var.f36116a;
                            if ((j10 & 262144) != 0) {
                                if (i1Var != null) {
                                    nVar4 = i1Var.g4;
                                } else {
                                    nVar4 = null;
                                }
                                k0(3, nVar4);
                                if (nVar4 != null) {
                                    z15 = nVar4.f15069b;
                                    j11 = j10 & 3243;
                                    if (j11 != 0) {
                                        if (z11) {
                                            z15 = true;
                                        }
                                        if (j11 != 0) {
                                            if (z15) {
                                                j10 |= 131072;
                                            } else {
                                                j10 |= 65536;
                                            }
                                        }
                                    } else {
                                        z15 = false;
                                    }
                                    j12 = j10 & 65536;
                                    if (j12 != 0) {
                                        if (i1Var != null) {
                                            nVar3 = i1Var.f34550f4;
                                        } else {
                                            nVar3 = null;
                                        }
                                        k0(7, nVar3);
                                        if (nVar3 != null) {
                                            z16 = nVar3.f15069b;
                                        } else {
                                            z16 = false;
                                        }
                                        if (j12 != 0) {
                                            if (z16) {
                                                j10 |= 8192;
                                            } else {
                                                j10 |= 4096;
                                            }
                                        }
                                    } else {
                                        z16 = false;
                                    }
                                    if ((j10 & 8192) != 0) {
                                        if (i1Var != null) {
                                            nVar2 = i1Var.f34526a4;
                                        } else {
                                            nVar2 = null;
                                        }
                                        k0(5, nVar2);
                                        if (nVar2 != null) {
                                            z17 = nVar2.f15069b;
                                            if ((j10 & 65536) != 0 || !z16) {
                                                z17 = false;
                                            }
                                            j13 = j10 & 3243;
                                            if (j13 == 0) {
                                                if (z15) {
                                                    z17 = true;
                                                }
                                                if (j13 != 0) {
                                                    if (z17) {
                                                        j10 |= 32768;
                                                    } else {
                                                        j10 |= 16384;
                                                    }
                                                }
                                            } else {
                                                z17 = false;
                                            }
                                            if ((16384 & j10) == 0) {
                                                if (i1Var != null) {
                                                    nVar = i1Var.P4;
                                                } else {
                                                    nVar = null;
                                                }
                                                z18 = true;
                                                k0(1, nVar);
                                                if (nVar != null) {
                                                    z19 = nVar.f15069b;
                                                    j14 = j10 & 3243;
                                                    if (j14 != 0) {
                                                        if (z17) {
                                                            z19 = z18;
                                                        }
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if ((3076 & j10) != 0) {
                                                        i1.i.c(this.C, str);
                                                        num = null;
                                                        lj.b.w(this.C, z13, null, null);
                                                    } else {
                                                        num = null;
                                                    }
                                                    if ((2560 & j10) != 0) {
                                                        lj.b.w(this.D, z10, num, num);
                                                        lj.b.w(this.E, z10, num, num);
                                                        lj.b.w(this.G, z10, num, num);
                                                        lj.b.w(this.H, z10, num, num);
                                                    }
                                                    if ((3136 & j10) != 0) {
                                                        i1.i.c(this.H, str2);
                                                    }
                                                    if ((j10 & 3072) != 0) {
                                                        this.I.setIncludeFontPadding(z12);
                                                    }
                                                    if ((j10 & 3088) != 0) {
                                                        i1.j.b(this.I, this.L, z14);
                                                    }
                                                    if (j14 != 0) {
                                                        lj.b.w(this.I, z19, null, null);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                z18 = true;
                                            }
                                            z19 = false;
                                            j14 = j10 & 3243;
                                            if (j14 != 0) {
                                            }
                                            if ((3076 & j10) != 0) {
                                            }
                                            if ((2560 & j10) != 0) {
                                            }
                                            if ((3136 & j10) != 0) {
                                            }
                                            if ((j10 & 3072) != 0) {
                                            }
                                            if ((j10 & 3088) != 0) {
                                            }
                                            if (j14 != 0) {
                                            }
                                        }
                                    }
                                    z17 = false;
                                    if ((j10 & 65536) != 0) {
                                    }
                                    z17 = false;
                                    j13 = j10 & 3243;
                                    if (j13 == 0) {
                                    }
                                    if ((16384 & j10) == 0) {
                                    }
                                    z19 = false;
                                    j14 = j10 & 3243;
                                    if (j14 != 0) {
                                    }
                                    if ((3076 & j10) != 0) {
                                    }
                                    if ((2560 & j10) != 0) {
                                    }
                                    if ((3136 & j10) != 0) {
                                    }
                                    if ((j10 & 3072) != 0) {
                                    }
                                    if ((j10 & 3088) != 0) {
                                    }
                                    if (j14 != 0) {
                                    }
                                }
                            }
                            z15 = false;
                            j11 = j10 & 3243;
                            if (j11 != 0) {
                            }
                            j12 = j10 & 65536;
                            if (j12 != 0) {
                            }
                            if ((j10 & 8192) != 0) {
                            }
                            z17 = false;
                            if ((j10 & 65536) != 0) {
                            }
                            z17 = false;
                            j13 = j10 & 3243;
                            if (j13 == 0) {
                            }
                            if ((16384 & j10) == 0) {
                            }
                            z19 = false;
                            j14 = j10 & 3243;
                            if (j14 != 0) {
                            }
                            if ((3076 & j10) != 0) {
                            }
                            if ((2560 & j10) != 0) {
                            }
                            if ((3136 & j10) != 0) {
                            }
                            if ((j10 & 3072) != 0) {
                            }
                            if ((j10 & 3088) != 0) {
                            }
                            if (j14 != 0) {
                            }
                        }
                    }
                }
            }
            z14 = false;
            if ((j10 & 3136) != 0) {
            }
        } else {
            z11 = false;
            z12 = false;
            str = null;
            z13 = false;
            z14 = false;
        }
        str2 = null;
        if ((j10 & 262144) != 0) {
        }
        z15 = false;
        j11 = j10 & 3243;
        if (j11 != 0) {
        }
        j12 = j10 & 65536;
        if (j12 != 0) {
        }
        if ((j10 & 8192) != 0) {
        }
        z17 = false;
        if ((j10 & 65536) != 0) {
        }
        z17 = false;
        j13 = j10 & 3243;
        if (j13 == 0) {
        }
        if ((16384 & j10) == 0) {
        }
        z19 = false;
        j14 = j10 & 3243;
        if (j14 != 0) {
        }
        if ((3076 & j10) != 0) {
        }
        if ((2560 & j10) != 0) {
        }
        if ((3136 & j10) != 0) {
        }
        if ((j10 & 3072) != 0) {
        }
        if ((j10 & 3088) != 0) {
        }
        if (j14 != 0) {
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
            this.M = 2048L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wl.i1 i1Var = this.J;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.f34593p0.c("");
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
                    this.M |= 1;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 2;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 8;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 16;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 32;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 64;
                }
                return true;
            case 7:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 128;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // ij.nb
    public final void n0(wl.i1 i1Var) {
        this.J = i1Var;
        synchronized (this) {
            this.M |= 1024;
        }
        o(207);
        f0();
    }

    @Override // ij.nb
    public final void o0(Boolean bool) {
        this.K = bool;
        synchronized (this) {
            this.M |= 512;
        }
        o(209);
        f0();
    }
}
