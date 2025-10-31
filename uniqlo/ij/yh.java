package ij;

import android.view.View;
import android.widget.RadioButton;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellStyleHintFilterModelHeightBindingImpl.java */
/* loaded from: classes2.dex */
public final class yh extends xh implements c.a {

    @NonNull
    public final RadioButton F;
    public final mj.c G;
    public long H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh(@NonNull View view, h1.f fVar) {
        super(view, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 1, null, null);
        this.H = -1L;
        RadioButton radioButton = (RadioButton) b02[0];
        this.F = radioButton;
        radioButton.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        Boolean bool = this.E;
        wm.h hVar = this.D;
        long j11 = 9 & j10;
        int i10 = 0;
        if (j11 != 0) {
            z10 = h1.v.i0(bool);
        } else {
            z10 = false;
        }
        long j12 = 12 & j10;
        if (j12 != 0 && hVar != null) {
            i10 = hVar.f34817c;
        }
        if (j11 != 0) {
            i1.e.a(this.F, z10);
        }
        if ((j10 & 8) != 0) {
            this.F.setOnClickListener(this.G);
        }
        if (j12 != 0) {
            this.F.setText(i10);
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
        vm.f fVar = this.C;
        wm.h modelHeightFilterOption = this.D;
        if (fVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            fVar.getClass();
            Intrinsics.checkNotNullParameter(modelHeightFilterOption, "modelHeightFilterOption");
            tr.a<wm.e> aVar = fVar.f33516w;
            wm.e F = aVar.F();
            if (F != null) {
                wm.e b9 = wm.e.b(F, wm.i.a(F.f34814b, null, modelHeightFilterOption, null, null, 13), 1);
                fVar.f33517x = F;
                aVar.c(b9);
                fVar.x();
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.xh
    public final void n0(Boolean bool) {
        this.E = bool;
        synchronized (this) {
            this.H |= 1;
        }
        o(93);
        f0();
    }

    @Override // ij.xh
    public final void o0(wm.h hVar) {
        this.D = hVar;
        synchronized (this) {
            this.H |= 4;
        }
        o(103);
        f0();
    }

    @Override // ij.xh
    public final void p0(vm.f fVar) {
        this.C = fVar;
        synchronized (this) {
            this.H |= 2;
        }
        o(211);
        f0();
    }
}
