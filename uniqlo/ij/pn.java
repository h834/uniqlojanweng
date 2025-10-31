package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.mobile.product.ProductImageViewPager;
import com.uniqlo.ja.catalogue.view.widget.InfinitePagerTabLayout;
import com.uniqlo.ja.catalogue.view.widget.VerticalFlingLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: FragmentProductImageBindingImpl.java */
/* loaded from: classes2.dex */
public final class pn extends on implements c.a {
    public final mj.c M;
    public long N;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pn(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[4], (VerticalFlingLayout) r0[0], (ProductImageViewPager) r0[1], (InfinitePagerTabLayout) r0[3], (ImageView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, null);
        this.N = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.M = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        float f10;
        h1.l items;
        boolean z10;
        boolean z11;
        h1.n nVar;
        h1.n nVar2;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        String str = this.K;
        Integer num = this.H;
        Integer num2 = this.I;
        yl.a aVar = this.J;
        long j11 = 136 & j10;
        long j12 = 144 & j10;
        if (j12 != 0) {
            i10 = h1.v.h0(num);
        } else {
            i10 = 0;
        }
        long j13 = 160 & j10;
        if (j13 != 0) {
            f10 = this.F.getResources().getDimension(R.dimen.m_spacing) + h1.v.h0(num2);
        } else {
            f10 = 0.0f;
        }
        if ((199 & j10) != 0) {
            if ((j10 & 193) != 0) {
                if (aVar != null) {
                    items = aVar.f37604d;
                } else {
                    items = null;
                }
                l0(0, items);
            } else {
                items = null;
            }
            if ((j10 & 194) != 0) {
                if (aVar != null) {
                    nVar2 = aVar.f37607i;
                } else {
                    nVar2 = null;
                }
                k0(1, nVar2);
                if (nVar2 != null) {
                    z11 = nVar2.f15069b;
                    if ((j10 & 196) != 0) {
                        if (aVar != null) {
                            nVar = aVar.f37605e;
                        } else {
                            nVar = null;
                        }
                        k0(2, nVar);
                        if (nVar != null) {
                            z10 = nVar.f15069b;
                        }
                    }
                    z10 = false;
                }
            }
            z11 = false;
            if ((j10 & 196) != 0) {
            }
            z10 = false;
        } else {
            items = null;
            z10 = false;
            z11 = false;
        }
        if (j12 != 0) {
            lj.b.r(this.C, i10);
        }
        if ((128 & j10) != 0) {
            this.C.setOnClickListener(this.M);
        }
        if (j11 != 0) {
            lj.b.k(this.E, str);
            lj.b.j(this.G, str);
        }
        if ((j10 & 194) != 0) {
            this.E.setPagingEnabled(z11);
        }
        if ((j10 & 193) != 0) {
            ProductImageViewPager pager = this.E;
            InfinitePagerTabLayout indicator = this.F;
            fo.o1.f14176p0.getClass();
            Intrinsics.checkNotNullParameter(pager, "pager");
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(indicator, "indicator");
            if (items.size() > 1) {
                indicator.setViewPager(pager);
                indicator.setVisibility(0);
            } else {
                indicator.setVisibility(4);
            }
        }
        if (j13 != 0) {
            lj.b.n(this.F, f10);
        }
        if ((j10 & 196) != 0) {
            lj.b.w(this.F, z10, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.N != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.N = 128L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        yl.a aVar = this.J;
        if (aVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            aVar.f37608p.c(an.o1.f1589a);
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
                    this.N |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.N |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.N |= 1;
        }
        return true;
    }

    @Override // ij.on
    public final void n0(String str) {
        this.K = str;
        synchronized (this) {
            this.N |= 8;
        }
        o(67);
        f0();
    }

    @Override // ij.on
    public final void o0(Integer num) {
        this.I = num;
        synchronized (this) {
            this.N |= 32;
        }
        o(126);
        f0();
    }

    @Override // ij.on
    public final void p0(Integer num) {
        this.H = num;
        synchronized (this) {
            this.N |= 16;
        }
        o(182);
        f0();
    }

    @Override // ij.on
    public final void q0(yl.a aVar) {
        this.J = aVar;
        synchronized (this) {
            this.N |= 64;
        }
        o(207);
        f0();
    }
}
