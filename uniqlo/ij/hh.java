package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellStoreSelectionProductBindingImpl.java */
/* loaded from: classes2.dex */
public final class hh extends gh {
    public static final SparseIntArray I;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.product_title, 5);
        sparseIntArray.put(R.id.divider, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hh(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, I);
        TextView textView = (TextView) b02[3];
        ImageView imageView = (ImageView) b02[1];
        TextView textView2 = (TextView) b02[2];
        TextView textView3 = (TextView) b02[4];
        this.H = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00b0  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        String str2;
        String str3;
        String str4;
        boolean z10;
        boolean z11;
        String str5;
        h1.o<String> oVar;
        h1.o<Boolean> oVar2;
        Boolean bool;
        h1.o<Boolean> oVar3;
        Boolean bool2;
        h1.o<String> oVar4;
        h1.o<String> oVar5;
        h1.o<String> oVar6;
        String str6;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        sm.d dVar = this.G;
        String str7 = null;
        if ((255 & j10) != 0) {
            if ((j10 & 193) != 0) {
                if (dVar != null) {
                    oVar6 = dVar.f31164w;
                } else {
                    oVar6 = null;
                }
                k0(0, oVar6);
                if (oVar6 != null) {
                    str6 = oVar6.f15070b;
                } else {
                    str6 = null;
                }
                str2 = this.F.getResources().getString(R.string.text_size) + ':' + str6;
            } else {
                str2 = null;
            }
            if ((j10 & 194) != 0) {
                if (dVar != null) {
                    oVar5 = dVar.u;
                } else {
                    oVar5 = null;
                }
                k0(1, oVar5);
                if (oVar5 != null) {
                    str5 = oVar5.f15070b;
                    if ((j10 & 196) != 0) {
                        if (dVar != null) {
                            oVar4 = dVar.f31166y;
                        } else {
                            oVar4 = null;
                        }
                        k0(2, oVar4);
                        if (oVar4 != null) {
                            str3 = oVar4.f15070b;
                            if ((j10 & 200) != 0) {
                                if (dVar != null) {
                                    oVar3 = dVar.f31167z;
                                } else {
                                    oVar3 = null;
                                }
                                k0(3, oVar3);
                                if (oVar3 != null) {
                                    bool2 = oVar3.f15070b;
                                } else {
                                    bool2 = null;
                                }
                                z10 = h1.v.i0(bool2);
                            } else {
                                z10 = false;
                            }
                            if ((j10 & 208) != 0) {
                                if (dVar != null) {
                                    oVar2 = dVar.f31167z;
                                } else {
                                    oVar2 = null;
                                }
                                k0(4, oVar2);
                                if (oVar2 != null) {
                                    bool = oVar2.f15070b;
                                } else {
                                    bool = null;
                                }
                                z11 = h1.v.i0(bool);
                            } else {
                                z11 = false;
                            }
                            if ((j10 & 224) != 0) {
                                if (dVar != null) {
                                    oVar = dVar.f31163v;
                                } else {
                                    oVar = null;
                                }
                                k0(5, oVar);
                                if (oVar != null) {
                                    str7 = oVar.f15070b;
                                }
                                str7 = this.C.getResources().getString(R.string.text_color) + ':' + str7;
                            }
                            str4 = str5;
                            str = str7;
                        }
                    }
                    str3 = null;
                    if ((j10 & 200) != 0) {
                    }
                    if ((j10 & 208) != 0) {
                    }
                    if ((j10 & 224) != 0) {
                    }
                    str4 = str5;
                    str = str7;
                }
            }
            str5 = null;
            if ((j10 & 196) != 0) {
            }
            str3 = null;
            if ((j10 & 200) != 0) {
            }
            if ((j10 & 208) != 0) {
            }
            if ((j10 & 224) != 0) {
            }
            str4 = str5;
            str = str7;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            z10 = false;
            z11 = false;
        }
        if ((j10 & 224) != 0) {
            i1.i.c(this.C, str);
        }
        if ((208 & j10) != 0) {
            lj.b.m(this.C, z11);
        }
        if ((j10 & 194) != 0) {
            lj.b.l(this.D, str4, false, null, false, false, null);
        }
        if ((196 & j10) != 0) {
            i1.i.c(this.E, str3);
        }
        if ((193 & j10) != 0) {
            i1.i.c(this.F, str2);
        }
        if ((j10 & 200) != 0) {
            lj.b.m(this.F, z10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 128L;
        }
        f0();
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
                                this.H |= 32;
                            }
                            return true;
                        }
                        if (i11 != 0) {
                            return false;
                        }
                        synchronized (this) {
                            this.H |= 16;
                        }
                        return true;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.H |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 1;
        }
        return true;
    }

    @Override // ij.gh
    public final void n0(sm.d dVar) {
        this.G = dVar;
        synchronized (this) {
            this.H |= 64;
        }
        o(148);
        f0();
    }
}
