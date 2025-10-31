package mj;

import an.o1;
import dm.o;
import ij.zn;
import kotlin.text.r;
import lj.b;
import lj.o0;

/* compiled from: OnEnterKeyListener.java */
/* loaded from: classes2.dex */
public final class d implements b.a {

    /* renamed from: a, reason: collision with root package name */
    public final a f23228a;

    /* compiled from: OnEnterKeyListener.java */
    /* loaded from: classes2.dex */
    public interface a {
    }

    public d(a aVar) {
        this.f23228a = aVar;
    }

    @Override // lj.b.a
    public final void e() {
        boolean z10;
        o oVar = ((zn) this.f23228a).E;
        if (oVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            h1.o<String> oVar2 = oVar.f12072t;
            if (o0.f(oVar2.f15070b)) {
                h1.o<String> oVar3 = oVar.f12072t;
                String str = oVar3.f15070b;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                oVar3.s(r.S(str).toString());
                String str3 = oVar2.f15070b;
                if (str3 != null) {
                    str2 = str3;
                }
                oVar.f12067i.c(str2);
            }
            oVar.f12068p.c(o1.f1589a);
        }
    }
}
