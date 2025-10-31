package ij;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellNewOnboardingCategoryItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class c8 extends b8 implements c.a {
    public final mj.c G;
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c8(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.H = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        Drawable drawable;
        int i10;
        int i11;
        long j11;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        pl.a aVar = this.D;
        long j12 = j10 & 6;
        int i12 = 0;
        boolean z10 = false;
        if (j12 != 0) {
            if (aVar != null) {
                z10 = aVar.f27589b;
                i10 = aVar.f27588a;
            } else {
                i10 = 0;
            }
            if (j12 != 0) {
                if (z10) {
                    j11 = 16;
                } else {
                    j11 = 8;
                }
                j10 |= j11;
            }
            Context context = this.C.getContext();
            if (z10) {
                i11 = R.drawable.frame_stroke_black;
            } else {
                i11 = R.drawable.frame_stroke_black_disable;
            }
            drawable = j.a.a(context, i11);
            i12 = i10;
        } else {
            drawable = null;
        }
        if ((j10 & 6) != 0) {
            this.C.setBackground(drawable);
            this.C.setText(i12);
        }
        if ((j10 & 4) != 0) {
            this.C.setOnClickListener(this.G);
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
            this.H = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        ol.e eVar = this.E;
        pl.a item = this.D;
        if (eVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            eVar.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            List<pl.a> list = eVar.E;
            if (list != null) {
                int indexOf = list.indexOf(item);
                if (indexOf >= 0) {
                    boolean z11 = !item.f27589b;
                    item.f27589b = z11;
                    ArrayList arrayList = eVar.D;
                    if (z11) {
                        arrayList.add(item);
                    } else {
                        arrayList.remove(item);
                    }
                    List<pl.a> list2 = eVar.E;
                    if (list2 != null) {
                        list2.remove(indexOf);
                        List<pl.a> list3 = eVar.E;
                        if (list3 != null) {
                            list3.add(indexOf, item);
                            eVar.f26649v.c(Integer.valueOf(indexOf));
                            eVar.B.s(!arrayList.isEmpty());
                            return;
                        }
                        Intrinsics.k("categoryList");
                        throw null;
                    }
                    Intrinsics.k("categoryList");
                    throw null;
                }
                return;
            }
            Intrinsics.k("categoryList");
            throw null;
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.b8
    public final void n0(pl.a aVar) {
        this.D = aVar;
        synchronized (this) {
            this.H |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.b8
    public final void o0(ol.e eVar) {
        this.E = eVar;
        synchronized (this) {
            this.H |= 1;
        }
        o(211);
        f0();
    }
}
