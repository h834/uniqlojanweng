package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellStyleHintSubfilterChipBindingImpl.java */
/* loaded from: classes2.dex */
public final class ci extends bi implements c.a {
    public final mj.c F;
    public long G;

    public ci(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) h1.v.b0(fVar, view, 1, null, null)[0]);
        this.G = -1L;
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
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
        vm.j jVar = this.D;
        wm.f fVar = this.E;
        if (jVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            jVar.o(fVar);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.bi
    public final void n0(wm.f fVar) {
        this.E = fVar;
        synchronized (this) {
            this.G |= 2;
        }
        o(202);
        f0();
    }

    @Override // ij.bi
    public final void o0(vm.j jVar) {
        this.D = jVar;
        synchronized (this) {
            this.G |= 1;
        }
        o(211);
        f0();
    }
}
