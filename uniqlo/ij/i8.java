package ij;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import mj.c;
import ol.a;

/* compiled from: CellNewOnboardingGenderItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class i8 extends h8 implements c.a {
    public final mj.c F;
    public long G;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i8(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.G = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new mj.c(this, 1);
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
            j10 = this.G;
            this.G = 0L;
        }
        pl.c cVar = this.E;
        long j12 = j10 & 5;
        int i12 = 0;
        boolean z10 = false;
        if (j12 != 0) {
            if (cVar != null) {
                z10 = cVar.f27596b;
                i10 = cVar.f27595a;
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
        if ((j10 & 5) != 0) {
            this.C.setBackground(drawable);
            this.C.setText(i12);
        }
        if ((j10 & 4) != 0) {
            this.C.setOnClickListener(this.F);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.G = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        a.C0344a.c cVar;
        boolean z11;
        boolean z12;
        pl.c item = this.E;
        ol.e eVar = this.D;
        if (eVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            eVar.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            int indexOf = eVar.H.indexOf(item);
            if (indexOf >= 0) {
                boolean z13 = !item.f27596b;
                item.f27596b = z13;
                ArrayList arrayList = eVar.G;
                a.C0344a.c cVar2 = null;
                int i11 = item.f27595a;
                if (z13) {
                    a.C0344a.c[] values = a.C0344a.c.values();
                    int length = values.length;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= length) {
                            break;
                        }
                        a.C0344a.c cVar3 = values[i12];
                        if (cVar3.getType() == i11) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            cVar2 = cVar3;
                            break;
                        }
                        i12++;
                    }
                    if (cVar2 != null) {
                        arrayList.add(cVar2);
                    }
                } else {
                    a.C0344a.c[] values2 = a.C0344a.c.values();
                    int length2 = values2.length;
                    int i13 = 0;
                    while (true) {
                        if (i13 < length2) {
                            cVar = values2[i13];
                            if (cVar.getType() == i11) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                break;
                            } else {
                                i13++;
                            }
                        } else {
                            cVar = null;
                            break;
                        }
                    }
                    if ((arrayList instanceof ns.a) && !(arrayList instanceof ns.b)) {
                        ms.c0.c(arrayList, "kotlin.collections.MutableCollection");
                        throw null;
                    }
                    arrayList.remove(cVar);
                }
                eVar.H.remove(indexOf);
                eVar.H.add(indexOf, item);
                eVar.f26650w.c(Integer.valueOf(indexOf));
                eVar.B.s(!arrayList.isEmpty());
                eVar.D.clear();
                eVar.I.clear();
                eVar.x();
                eVar.y();
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.h8
    public final void n0(pl.c cVar) {
        this.E = cVar;
        synchronized (this) {
            this.G |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.h8
    public final void o0(ol.e eVar) {
        this.D = eVar;
        synchronized (this) {
            this.G |= 2;
        }
        o(207);
        f0();
    }
}
