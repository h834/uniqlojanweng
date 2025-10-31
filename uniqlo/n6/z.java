package n6;

import androidx.annotation.NonNull;
import l6.d;
import n6.h;
import r6.o;

/* compiled from: SourceGenerator.java */
/* loaded from: classes.dex */
public final class z implements d.a<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o.a f24278a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f24279b;

    public z(a0 a0Var, o.a aVar) {
        this.f24279b = a0Var;
        this.f24278a = aVar;
    }

    @Override // l6.d.a
    public final void d(@NonNull Exception exc) {
        boolean z10;
        a0 a0Var = this.f24279b;
        o.a<?> aVar = this.f24278a;
        o.a<?> aVar2 = a0Var.f24107f;
        if (aVar2 != null && aVar2 == aVar) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            f fVar = a0Var.f24108i;
            l6.d<?> dVar = aVar.f29081c;
            a0Var.f24103b.d(fVar, exc, dVar, dVar.e());
        }
    }

    @Override // l6.d.a
    public final void f(Object obj) {
        boolean z10;
        a0 a0Var = this.f24279b;
        o.a<?> aVar = this.f24278a;
        o.a<?> aVar2 = a0Var.f24107f;
        if (aVar2 != null && aVar2 == aVar) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            l lVar = a0Var.f24102a.f24145p;
            if (obj != null && lVar.c(aVar.f29081c.e())) {
                a0Var.f24106e = obj;
                a0Var.f24103b.h();
            } else {
                h.a aVar3 = a0Var.f24103b;
                k6.e eVar = aVar.f29079a;
                l6.d<?> dVar = aVar.f29081c;
                aVar3.e(eVar, obj, dVar, dVar.e(), a0Var.f24108i);
            }
        }
    }
}
