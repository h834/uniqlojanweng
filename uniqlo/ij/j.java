package ij;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import mj.c;
import ol.e;

/* compiled from: ActivityNewOnboardingBindingImpl.java */
/* loaded from: classes2.dex */
public final class j extends i implements c.a {
    public static final SparseIntArray I;
    public final mj.c G;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 2);
        sparseIntArray.put(R.id.app_toolbar, 3);
        sparseIntArray.put(R.id.view_pager, 4);
        sparseIntArray.put(R.id.divider, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, (Button) r0[1], (ViewPager2) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, I);
        Toolbar toolbar = (Toolbar) b02[3];
        this.H = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        int i10;
        long j11;
        h1.n nVar;
        boolean z10;
        int i11;
        long j12;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        ol.e eVar = this.F;
        boolean z11 = false;
        Drawable drawable = null;
        h1.n nVar2 = null;
        drawable = null;
        if ((15 & j10) != 0) {
            long j13 = j10 & 13;
            if (j13 != 0) {
                if (eVar != null) {
                    nVar = eVar.A;
                } else {
                    nVar = null;
                }
                k0(0, nVar);
                if (nVar != null) {
                    z10 = nVar.f15069b;
                } else {
                    z10 = false;
                }
                if (j13 != 0) {
                    if (z10) {
                        j12 = 32;
                    } else {
                        j12 = 16;
                    }
                    j10 |= j12;
                }
                Resources resources = this.D.getResources();
                if (z10) {
                    i11 = R.string.text_get_started;
                } else {
                    i11 = R.string.text_return_form_continue;
                }
                str = resources.getString(i11);
            } else {
                str = null;
            }
            long j14 = j10 & 14;
            if (j14 != 0) {
                if (eVar != null) {
                    nVar2 = eVar.B;
                }
                k0(1, nVar2);
                if (nVar2 != null) {
                    z11 = nVar2.f15069b;
                }
                if (j14 != 0) {
                    if (z11) {
                        j11 = 128;
                    } else {
                        j11 = 64;
                    }
                    j10 |= j11;
                }
                Context context = this.D.getContext();
                if (z11) {
                    i10 = R.drawable.frame_solid_black_no_rounded;
                } else {
                    i10 = R.drawable.frame_solid_grey_150_no_rounded;
                }
                drawable = j.a.a(context, i10);
            }
        } else {
            str = null;
        }
        if ((14 & j10) != 0) {
            this.D.setBackground(drawable);
            this.D.setEnabled(z11);
        }
        if ((8 & j10) != 0) {
            this.D.setOnClickListener(this.G);
        }
        if ((j10 & 13) != 0) {
            i1.i.c(this.D, str);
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
            this.H = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        ol.e eVar = this.F;
        if (eVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            eVar.getClass();
            ViewPager2 viewPager = this.E;
            Intrinsics.checkNotNullParameter(viewPager, "viewPager");
            int i11 = e.a.f26654a[eVar.F.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 == 4) {
                            eVar.f26646r.s("uniqlo_app");
                            eVar.B("click_push_notification_setting", "get_started");
                            or.a.a(or.c.f(eVar.f26645q.d2(), ol.g.f26660a, new ol.h(eVar)), eVar.f29715i);
                        }
                    } else {
                        ArrayList arrayList = eVar.I;
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (hashSet.add(Integer.valueOf(((pl.b) next).f27591a))) {
                                arrayList2.add(next);
                            }
                        }
                        String z11 = zr.z.z(arrayList2, ",", null, null, ol.j.f26663a, 30);
                        eVar.B("click_on_boarding_continue", "fashion_taste");
                        eVar.B("click_on_boarding_fashion_taste", z11);
                    }
                } else {
                    String z12 = zr.z.z(eVar.D, ",", null, null, ol.i.f26662a, 30);
                    eVar.B("click_on_boarding_continue", "category");
                    eVar.B("click_on_boarding_category", z12);
                }
            } else {
                String z13 = zr.z.z(eVar.G, ",", null, null, ol.k.f26664a, 30);
                eVar.B("click_on_boarding_continue", "gender");
                eVar.B("click_on_boarding_gender", z13);
            }
            if (eVar.F != ol.a.NOTIFICATION) {
                viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
            }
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

    @Override // ij.i
    public final void n0(ol.e eVar) {
        this.F = eVar;
        synchronized (this) {
            this.H |= 4;
        }
        o(207);
        f0();
    }
}
