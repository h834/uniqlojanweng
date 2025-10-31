package ij;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.uniqlo.ja.catalogue.view.widget.QuantityView;
import com.uniqlo.sg.catalogue.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import mj.c;

/* compiled from: ViewQuantityBindingImpl.java */
/* loaded from: classes2.dex */
public final class rw extends qw implements c.a {
    public final mj.c H;
    public final mj.c I;
    public long J;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rw(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[3], (ImageView) r0[1], (TextView) r0[2], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.J = -1L;
        this.C.setTag(null);
        ((CardView) b02[0]).setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        this.I = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0189, code lost:
    
        if (r15 != false) goto L126;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017c  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        Integer num;
        int i10;
        int i11;
        String str;
        boolean z11;
        Drawable drawable;
        Drawable drawable2;
        boolean z12;
        long j11;
        long j12;
        boolean z13;
        long j13;
        String str2;
        h1.o<Integer> oVar;
        Integer num2;
        boolean z14;
        long j14;
        long j15;
        boolean z15;
        long j16;
        long j17;
        h1.o<Integer> oVar2;
        Integer num3;
        h1.o<Integer> oVar3;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        QuantityView quantityView = this.F;
        if ((31 & j10) != 0) {
            if (quantityView != null) {
                oVar3 = quantityView.getValue();
            } else {
                oVar3 = null;
            }
            k0(2, oVar3);
            if (oVar3 != null) {
                num = oVar3.f15070b;
            } else {
                num = null;
            }
            if (num != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((j10 & 30) != 0) {
                if (z10) {
                    j10 = j10 | 64 | 16384;
                } else {
                    j10 = j10 | 32 | 8192;
                }
            }
            if ((j10 & 29) != 0) {
                if (z10) {
                    j10 = j10 | 256 | 4096;
                } else {
                    j10 = j10 | 128 | 2048;
                }
            }
            if ((j10 & 28) != 0) {
                if (z10) {
                    j10 |= 1024;
                } else {
                    j10 |= 512;
                }
            }
        } else {
            z10 = false;
            num = null;
        }
        long j18 = j10 & 4352;
        if (j18 != 0) {
            if (quantityView != null) {
                oVar2 = quantityView.getMinLimit();
            } else {
                oVar2 = null;
            }
            k0(0, oVar2);
            if (oVar2 != null) {
                num3 = oVar2.f15070b;
            } else {
                num3 = null;
            }
            i10 = h1.v.h0(num3);
        } else {
            i10 = 0;
        }
        if ((j10 & 21824) != 0) {
            i11 = h1.v.h0(num);
            if ((1024 & j10) != 0) {
                str = String.valueOf(i11);
            } else {
                str = null;
            }
            if (j18 != 0) {
                if (i11 <= i10) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if ((j10 & 256) != 0) {
                    if (z15) {
                        j17 = 65536;
                    } else {
                        j17 = 32768;
                    }
                    j10 |= j17;
                }
                if ((j10 & 4096) != 0) {
                    if (z15) {
                        j16 = 262144;
                    } else {
                        j16 = 131072;
                    }
                    j10 |= j16;
                }
                if ((j10 & 256) != 0) {
                    Context context = this.E.getContext();
                    if (z15) {
                        drawable = j.a.a(context, R.drawable.ic_quantity_subtract_disabled);
                    } else {
                        drawable = j.a.a(context, R.drawable.ic_quantity_subtract);
                    }
                } else {
                    drawable = null;
                }
                if ((4096 & j10) != 0) {
                    z11 = !z15;
                } else {
                    z11 = false;
                }
                if ((j10 & 16448) == 0) {
                    if (quantityView != null) {
                        oVar = quantityView.getMaxLimit();
                    } else {
                        oVar = null;
                    }
                    k0(1, oVar);
                    if (oVar != null) {
                        num2 = oVar.f15070b;
                    } else {
                        num2 = null;
                    }
                    if (i11 >= h1.v.h0(num2)) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if ((j10 & 64) != 0) {
                        if (z14) {
                            j15 = 1048576;
                        } else {
                            j15 = 524288;
                        }
                        j10 |= j15;
                    }
                    if ((j10 & 16384) != 0) {
                        if (z14) {
                            j14 = 4194304;
                        } else {
                            j14 = 2097152;
                        }
                        j10 |= j14;
                    }
                    if ((j10 & 64) != 0) {
                        Context context2 = this.C.getContext();
                        if (z14) {
                            drawable2 = j.a.a(context2, R.drawable.ic_quantity_add_disabled);
                        } else {
                            drawable2 = j.a.a(context2, R.drawable.ic_quantity_add);
                        }
                    } else {
                        drawable2 = null;
                    }
                    if ((j10 & 16384) != 0) {
                        z12 = !z14;
                        j11 = j10 & 30;
                        if (j11 != 0) {
                            if (!z10) {
                                drawable2 = j.a.a(this.C.getContext(), R.drawable.ic_quantity_add_disabled);
                            }
                        } else {
                            drawable2 = null;
                        }
                        z12 = false;
                        j12 = 29 & j10;
                        if (j12 != 0) {
                            if (!z10) {
                                drawable = j.a.a(this.E.getContext(), R.drawable.ic_quantity_subtract_disabled);
                            }
                            if (z10) {
                                z13 = z11;
                                j13 = j10 & 28;
                                if (j13 == 0) {
                                    if (z10) {
                                        str2 = str;
                                    } else {
                                        str2 = "";
                                    }
                                } else {
                                    str2 = null;
                                }
                                if (j11 != 0) {
                                    this.C.setImageDrawable(drawable2);
                                    i1.j.b(this.C, this.I, z12);
                                }
                                if (j13 != 0) {
                                    i1.i.c(this.D, str2);
                                }
                                if (j12 == 0) {
                                    this.E.setImageDrawable(drawable);
                                    i1.j.b(this.E, this.H, z13);
                                    return;
                                }
                                return;
                            }
                        } else {
                            drawable = null;
                        }
                        z13 = false;
                        j13 = j10 & 28;
                        if (j13 == 0) {
                        }
                        if (j11 != 0) {
                        }
                        if (j13 != 0) {
                        }
                        if (j12 == 0) {
                        }
                    }
                } else {
                    drawable2 = null;
                }
                z12 = false;
                j11 = j10 & 30;
                if (j11 != 0) {
                }
                z12 = false;
                j12 = 29 & j10;
                if (j12 != 0) {
                }
                z13 = false;
                j13 = j10 & 28;
                if (j13 == 0) {
                }
                if (j11 != 0) {
                }
                if (j13 != 0) {
                }
                if (j12 == 0) {
                }
            }
        } else {
            i11 = 0;
            str = null;
        }
        z11 = false;
        drawable = null;
        if ((j10 & 16448) == 0) {
        }
        z12 = false;
        j11 = j10 & 30;
        if (j11 != 0) {
        }
        z12 = false;
        j12 = 29 & j10;
        if (j12 != 0) {
        }
        z13 = false;
        j13 = j10 & 28;
        if (j13 == 0) {
        }
        if (j11 != 0) {
        }
        if (j13 != 0) {
        }
        if (j12 == 0) {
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
            this.J = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        Integer num = null;
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                QuantityView quantityView = this.F;
                if (quantityView != null) {
                    z10 = true;
                }
                if (z10) {
                    h1.o<Integer> oVar = quantityView.f11126a;
                    Integer num2 = oVar.f15070b;
                    if (num2 != null) {
                        num = Integer.valueOf(num2.intValue() + 1);
                        int intValue = num.intValue();
                        Function1<? super Integer, Unit> function1 = quantityView.f11129d;
                        if (function1 != null) {
                            function1.invoke(Integer.valueOf(intValue));
                        }
                    }
                    oVar.s(num);
                    return;
                }
                return;
            }
            return;
        }
        QuantityView quantityView2 = this.F;
        if (quantityView2 != null) {
            z10 = true;
        }
        if (z10) {
            h1.o<Integer> oVar2 = quantityView2.f11126a;
            if (oVar2.f15070b != null) {
                num = Integer.valueOf(r1.intValue() - 1);
                int intValue2 = num.intValue();
                Function1<? super Integer, Unit> function12 = quantityView2.f11129d;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(intValue2));
                }
            }
            oVar2.s(num);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return false;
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

    @Override // ij.qw
    public final void n0(QuantityView quantityView) {
        this.F = quantityView;
        synchronized (this) {
            this.J |= 8;
        }
        o(151);
        f0();
    }
}
