package ij;

import android.view.View;
import android.widget.RadioButton;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellStyleHintFilterGenderBindingImpl.java */
/* loaded from: classes2.dex */
public final class wh extends vh implements c.a {

    @NonNull
    public final RadioButton G;
    public final mj.c H;
    public long I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh(@NonNull View view, h1.f fVar) {
        super(view, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 1, null, null);
        this.I = -1L;
        RadioButton radioButton = (RadioButton) b02[0];
        this.G = radioButton;
        radioButton.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        Boolean bool = this.F;
        String str = this.E;
        long j11 = 17 & j10;
        if (j11 != 0) {
            z10 = h1.v.i0(bool);
        } else {
            z10 = false;
        }
        long j12 = 24 & j10;
        if (j11 != 0) {
            i1.e.a(this.G, z10);
        }
        if ((j10 & 16) != 0) {
            this.G.setOnClickListener(this.H);
        }
        if (j12 != 0) {
            i1.i.c(this.G, str);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wm.h hVar;
        vm.f fVar = this.C;
        wm.g genderFilterOption = this.D;
        boolean z11 = true;
        if (fVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            fVar.getClass();
            Intrinsics.checkNotNullParameter(genderFilterOption, "genderFilterOption");
            tr.a<wm.e> aVar = fVar.f33516w;
            wm.e F = aVar.F();
            if (F != null) {
                if (F.f34814b.f34821a == genderFilterOption) {
                    z11 = false;
                }
                gk.m mVar = fVar.f33513s;
                wm.a a10 = wm.a.a(F.f34813a, vm.a.b(genderFilterOption, mVar), null, null, 13);
                wm.i iVar = F.f34814b;
                if (z11) {
                    hVar = vm.a.c(genderFilterOption, mVar);
                } else {
                    hVar = iVar.f34822b;
                }
                wm.e a11 = wm.e.a(a10, wm.i.a(iVar, genderFilterOption, hVar, null, null, 12));
                fVar.f33517x = F;
                aVar.c(a11);
                fVar.x();
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.vh
    public final void n0(Boolean bool) {
        this.F = bool;
        synchronized (this) {
            this.I |= 1;
        }
        o(93);
        f0();
    }

    @Override // ij.vh
    public final void o0(wm.g gVar) {
        this.D = gVar;
        synchronized (this) {
            this.I |= 4;
        }
        o(103);
        f0();
    }

    @Override // ij.vh
    public final void p0(String str) {
        this.E = str;
        synchronized (this) {
            this.I |= 8;
        }
        o(194);
        f0();
    }

    @Override // ij.vh
    public final void q0(vm.f fVar) {
        this.C = fVar;
        synchronized (this) {
            this.I |= 2;
        }
        o(211);
        f0();
    }
}
